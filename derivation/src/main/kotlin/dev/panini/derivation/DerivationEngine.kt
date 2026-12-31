package dev.panini.derivation

import dev.panini.analysis.KarakaResolution
import dev.panini.analysis.SamasaResolution
import dev.panini.core.Lakara
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.ashtadhyayi.vakya.VakyaRelations
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType
import dev.panini.sutra.SutraVisibility
import dev.panini.shiksha.Samjna

data class DerivationApplication(
    val sutra: String,
    val role: SutraRole,
    val action: SutraAction,
    val scope: SutraScope,
    val trace: String,
    val before: DerivationState,
    val after: DerivationState,
    val explanation: String,
    val conflictTrace: List<String> = emptyList(),
    /** Explicit noncanonical ownership remains available without interpreting the trace ID. */
    val source: dev.panini.sutra.runtime.SutraSource? = null,
) {
    val delta: DerivationDelta = DerivationDelta.between(before, after)
}

sealed interface DerivationEvent {
    data class BranchCreated(val sutra: String, val branchCount: Int) : DerivationEvent
    data class RuleConsidered(val sutra: String, val rank: Int = 0, val status: String = "Eligible") : DerivationEvent
    data class RuleBlocked(val sutra: String, val blocker: String, val reason: String = "Blocked by grammar.") : DerivationEvent
    data class RuleApplied(val sutra: String, val before: DerivationState, val after: DerivationState, val explanation: String) : DerivationEvent
    data class Completed(val finalState: DerivationState, val applicationCount: Int) : DerivationEvent
}

data class DerivationResult(
    val initial: DerivationState,
    val final: DerivationState,
    val applications: List<DerivationApplication>,
    val events: List<DerivationEvent>,
    val karakaResolution: KarakaResolution? = null,
    val svaraResult: SvaraResult? = null,
    val samasaResolution: SamasaResolution? = null,
) {
    init {
        val expectedApplied = initial.appliedSutras + applications.map { it.sutra }
        require(final.appliedSutras == expectedApplied) {
            "Derivation applications and applied-sūtra history diverged: expected $expectedApplied, " +
                "found ${final.appliedSutras}."
        }
    }
}

/**
 * A concrete possible application.  Conflict resolution works on these, not
 * on a permanent rank assigned to a sūtra: antarāṅga, apavāda, and a target
 * are properties of an application in its present derivation context.
 */
internal data class RuleCandidate(
    val sutra: DerivationSutra,
    val change: DerivationChange,
    val delta: DerivationDelta,
    val addedBoundaryBlocks: Set<BoundaryRuleKey> = emptySet(),
) {
    val changedTargetIds: Set<String> = buildSet {
        addAll(delta.changedTerms.map { it.after.id })
        addAll(delta.removedTerms.map { it.id })
        addAll(delta.addedTerms.map { it.id })
    }
}

internal data class RuleConflict(
    val loser: RuleCandidate,
    val winner: RuleCandidate,
    val reason: String,
)

/**
 * The scheduler's only global ordering knowledge.  It must not decide
 * grammatical strength; that is done after actual competing applications are
 * known.  Tripādī candidates are ordered in textual order, other tied rules
 * use paraṁ kāryam only as the last tie-breaker.
 */
internal object RuleConflictResolver {
    fun resolve(candidates: List<RuleCandidate>): List<RuleConflict> = buildList {
        candidates.forEach { candidate ->
            candidates.filter { it != candidate }.forEach { rival ->
                if (!competes(candidate, rival)) return@forEach
                val winner = preferred(candidate, rival)
                val loser = if (winner == candidate) rival else candidate
                if (loser == candidate) add(RuleConflict(loser, winner, reason(winner, loser)))
            }
        }
    }.distinctBy { it.loser.sutra.sutra to it.winner.sutra.sutra }

    private fun competes(a: RuleCandidate, b: RuleCandidate): Boolean =
        explicitlyBlocks(b, a) || explicitlyBlocks(a, b) ||
            statedApavada(a, b) || statedApavada(b, a) ||
            // Composition may transfer the same already-established boundary
            // in several possible sound changes. That bookkeeping does not
            // make the transformations grammatical alternatives of each other.
            (a.sutra.role == SutraRole.Samjna && b.sutra.role == SutraRole.Samjna &&
                a.delta.addedSamjnas.intersect(b.delta.addedSamjnas).isNotEmpty())

    private fun explicitlyBlocks(blocker: RuleCandidate, blocked: RuleCandidate): Boolean {
        if (blocked.sutra.sutra !in blocker.sutra.blocks) return false
        val scoped = blocker.addedBoundaryBlocks.filter { it.sutra == blocked.sutra.sutra }
        if (scoped.isEmpty()) return true
        return scoped.any { boundary ->
            boundary.leftId in blocked.changedTargetIds ||
                // Some boundary rules operate on the following initial sound,
                // not the preceding final sound. Do not block unrelated
                // internal occurrences in that same following carrier term.
                blocked.change.state.substitutions.lastOrNull()?.let {
                    it.sutra == blocked.sutra.sutra && it.targetId == boundary.rightId && it.sourceVarnaIndex == 0
                } == true || blocked.addedBoundaryBlocks.any {
                it.leftId == boundary.leftId && it.rightId == boundary.rightId
            }
        }
    }

    private fun preferred(a: RuleCandidate, b: RuleCandidate): RuleCandidate = when {
        explicitlyBlocks(a, b) -> a
        explicitlyBlocks(b, a) -> b
        statedApavada(a, b) -> a
        statedApavada(b, a) -> b
        isApavadaOf(a, b) -> a
        isApavadaOf(b, a) -> b
        isNishedha(a) && !isNishedha(b) -> a
        isNishedha(b) && !isNishedha(a) -> b
        a.sutra.isTripadi() && b.sutra.isTripadi() -> if (a.sutra.krama <= b.sutra.krama) a else b
        else -> if (a.sutra.krama >= b.sutra.krama) a else b // 1.4.2, after stronger relations.
    }

    private fun isApavadaOf(candidate: RuleCandidate, other: RuleCandidate): Boolean =
        (candidate.sutra.priority == SutraPriority.APAVADA || candidate.sutra.type == SutraType.APAVADA || candidate.sutra.role == SutraRole.Apavada) &&
            (other.sutra.sutra in candidate.sutra.blocks || other.sutra.priority != SutraPriority.APAVADA)

    /** येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः, worked out from the two sūtras' sentences. */
    private fun statedApavada(q: RuleCandidate, p: RuleCandidate): Boolean {
        val qv = (q.sutra as? VakyaSutra)?.vakya ?: return false
        val pv = (p.sutra as? VakyaSutra)?.vakya ?: return false
        return VakyaRelations.isApavada(qv, pv)
    }

    private fun isNishedha(candidate: RuleCandidate): Boolean =
        candidate.sutra.role == SutraRole.Nishedha || candidate.sutra.type == SutraType.NISHEDHA

    private fun reason(winner: RuleCandidate, loser: RuleCandidate): String = when {
        explicitlyBlocks(winner, loser) -> "Explicit niṣedha/apavāda relation"
        statedApavada(winner, loser) -> "Apavāda by its sentence (येन नाप्राप्ते यो विधिरारभ्यते स तस्य बाधकः)"
        isApavadaOf(winner, loser) -> "Apavāda overrides its wider alternative"
        isNishedha(winner) -> "Niṣedha prevents the competing operation"
        winner.sutra.isTripadi() && loser.sutra.isTripadi() -> "Tripādī textual order (pūrvatrāsiddham regime)"
        else -> "Vipratiṣedha tie-breaker (paraṃ kāryam)"
    }
}

/** A rule sees a controlled view of the derivation, rather than a global gate. */
object RuleVisibility {
    fun permits(sutra: DerivationSutra, state: DerivationState): Boolean = when (sutra.visibility) {
        SutraVisibility.NORMAL -> true
        SutraVisibility.ASIDDHAVAT -> sutra.isAbhiya()
        SutraVisibility.ASIDDHA -> sutra.isTripadi()
    }

    fun view(sutra: DerivationSutra, state: DerivationState, sutraMap: Map<String, DerivationSutra> = emptyMap()): DerivationState {
        if (sutra.visibility != SutraVisibility.ASIDDHAVAT) {
            return state
        }

        // We revert any changes made by other Abhīya rules (sutra krama in 640022..640129, not equal to sutra.sutra).
        val invisibleSutras = mutableSetOf<String>()

        // 1. Revert character substitutions
        val toRevert = state.substitutions.filter { sub ->
            val subSutra = sutraMap[sub.sutra]
            val krama = if (subSutra != null) {
                subSutra.krama
            } else {
                sutraMap[sub.sutra]?.krama ?: return@filter false
            }
            val isOtherAbhiya = krama in 640022..640129 && sub.sutra != sutra.sutra
            if (isOtherAbhiya) {
                invisibleSutras.add(sub.sutra)
                true
            } else {
                false
            }
        }

        // 2. Find any terms added by other Abhīya rules
        val termsToRemove = state.terms.filter { term ->
            term.createdBySutra?.let { createdBy ->
                val subSutra = sutraMap[createdBy]
                val krama = if (subSutra != null) {
                    subSutra.krama
                } else {
                    sutraMap[createdBy]?.krama
                }
                krama != null && krama in 640022..640129 && createdBy != sutra.sutra
            } ?: false
        }

        // 3. Find any terms dropped by other Abhīya rules
        val termsToRestore = state.droppedTerms.filter { dropped ->
            dropped.droppedBySutra?.let { droppedBy ->
                val subSutra = sutraMap[droppedBy]
                val krama = if (subSutra != null) {
                    subSutra.krama
                } else {
                    sutraMap[droppedBy]?.krama
                }
                krama != null && krama in 640022..640129 && droppedBy != sutra.sutra
            } ?: false
        }

        if (toRevert.isEmpty() && termsToRemove.isEmpty() && termsToRestore.isEmpty()) {
            return state
        }

        var visibleTerms = state.terms

        // Remove added terms
        if (termsToRemove.isNotEmpty()) {
            visibleTerms = visibleTerms.filter { it !in termsToRemove }
        }

        // Restore dropped terms (restore them with their original surface)
        if (termsToRestore.isNotEmpty()) {
            termsToRestore.forEach { dropped ->
                // Restore the original surface
                val restored = dropped.copy(
                    surface = dropped.originalSurfaceBeforeDrop ?: "",
                    rutvaOccurrences = dropped.originalRutvaOccurrencesBeforeDrop,
                    droppedBySutra = null,
                    originalSurfaceBeforeDrop = null
                )
                visibleTerms = visibleTerms + restored
            }
        }

        // Revert substitutions
        if (toRevert.isNotEmpty()) {
            toRevert.asReversed().forEach { sub ->
                visibleTerms = visibleTerms.map { term ->
                    if (term.id == sub.targetId) {
                        val originalSurface = sub.originalSurface
                        if (originalSurface != null) {
                            val originalRutva = sub.originalRutvaOccurrences ?: run {
                                require(term.rutvaOccurrences.isEmpty()) {
                                    "Visibility rollback requires an exact ru snapshot for ${term.id}."
                                }
                                emptyList()
                            }
                            term.copy(
                                surface = originalSurface,
                                orthographicSigns = sub.originalOrthographicSigns ?: term.orthographicSigns,
                                rutvaOccurrences = originalRutva,
                            )
                        } else {
                            require(term.rutvaOccurrences.isEmpty()) {
                                "Legacy text rollback cannot project exact ru occurrences on ${term.id}."
                            }
                            val index = term.surface.lastIndexOf(sub.replacement)
                            if (index >= 0) {
                                val newSurface = term.surface.substring(0, index) + sub.source + term.surface.substring(index + sub.replacement.length)
                                term.copy(surface = newSurface)
                            } else {
                                term
                            }
                        }
                    } else {
                        term
                    }
                }
            }
        }

        return state.copy(
            terms = visibleTerms,
            droppedTerms = state.droppedTerms.filter { it !in termsToRestore }
        )
    }
}

enum class OptionalRulePolicy {
    APPLY_ALL,
    SKIP_ALL,
    CUSTOM
}

data class DerivationConfig(
    val optionalRulePolicy: OptionalRulePolicy = OptionalRulePolicy.APPLY_ALL,
    val optionalRuleSelector: (String) -> Boolean = { true },
    /** Staged pipelines validate once at their outer completion boundary. */
    val validateFinalItProcessing: Boolean = true,
    /** Prevents recursive svara completion when this engine is itself executing the SVARA stage. */
    val computeSvara: Boolean = true,
    /** Explicit zero-based choice among a rule's prescribed outcomes. */
    val alternativeChoices: Map<String, Int> = emptyMap(),
)

class DerivationEngine(
    private val sutras: List<DerivationSutra>,
    private val deferTripadiUntilPada: Boolean = false,
    /** Skip a sūtra whose stated sentence does not hold (on by default; see isDerivationEligible). */
    private val prefilterBySentence: Boolean = true,
    /** Ask a sūtra that did not apply again only when something it looked at has changed (on by default). */
    private val rememberRefusals: Boolean = true,
) {
    private val rules: RuleTable = ruleTables.computeIfAbsent(sutras, ::RuleTable)
    private val sutraMap get() = rules.byNumber
    private val designationRules get() = rules.designation

    fun derive(initial: DerivationState, maxSteps: Int = 100): DerivationResult =
        derive(initial, DerivationConfig(), maxSteps)

    fun derive(initial: DerivationState, config: DerivationConfig, maxSteps: Int = 100): DerivationResult =
        deriveInternal(initial, emptySet(), config, maxSteps).also { result ->
            // The svara pass runs as its own engine with validation off; it is part of the word's result already.
            if (config.validateFinalItProcessing) DerivationRecorder.record(result)
        }

    /** Enumerates prescribed outcomes, including optional application/decline. */
    fun deriveAll(initial: DerivationState, maxSteps: Int = 100): List<DerivationResult> =
        deriveAll(initial, DerivationConfig(), maxSteps)

    fun deriveAll(initial: DerivationState, config: DerivationConfig, maxSteps: Int = 100): List<DerivationResult> {
        val pending = ArrayDeque<Map<RuleAlternativeKey, Int>>().apply { add(emptyMap()) }
        val visitedChoices = mutableSetOf<Map<RuleAlternativeKey, Int>>()
        val branchedSutras = linkedMapOf<String, Int>()
        val results = mutableListOf<DerivationResult>()
        val replay = Replay()
        while (pending.isNotEmpty()) {
            val choices = pending.removeFirst()
            if (!visitedChoices.add(choices)) continue
            val decisions = mutableListOf<RuleAlternativeDecision>()

            val result = deriveInternal(
                initial = initial,
                suppressed = emptySet(),
                config = config.copy(optionalRulePolicy = OptionalRulePolicy.APPLY_ALL, alternativeChoices = emptyMap()),
                maxSteps = maxSteps,
                alternativePlan = choices,
                encounteredChoices = decisions,
                replay = replay,
            )
            results += result

            decisions.forEachIndexed { index, decision ->
                branchedSutras[decision.key.sutra] = maxOf(branchedSutras[decision.key.sutra] ?: 0, decision.count)
                // Changing an earlier choice invalidates later context-dependent
                // decisions. Replay only the established prefix, never stale indices.
                val prefix = decisions.take(index).filter { it.selected != it.defaultChoice }.associate { it.key to it.selected }
                for (choice in 0 until decision.count) {
                    if (choice == decision.selected) continue
                    pending += if (choice == decision.defaultChoice) prefix else prefix + (decision.key to choice)
                }
            }
        }

        val branchEvents = branchedSutras.map { (sutra, count) -> DerivationEvent.BranchCreated(sutra, count) }
        return results
            .distinctBy { it.final to it.applications.map { application -> application.sutra to application.explanation } }
            .map { result -> result.copy(events = branchEvents + result.events) }
    }

    private data class RuleAlternativeKey(val sutra: String, val occurrence: Int)
    private data class RuleAlternativeDecision(val key: RuleAlternativeKey, val count: Int, val selected: Int,
        /** The choice an empty plan makes: 0, or the decline for a rule that does not apply by default. */
        val defaultChoice: Int = 0)

    /** What was decided at one state: the selection, and what follows from each change it can lead to. */
    private class ReplayStep(val selection: RuleSelection, val blocked: List<DerivationEvent>) {
        var alternatives: List<DerivationChange>? = null
        val followed = java.util.IdentityHashMap<DerivationChange, Pair<DerivationApplication, DerivationState>>()
    }

    /**
     * The steps already decided in one [deriveAll]. Its branches replay the same prefix from the same initial state, and a
     * step depends only on the state and the suppressed rules, so each is worked out once. States are looked up by
     * identity: a replayed prefix goes through the very same objects.
     */
    private class Replay {
        val completed = java.util.IdentityHashMap<DerivationState, DerivationState>()
        val advanced = java.util.IdentityHashMap<DerivationState, DerivationState>()
        val keys = java.util.IdentityHashMap<DerivationState, Any>()
        val steps = java.util.IdentityHashMap<DerivationState, MutableMap<Set<String>, ReplayStep>>()
    }

    private fun deriveInternal(
        initial: DerivationState,
        suppressed: Set<String>,
        config: DerivationConfig = DerivationConfig(),
        maxSteps: Int,
        firstChange: DerivationChange? = null,
        alternativePlan: Map<RuleAlternativeKey, Int> = emptyMap(),
        encounteredChoices: MutableList<RuleAlternativeDecision>? = null,
        replay: Replay = Replay(),
    ): DerivationResult {
        fun advance(state: DerivationState) = replay.advanced.getOrPut(state) { advanceCompletedItProcessing(state) }
        fun key(state: DerivationState) = replay.keys.getOrPut(state) { cycleKey(state) }
        var current = initial
        var preselectedChange = firstChange
        val applications = mutableListOf<DerivationApplication>()
        val events = mutableListOf<DerivationEvent>()
        val visited = mutableSetOf(key(initial))
        val suppressedRules = suppressed.toMutableSet()
        val occurrences = mutableMapOf<String, Int>()
        var refusals: Refusals? = null

        repeat(maxSteps) {
            current = replay.completed.getOrPut(current) { completeUndesignatedRawTerms(current) }
            val step = replay.steps.getOrPut(current) { HashMap() }.let { decided ->
                decided[suppressedRules] ?: ReplayStep(select(current, suppressedRules, refusals), if (current.blockedSutras.isEmpty()) emptyList() else sutras.filter {
                    it.sutra in current.blockedSutras && isDerivationEligible(it, current) && it.matches(current)
                }.map { DerivationEvent.RuleBlocked(it.sutra, current.blockedSutras[it.sutra]!!, "Blocked by grammar.") })
                    .also { decided[suppressedRules.toSet()] = it }
            }
            val selection = step.selection
            refusals = selection.refusals
            events += selection.candidates.map { DerivationEvent.RuleConsidered(it.sutra.sutra) }
            events += selection.conflicts.map { DerivationEvent.RuleBlocked(it.loser.sutra.sutra, it.winner.sutra.sutra, it.reason) }
            events += step.blocked

            val candidate = selection.selected
            if (candidate?.sutra?.isTripadi() == true) {
                val lifecycleCompleted = advance(current)
                if (lifecycleCompleted != current) {
                    current = lifecycleCompleted
                    return@repeat
                }
            }
            if (candidate == null) {
                val lifecycleCompleted = advance(current)
                if (lifecycleCompleted != current) {
                    current = lifecycleCompleted
                    return@repeat
                }
                return completed(initial, current, applications, events, config)
            }

            val change = if (candidate.sutra.hasAlternatives) {
                val alternatives = step.alternatives ?: candidate.sutra.applyAll(current).also { step.alternatives = it }
                require(alternatives.isNotEmpty()) { "Rule ${candidate.sutra.sutra} has no alternatives." }
                val occurrence = occurrences.getOrDefault(candidate.sutra.sutra, 0)
                occurrences[candidate.sutra.sutra] = occurrence + 1
                val key = RuleAlternativeKey(candidate.sutra.sutra, occurrence)
                val policyChoice = if (!candidate.sutra.optional) 0 else when (config.optionalRulePolicy) {
                    OptionalRulePolicy.APPLY_ALL -> if (candidate.sutra.appliesByDefault) 0 else alternatives.lastIndex
                    OptionalRulePolicy.SKIP_ALL -> alternatives.lastIndex
                    OptionalRulePolicy.CUSTOM -> if (candidate.sutra.appliesByDefault && config.optionalRuleSelector(candidate.sutra.sutra)) 0 else alternatives.lastIndex
                }
                val selected = alternativePlan[key] ?: config.alternativeChoices[key.sutra] ?: policyChoice
                require(selected in alternatives.indices) { "Invalid alternative $selected for ${key.sutra}." }
                encounteredChoices?.add(RuleAlternativeDecision(key, alternatives.size, selected,
                    if (candidate.sutra.appliesByDefault) 0 else alternatives.lastIndex))
                alternatives[selected]
            } else preselectedChange ?: candidate.change
            preselectedChange = null
            if (!change.applied) {
                require(candidate.sutra.optional) { "A prescribed alternative cannot decline a mandatory rule." }
                require(change.state == current) { "A declined optional rule cannot mutate the state." }
                suppressedRules.add(candidate.sutra.sutra)
                return@repeat
            }
            if (!candidate.sutra.advancesTripadiFrontier || !change.advancesTripadiFrontier) {
                require(change.state.terms == current.terms) { "An identity-retention alternative cannot change terms." }
            }
            require(change.applied) { "Non-branching derivation cannot decline selected sutra ${candidate.sutra.sutra}." }
            require(change.state != current) { "Selected sutra ${candidate.sutra.sutra} performed no grammatical operation." }

            val (application, stateWithApplication) = step.followed.getOrPut(change) {
                DerivationApplication(
                    candidate.sutra.sutra, candidate.sutra.role, candidate.sutra.action, candidate.sutra.scope,
                    candidate.sutra.renderTrace(), current, change.state, change.explanation,
                    selection.conflicts.filter { it.winner == candidate }.map { "Blocked ${it.loser.sutra.sutra}: ${it.reason}" },
                    source = candidate.sutra.source,
                ) to change.state.recordAppliedSutra(candidate.sutra.sutra,
                    candidate.sutra.advancesTripadiFrontier && change.advancesTripadiFrontier)
            }
            applications += application
            events += DerivationEvent.RuleApplied(application.sutra, current, change.state, change.explanation)

            val nextStateKey = key(stateWithApplication)
            if (nextStateKey in visited) {
                val nextSelection = select(stateWithApplication, suppressedRules, refusals)
                require(nextSelection.selected == null) {
                    "Derivation entered a cycle after applying ${candidate.sutra.sutra}. History: ${applications.map { "${it.sutra} (${it.before.surface} -> ${it.after.surface})" }}"
                }
            }
            visited.add(nextStateKey)

            current = stateWithApplication
        }
        error("Derivation did not reach a fixed point within $maxSteps steps. History: ${applications.takeLast(20).map { "${it.sutra} (${it.before.surface} -> ${it.after.surface})" }}")
    }

    /**
     * Closes the engine lifecycle after 1.3.2–1.3.8 have had an opportunity
     * to designate an इत् segment. This is state bookkeeping, not a
     * grammatical operation, so it deliberately creates no trace entry.
     */
    private fun completeUndesignatedRawTerms(state: DerivationState): DerivationState {
        // A staged pipeline may introduce a raw upadeśa before its dedicated
        // IT_PROCESSING phase. Only that phase may declare the designation
        // pass exhausted; an arbitrary partial rule set must leave it raw.
        if (designationRules.isEmpty()) return state
        val hasExactDeletionPending = state.terms.any {
            it.itDesignations.isNotEmpty() ||
                (it.deferredItDesignations.isNotEmpty() && it.itProcessingPhase != ItProcessingPhase.DEFERRED_SUBSTITUTION)
        }
        if (hasExactDeletionPending) return state

        val designationStillApplicable = designationRules.any { sutra ->
            sutra.sutra !in state.blockedSutras &&
                isDerivationEligible(sutra, state) &&
                sutra.matches(RuleVisibility.view(sutra, state, sutraMap))
        }
        if (designationStillApplicable) return state

        val completedTerms = state.terms.map { term ->
            if (term.itProcessingPhase == ItProcessingPhase.RAW_UPADESHA &&
                term.itMarkers.isEmpty() &&
                term.itDesignations.isEmpty() &&
                term.deferredItDesignations.isEmpty()
            ) term.copy(itProcessingPhase = ItProcessingPhase.PROCESSED) else term
        }
        return if (completedTerms == state.terms) state else state.copy(terms = completedTerms)
    }

    private fun advanceCompletedItProcessing(state: DerivationState): DerivationState {
        val selectedEndingUpadeshas = SupAffix.entries.mapTo(mutableSetOf()) { it.upadesha } +
            TingAffix.entries.map { it.upadesha }
        val selectedEndingIsProcessed = state.stage == DerivationStage.PRATYAYA_SELECTED &&
            state.terms.any { term ->
                (term.id.startsWith("ting-") || selectedEndingUpadeshas.any(term::matchesUpadesha)) &&
                    !term.itProcessingPending
            }
        if (!selectedEndingIsProcessed) return state
        return state.copy(stage = DerivationStage.IT_PROCESSED)
    }

    private fun completed(initial: DerivationState, current: DerivationState, applications: List<DerivationApplication>, events: List<DerivationEvent>, config: DerivationConfig): DerivationResult {
        val finalState = if (current.stage == DerivationStage.PADA_FORMED) {
            current.copy(stage = DerivationStage.FINAL)
        } else {
            current
        }.let { state ->
            if (state.stage == DerivationStage.FINAL && config.validateFinalItProcessing) state.requireCompleteItProcessing() else state
        }
        val svara = if (config.computeSvara && finalState.surface.isNotBlank()) SvaraEngine.derive(finalState) else null
        val completedState = svara?.state ?: finalState
        val completedApplications = applications + svara?.applications.orEmpty()
        val completedEvents = events + svara?.events.orEmpty()
        return DerivationResult(
            initial, completedState, completedApplications,
            completedEvents + DerivationEvent.Completed(completedState, completedApplications.size),
            svaraResult = svara?.result,
        )
    }

    private fun tripadiFrontier(state: DerivationState): Int =
        state.appliedSutras.mapIndexedNotNull { index, number ->
            if (index in state.nonAdvancingTripadiApplications) null
            else sutraMap[number]?.takeIf { rule -> rule.advancesTripadiFrontier }?.krama
        }
            .filter { it >= 820000 }.maxOrNull() ?: 0

    // Restoring a spelling after advancing through Tripādī is not a cycle:
    // the earlier rules are now invisible. Do not retain the whole application
    // history, which would conceal genuine cycles within the same frontier. Which sūtras have applied is kept as a set:
    // a form restored by a new sūtra is progress (7.1.60 adds नुम् to मस्ज्, 6.4.24 drops it again: मग्न), while
    // rules undoing each other repeat the same set and are still caught.
    private fun cycleKey(state: DerivationState) =
        Triple(state.copy(substitutions = emptyList(), appliedSutras = emptyList(), nonAdvancingTripadiApplications = emptySet()),
            tripadiFrontier(state), state.appliedSutras.toSet())

    private fun select(state: DerivationState, suppressed: Set<String>, earlier: Refusals? = null): RuleSelection {
        val refusals = Refusals(state, if (earlier == null || !rememberRefusals) IntArray(rules.size) else {
            val changed = state.partsChangedFrom(earlier.state)
            IntArray(rules.size) { index -> earlier.partsRead[index].let { if (it and changed != 0) 0 else it } }
        })
        // Sūtras are asked about this copy of the state, which notes what each one reads.
        val observed = state.observed()
        val maxTripadiKrama = tripadiFrontier(state)
        val hasPendingItProcessing = state.terms.any { it.itProcessingPending }
        val facts = StateFacts(state).also { stateFacts.set(it) }
        // A newly introduced upadeśa must finish 1.3.2–1.3.9 before rules outside the it-processing domain can inspect its
        // surface; after a Tripādī rule only the Tripādī and the few sūtras that see it remain.
        val pool = when {
            hasPendingItProcessing -> rules.itProcessing
            facts.isPadaBoundaryDerivation -> if (maxTripadiKrama == 0) rules.atBoundary else rules.atBoundaryLate
            else -> if (maxTripadiKrama == 0) rules.inWord else rules.inWordLate
        }
        val evaluated = mutableListOf<RuleCandidate>()
        val refused = refusals.partsRead
        for (rule in pool) {
            // Most sūtras refused an earlier state for something that has not changed since: asked first, as it is the cheapest question.
            if (refused[rule.index] != 0) continue
            val sutra = rule.sutra
            if (suppressed.isNotEmpty() && rule.number in suppressed) continue
            if (state.blockedSutras.isNotEmpty()) {
                // 3.3.1 उणादयो बहुलम्: before an uṇādi affix a rule may simply not apply.
                if (state.blockedSutras[rule.number] == dev.panini.ashtadhyayi.adhyaya3.pada3.UnadayoBahulamSutra.sutra) continue
                // A blocker that is not among these rules blocks nothing here.
                val blocker = state.blockedSutras[rule.number]?.let { sutraMap[it] }
                if (blocker != null && blocker.sutra !in suppressed && blocker.matches(state)) continue
            }
            if (rule.tripadi) {
                // 8.3.13 ढो ढे लोपः has no ढ + ढ to act on except one made by 8.4.41 ष्टुत्व, so it sees
                // that result despite pūrvatrāsiddham (vacanasāmarthya): लिढ् + ढः is लीढः.
                // 8.2.67–8.2.71 give one word's end another form than रुँ. They say nothing of the next word, whose स् still has its रुँ.
                if (rule.krama < maxTripadiKrama && !(rule.number == "8.3.13" && "8.4.41" in state.appliedSutras) &&
                    !(rule.number == "8.2.66" && maxTripadiKrama <= 820072)) continue
            } else if (maxTripadiKrama != 0 && !hasPendingItProcessing && !seesTripadi(rule.number, state)) continue
            observed.partsRead()
            val visible = if (rule.asiddhavat && !hasPendingItProcessing) RuleVisibility.view(sutra, observed, sutraMap) else observed
            if (visible !== observed) {
                if (!isDerivationEligible(sutra, visible) || !sutra.matches(visible)) continue
            } else {
                if (facts.isPadaBoundaryDerivation && !hasPendingItProcessing && !rule.atBoundary) continue
                if (deferTripadiUntilPada && rule.tripadi && state.stage < DerivationStage.PADA_FORMED) continue
                if (!facts.isPadaBoundaryDerivation && rule.padaBoundaryOnly) continue
                if (!facts.governed(rule, rules)) continue
                if (prefilterBySentence && rule.vakya != null && !dev.panini.ashtadhyayi.vakya.VakyaReader.admits(rule.vakya.vakya, observed) ||
                    !sutra.matches(observed)) {
                    refusals.partsRead[rule.index] = observed.partsRead() or REFUSED
                    continue
                }
            }
            val change = sutra.apply(state)
            val delta = DerivationDelta.between(state, change.state)
            require(sutra.advancesTripadiFrontier ||
                (delta.changedTerms.isEmpty() && delta.addedTerms.isEmpty() && delta.removedTerms.isEmpty())) {
                "An identity-retention guard must not change phonological terms: ${sutra.sutra}."
            }
            evaluated += RuleCandidate(sutra, change, delta, change.state.boundaryRuleBlocks.keys - state.boundaryRuleBlocks.keys)
        }
        val pendingFeminine = state.terms.filter { it.feminineTargetId != null }
        val pendingAdeshas = state.terms.filter { it.adeshaTarget != null }
        val pendingBases = state.terms.filter { it.pendingBaseComposition != null }
        val feminineIntroductions = evaluated.filter { candidate ->
            candidate.change.state.terms.any { suffix -> suffix.feminineTargetId != null &&
                state.terms.none { it.id == suffix.id } }
        }
        // An owned feminine suffix must finish it-processing and compose with
        // its owner before case operations can treat it as an independent stem.
        // Affixes of the third book are introduced for what the speaker means. When a kṛt affix is asked for, no
        // other affix is meant: a sūtra whose conditions merely hold (3.3.18 भावे, 3.2.178 क्विप्) does not apply.
        val permitted = evaluated.filterNot { unmeantAffix(it, state) }.filter { candidate ->
            if (pendingAdeshas.isNotEmpty()) candidate.sutra.stage == SutraStage.IT_PROCESSING ||
                pendingAdeshas.any { carrier ->
                    candidate.change.state.terms.none { it.id == carrier.id } &&
                        candidate.change.state.droppedTerms.any {
                            it.id == carrier.id && it.mergedIntoTermId == carrier.adeshaTarget?.termId
                        }
                }
            else if (pendingBases.isNotEmpty()) pendingBases.all { base ->
                candidate.change.state.terms.any { it.id == base.id && it.pendingBaseComposition == null }
            }
            else if (feminineIntroductions.isNotEmpty()) candidate in feminineIntroductions
            else pendingFeminine.isEmpty() ||
                candidate.sutra.stage == SutraStage.IT_PROCESSING || pendingFeminine.any { suffix ->
                    candidate.change.state.terms.none { it.id == suffix.id } &&
                        candidate.change.state.droppedTerms.any {
                            it.id == suffix.id && it.mergedIntoTermId == suffix.feminineTargetId
                        }
                }
        }
        val candidates = permitted.filter { it.change.state != state }
        val conflicts = RuleConflictResolver.resolve(candidates)
        val losers = conflicts.mapTo(mutableSetOf()) { it.loser }
        val ordered = candidates.filterNot { it in losers }.sortedWith(candidateOrder(state))
        val paraChoice = ordered.firstOrNull()
        // परनित्यान्तरङ्गापवादानामुत्तरोत्तरं बलीयः: apavāda is settled above; antaraṅga outranks nitya, nitya outranks para.
        val antarangaChoice = paraChoice?.let { para -> antarangaOver(para, ordered.drop(1)) }
        val nityaChoice = if (antarangaChoice == null) paraChoice?.let { para -> nityaOver(para, ordered.drop(1), state) } else null
        val override = antarangaChoice ?: nityaChoice
        val selected = override ?: paraChoice ?:
            // A standing niṣedha has nothing more to do once it has spoken.
            permitted.firstOrNull { it.sutra !is dev.panini.ashtadhyayi.StandingNishedha }
        val allConflicts = if (override != null && paraChoice != null) {
            conflicts + RuleConflict(paraChoice, override, if (antarangaChoice != null) ANTARANGA_REASON else NITYA_REASON)
        } else conflicts
        return RuleSelection(candidates, allConflicts, selected, refusals)
    }

    /** The sūtras outside the Tripādī that see a Tripādī rule's result. */
    private fun seesTripadi(number: String, state: DerivationState): Boolean = when (number) {
        // 1.1.12 specifically sees adas mutva despite pūrvatrāsiddham (Kāśikā/Nyāsa on adaso māt: vacanasāmarthya).
        "1.1.12" -> state.substitutions.any { it.sutra == "8.2.80" || it.sutra == "8.2.81" }
        // 8.2.2 makes the lopa of न् unseen only for सुप्, accent, saṃjñā and तुक्: ऊष्मायते, राजीयति.
        "7.4.25", "7.4.33" -> state.appliedSutras.any { it == "8.2.7" } && state.terms.last().upadesha in setOf("क्यच्", "क्यङ्", "क्यष्")
        "6.1.113", "6.1.114" -> state.appliedSutras.any { it == "8.2.66" || it == "8.2.68" }
        "6.3.111", "6.3.112", "6.3.113" -> state.substitutions.any { (it.sutra == "8.3.13" || it.sutra == "8.3.14") && it.replacement.isEmpty() }
        "6.1.87" -> state.substitutions.lastOrNull()?.sutra.let { it == "6.1.113" || it == "6.1.114" }
        // सिज्लोप एकादेशे सिद्धो वाच्यः (vārttika on 8.2.28): the ekādeśa sees सिच्'s lopa, so इ+ईत् is ईत् (अपठीत्).
        "6.1.101" -> state.droppedTerms.any { it.droppedBySutra == "8.2.28" }
        // The ओ of any word that 6.1.113 and 6.1.87 have just made: यशोऽत्र मनोऽत्र.
        "6.1.109" -> state.substitutions.zipWithNext().any { (utva, guna) -> utva.sutra == "6.1.113" && guna.sutra == "6.1.87" && utva.targetId == guna.targetId }
        in ENG_PRAKRTIBHAVA -> state.substitutions.takeLast(2).let { changes ->
            changes.size == 2 && changes[0].sutra == "6.1.113" && changes[1].sutra == "6.1.87" && changes[0].targetId == changes[1].targetId }
        else -> false
    }

    /**
     * अल्पापेक्षमन्तरङ्गम्: of two rules at one site, the one whose nimittas lie nearer (inside the aṅga rather
     * than in the following affix) is antaraṅga and applies first. Only sūtras that state their sentence say
     * where their nimittas lie.
     */
    private fun antarangaOver(para: RuleCandidate, rivals: List<RuleCandidate>): RuleCandidate? {
        val paraReach = (para.sutra as? VakyaSutra)?.vakya?.reach ?: return null
        return rivals.firstOrNull { rival ->
            val reach = (rival.sutra as? VakyaSutra)?.vakya?.reach
            reach != null && reach < paraReach && rival.changedTargetIds.intersect(para.changedTargetIds).isNotEmpty()
        }
    }

    /**
     * परनित्यान्तरङ्गापवादानामुत्तरोत्तरं बलीयः: a nitya rule overrides para.
     * कृताकृतप्रसङ्गी नित्यः — a rival is nitya when it still applies after the
     * para rule has applied, while the para rule no longer applies once the
     * rival has (it is then anitya). If both stay applicable, para stands.
     */
    private fun nityaOver(para: RuleCandidate, rivals: List<RuleCandidate>, state: DerivationState): RuleCandidate? {
        if (!takesPartInNitya(para)) return null
        val domain = agendaDomain(para.sutra)
        return rivals.firstOrNull { rival ->
            // Vipratiṣedha needs two rules at one site: unrelated operations are not rivals.
            takesPartInNitya(rival) && agendaDomain(rival.sutra) == domain &&
                // वार्णादाङ्गं बलीयः: an aṅga operation outranks one conditioned by sounds alone, nitya or not.
                !(para.sutra.isAngaKarya() && !rival.sutra.isAngaKarya()) &&
                rival.changedTargetIds.intersect(para.changedTargetIds).isNotEmpty() &&
                appliesAlike(rival, state, para.change.state) &&
                !stillApplies(para.sutra, rival.change.state)
        }
    }

    /**
     * शब्दान्तरस्य प्राप्नुवन् विधिरनित्यः: a rule that would apply after the other only to a changed form is not
     * nitya. It must make the same change to the same terms it makes now.
     */
    private fun appliesAlike(rival: RuleCandidate, now: DerivationState, after: DerivationState): Boolean {
        if (!stillApplies(rival.sutra, after)) return false
        val change = runCatching { rival.sutra.apply(after) }.getOrNull() ?: return false
        val delta = DerivationDelta.between(after, change.state)
        val targets = buildSet {
            addAll(delta.changedTerms.map { it.after.id }); addAll(delta.removedTerms.map { it.id }); addAll(delta.addedTerms.map { it.id })
        }
        // The same operation: the same sounds replaced by the same sounds in the same terms. The term as a whole
        // differs, since the other rule has changed it meanwhile.
        fun operation(before: DerivationState, after: DerivationState) =
            after.substitutions.drop(before.substitutions.size).map { Triple(it.targetId, it.source, it.replacement) }
        return targets == rival.changedTargetIds && operation(after, change.state) == operation(now, rival.change.state)
    }

    /**
     * Books 1–5 introduce affixes and their substitutes for what the speaker means, in the order of the prakriyā;
     * the strength of rival operations is a question for the operations of books 6–7. Only a sūtra that states its
     * sentence ([VakyaSutra], checked against its code by VakyaParityTest) can be asked whether it would still apply:
     * hand-written conditions often refuse states the grammar allows (7.2.117 after 6.4.148's lopa), which would make
     * a rule look anitya when it is not.
     */
    private fun takesPartInNitya(candidate: RuleCandidate): Boolean =
        candidate.sutra is VakyaSutra && candidate.sutra.krama >= 610000 && !candidate.sutra.isTripadi() && !candidate.sutra.optional && !candidate.sutra.hasAlternatives &&
            candidate.sutra.stage != SutraStage.IT_PROCESSING && agendaDomain(candidate.sutra) == 3

    private fun stillApplies(sutra: DerivationSutra, state: DerivationState): Boolean = runCatching {
        val visible = RuleVisibility.view(sutra, state, sutraMap)
        RuleVisibility.permits(sutra, state) && isDerivationEligible(sutra, visible) && sutra.matches(visible) &&
            sutra.apply(state).let { it.applied && it.state != state }
    }.getOrDefault(false)

    /**
     * Affixes of the third book are introduced for what the speaker means (vivakṣā). When a kṛt affix is asked
     * for, no other affix is meant. When a finite verb is asked for, no kṛt affix is meant: 3.1.93 कृदतिङ् makes
     * every affix taught under 3.1.91 धातोः kṛt except a tiṅ, and the lakāra itself is what was asked for.
     */
    private fun unmeantAffix(candidate: RuleCandidate, state: DerivationState): Boolean {
        val context = state.effectiveContext
        val meant = context.requestedKrt
        if (candidate.sutra.krama !in 310001..349999) return false
        if (meant.isNotEmpty()) return candidate.delta.addedTerms.any { term ->
            // आय, ईयङ् and णिङ् make the stem the kṛt affix goes on (3.1.31): गोपायिता.
            term.kind == TermKind.PRATYAYA && term.upadesha !in meant && term.upadesha !in context.requestedSanadi && term.upadesha !in setOf("आय", "ईयङ्", "णिङ्") &&
                // खश् and श are सार्वधातुक, so a vikaraṇa stands before them: जनमेजय.
                !(state.terms.lastOrNull()?.let { it.id == "krt" && it.upadesha in dev.panini.ashtadhyayi.shitKrt } == true && term.upadesha in setOf("शप्", "श्यन्", "श्नु", "श", "यक्", "श्नम्", "श्ना", "उ", "णिच्"))
        }
        // 3.4.117 lets लिट् be sārvadhātuka in the Veda, and so brings its श्नु: सुन्विरे.
        if (context.rupa.lakara == null || candidate.sutra.krama < 310091 || candidate.sutra.sutra == "3.4.117") return false
        return candidate.delta.addedTerms.any { term ->
            term.kind == TermKind.PRATYAYA && term.sourceTingAffix == null && term.upadesha !in LADESHA_KRT &&
                Lakara.entries.none { it.upadesha == term.upadesha } && term.upadesha !in context.requestedSanadi
        }
    }

    private fun isDerivationEligible(sutra: DerivationSutra, state: DerivationState): Boolean {
        if (deferTripadiUntilPada && sutra.isTripadi() && state.stage < DerivationStage.PADA_FORMED) return false
        // Facts about the state alone are read once per state, not once per sūtra (selection asks ~800 sūtras).
        val facts = stateFacts.get().let { cached ->
            if (cached.state === state) cached else StateFacts(state).also { stateFacts.set(it) }
        }
        val isPadaBoundaryDerivation = facts.isPadaBoundaryDerivation
        if (isPadaBoundaryDerivation && sutra.stage !in SutraStage.sandhiPhases &&
            sutra.sutra !in PRAGRHYA_PREREQUISITES && // Licensed pragṛhya prerequisites of external sandhi.
            !(sutra.stage == SutraStage.IT_PROCESSING && facts.hasPendingItProcessing)
        ) return false
        if (!isPadaBoundaryDerivation && sutra.scope == SutraScope.PADA_BOUNDARY) return false

        val activeDomains = rules.adhikaras[sutra.sutra] ?: emptyList()
        if (!activeDomains.all { domain ->
                domain.sutra in state.activeAdhikaras ||
                    facts.domainMatches.getOrPut(domain.sutra) { domain.matches(state) }
            }) return false
        // A sūtra that states its sentence is asked only where the sentence holds: its sthānī is present and its
        // nimitta follows. VakyaParityTest keeps each sentence at least as wide as the sūtra's own matches().
        return !prefilterBySentence || sutra !is dev.panini.ashtadhyayi.vakya.VakyaSutra ||
            dev.panini.ashtadhyayi.vakya.VakyaReader.admits(sutra.vakya, state)
    }

    private class StateFacts(val state: DerivationState?) {
        val isPadaBoundaryDerivation: Boolean = state != null &&
            state.samjnas.count { it.samjna == Samjna.PADA } >= 2 &&
            state.allEffectiveTerms.none { it.kind == TermKind.DHATU || it.kind == TermKind.PRATYAYA } &&
            state.terms.none { it.kind == TermKind.ADESHA }
        val hasPendingItProcessing: Boolean = state?.terms?.any { it.itProcessingPending } == true
        val domainMatches = HashMap<String, Boolean>()
        private var governs: ByteArray? = null

        /** Whether the headings (adhikāra) over [rule] hold here; asked once for all the rules under the same headings. */
        fun governed(rule: Rule, table: RuleTable): Boolean {
            val known = governs ?: ByteArray(table.headings.size).also { governs = it }
            if (known[rule.heading] == 0.toByte()) known[rule.heading] = if (table.headings[rule.heading].all { domain ->
                    domain.sutra in state!!.activeAdhikaras || domainMatches.getOrPut(domain.sutra) { domain.matches(state) }
                }) 1 else 2
            return known[rule.heading] == 1.toByte()
        }
    }

    /** What is fixed about a sūtra, read once and not again at every step. */
    private class Rule(val sutra: DerivationSutra, val index: Int, val heading: Int) {
        val number = sutra.sutra
        val krama = sutra.krama
        val stage = sutra.stage
        val tripadi = krama >= 820000
        val asiddhavat = sutra.visibility == SutraVisibility.ASIDDHAVAT
        val permitted = when (sutra.visibility) {
            SutraVisibility.NORMAL -> true
            SutraVisibility.ASIDDHAVAT -> sutra.isAbhiya()
            SutraVisibility.ASIDDHA -> tripadi
        }
        val atBoundary = stage in SutraStage.sandhiPhases || number in PRAGRHYA_PREREQUISITES
        val padaBoundaryOnly = sutra.scope == SutraScope.PADA_BOUNDARY
        val vakya = sutra as? VakyaSutra
    }

    /** The sūtras of an engine, sorted by where they can apply at all; each list keeps their order. */
    private class RuleTable(sutras: List<DerivationSutra>) {
        val byNumber = sutras.associateBy { it.sutra }
        val size = sutras.size
        val designation = sutras.filter { it.krama in 130002..130008 }
        val adhikaras: Map<String, List<DerivationSutra>> = sutras.filter { it.role is SutraRole.Adhikara }.let { all ->
            sutras.associate { sutra ->
                sutra.sutra to all.filter { domain ->
                    val role = domain.role as SutraRole.Adhikara
                    sutra.krama in (role.customStartKrama ?: domain.krama)..role.endKrama &&
                        (sutra as? dev.panini.ashtadhyayi.TaddhitaAffixSutra)?.ungoverned != true
                }
            }
        }
        /** The distinct sets of headings; a rule names its own by number. */
        val headings: List<List<DerivationSutra>> = adhikaras.values.distinct()
        private val all = headings.withIndex().associate { (i, it) -> it to i }.let { at -> sutras.mapIndexed { index, it -> Rule(it, index, at.getValue(adhikaras.getValue(it.sutra))) } }
        // Arrays, since every step of every derivation goes through one of them.
        val itProcessing = all.filter { it.stage == SutraStage.IT_PROCESSING }.toTypedArray()
        private val permitted = all.filter { it.permitted }
        // A rule that sees an earlier state (asiddhavat) is asked about that state, so it is in both.
        val atBoundary = permitted.filter { it.asiddhavat || it.atBoundary }.toTypedArray()
        val inWord = permitted.filter { it.asiddhavat || !it.padaBoundaryOnly }.toTypedArray()
        val atBoundaryLate = atBoundary.filter(::remainsLate).toTypedArray()
        val inWordLate = inWord.filter(::remainsLate).toTypedArray()
        private fun remainsLate(rule: Rule) = rule.tripadi || rule.number in SEES_TRIPADI
    }

    private val stateFacts: ThreadLocal<StateFacts> = ThreadLocal.withInitial { StateFacts(null) }

    private companion object {
        /**
         * Kṛt affixes taught in place of a lakāra (3.2.106–107 कानच्, क्वसुँ; 3.2.124 ff. and 3.3.14 शतृ, शानच्). They are
         * the asked-for lakāra itself, standing as its substitute (1.1.56 स्थानिवदादेशः), so the gate lets them through.
         */
        val LADESHA_KRT = setOf("शतृँ", "शतृ", "शानच्", "कानच्", "क्वसुँ", "क्वसु")
        val PRAGRHYA_PREREQUISITES = setOf("1.1.11", "1.1.12", "1.1.13", "1.1.14", "1.1.15", "1.1.16", "1.1.17", "1.1.18", "1.1.19")
        const val NITYA_REASON = "Nitya overrides para (कृताकृतप्रसङ्गी नित्यः)"
        const val ANTARANGA_REASON = "Antaraṅga overrides nitya and para (अल्पापेक्षमन्तरङ्गम्)"
        /** They keep the ओ of 6.1.87 from 6.1.109, so they see it as 6.1.109 does: शिरो अपश्यम्. */
        val ENG_PRAKRTIBHAVA = setOf("6.1.115", "6.1.116", "6.1.117", "6.1.118", "6.1.119", "6.1.120", "6.1.121")
        /** The sūtras [seesTripadi] answers for. */
        val SEES_TRIPADI = setOf("1.1.12", "6.1.87", "6.1.101", "6.1.109", "6.1.113", "6.1.114", "6.3.111", "6.3.112", "6.3.113", "7.4.25", "7.4.33") + ENG_PRAKRTIBHAVA
        private val ruleTables = java.util.concurrent.ConcurrentHashMap<List<DerivationSutra>, RuleTable>()

        /**
         * This is an agenda, not a conflict-strength score.  Technical labels
         * must be established before an operation consumes them; after that,
         * textual order is used only to choose the next independent action.
         */
        fun candidateOrder(state: DerivationState) = compareBy<RuleCandidate>(
            { candidate ->
                val introducesRequestedRawAffix = candidate.delta.addedTerms.any { term ->
                    term.itProcessingPhase == ItProcessingPhase.RAW_UPADESHA &&
                        term.upadesha in state.effectiveContext.requestedSanadi
                }
                // आय and णिङ् are chosen before सन् goes on the stem (3.1.31), as early as सन् itself.
                val choosesStem = candidate.sutra.sutra in setOf("3.1.28", "3.1.30") && "सन्" in state.effectiveContext.requestedSanadi
                if ((introducesRequestedRawAffix || choosesStem) && state.stage != DerivationStage.INITIAL) 0 else 1
            },
            { candidate ->
                if (candidate.sutra.sutra == "1.3.9" && state.terms.any {
                        it.itProcessingPending || it.itDesignations.isNotEmpty()
                    }) 4
                // The तातङ् of 7.1.35 replaces the whole ending; being ङित् it must stand before the aṅga rules that look at
                // that ending (Kāśikā: ङित्करणं गुणवृद्धिप्रतिषेधार्थम्): स्तुतात्, ब्रूतात्, not *स्तौतात्, *ब्रवीतात्.
                else if (candidate.sutra.sutra == "7.1.35") 1
                else if (candidate.sutra.sutra == "3.4.92" && "7.3.84" in state.appliedSutras) 2
                else if (candidate.sutra.sutra == "3.4.93" && state.allEffectiveTerms.any { "3.4.92" in it.establishedBySutras }) 2
                else agendaDomain(candidate.sutra)
            },
            { it.sutra.isTripadi() },
            { if (it.sutra.isTripadi()) it.sutra.krama else -it.sutra.krama },
        )

        fun agendaDomain(sutra: DerivationSutra): Int = when {
            sutra.role == SutraRole.Samjna || sutra.role is SutraRole.Paribhasha || sutra.role == SutraRole.Atidesha -> 0
            sutra.role is SutraRole.Adhikara || sutra.role == SutraRole.Anuvrtti -> 1
            // Competing apavādas are resolved above. An unrelated later
            // Tripādī apavāda must not jump ahead and hide earlier work.
            sutra.isTripadi() -> 3
            sutra.role == SutraRole.Nishedha || sutra.role == SutraRole.Niyama || sutra.role == SutraRole.Apavada -> 2
            else -> 3
        }

    }
}

internal fun DerivationSutra.isTripadi(): Boolean = krama >= 820000
internal fun DerivationSutra.isAbhiya(): Boolean = krama in 640022..640129
/** 6.4.1 अङ्गस्य governs to the end of the seventh book. */
internal fun DerivationSutra.isAngaKarya(): Boolean = krama in 640001..740097

/**
 * The sūtras that do not apply to [state], each with the parts of the state it looked at to say so (0: not known).
 * Most steps only add a name or a heading, so at the next state most of these answers still stand.
 */
private class Refusals(val state: DerivationState, val partsRead: IntArray)

/** Marks an answer as known even if the sūtra read nothing. */
private const val REFUSED = 1 shl 30

private data class RuleSelection(
    val candidates: List<RuleCandidate>,
    val conflicts: List<RuleConflict>,
    val selected: RuleCandidate?,
    val refusals: Refusals,
)

fun DerivationResult.verifyDerivation(
    selectionSutra: String,
    expectedAffixUpadesha: String,
    requiredSutras: Set<String>,
    expectedStage: DerivationStage
) {
    val selectedAffix = applications
        .singleOrNull { it.sutra == selectionSutra }
        ?.delta
        ?.addedTerms
        ?.singleOrNull()
        ?.upadesha
    require(selectedAffix == expectedAffixUpadesha) {
        val recent = applications.takeLast(20).joinToString { it.sutra }
        "$selectionSutra selected $selectedAffix, but $expectedAffixUpadesha was required. Recent rules: $recent."
    }
    val appliedSutras = applications.mapTo(mutableSetOf()) { it.sutra }
    // The vowel-initial apavāda legitimately replaces the plan's general aṭ requirement.  With माङ् 6.4.74 bars it.
    val completedAat = "6.4.72" in appliedSutras && "6.1.90" in appliedSutras &&
        final.allEffectiveTerms.any { it.kind == TermKind.AGAMA && it.upadesha == "आट्" &&
            it.createdBySutra == "6.4.72" && it.droppedBySutra == "6.1.90" }
    require(requiredSutras.all { it in appliedSutras || (it == "6.4.71" && (completedAat || appliedSutras.any { rule -> rule in setOf("6.4.73", "6.4.74", "6.4.75") })) }) {
        val recentApplications = applications.takeLast(15).joinToString { "${it.sutra} (${it.before} -> ${it.after})" }
        "Incomplete derivation for $expectedAffixUpadesha; missing ${requiredSutras - appliedSutras}. Recent rules: $recentApplications."
    }
    require(final.stage.ordinal >= expectedStage.ordinal) {
        val recentApplications = applications.takeLast(10).joinToString { it.sutra }
        "Incomplete derivation for $expectedAffixUpadesha; expected at least $expectedStage, reached ${final.stage}. Recent rules: $recentApplications."
    }
}

