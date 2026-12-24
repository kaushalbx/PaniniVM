package dev.panini.derivation

import dev.panini.core.ItMarker
import dev.panini.core.SupAffix
import dev.panini.shiksha.Accent
import dev.panini.shiksha.Svara
import dev.panini.sutra.SutraStage

data class AccentedVowel(val vowel: Char, val accent: AccentType, val positionIndex: Int)

data class SvaraResult(
    val word: String,
    val udattaVowelIndex: Int,
    val vowels: List<AccentedVowel>,
    val formattedDevanagari: String,
    val rulesApplied: List<String>,
)

/** [NYIT_OR_NIT]: the affix has ञ् or न् for an it. */
enum class SvaraTriggerKind { PRATYAYA, NYIT_OR_NIT, PIT_OR_SUP, EXPLICIT_UDATTA }

data class SvaraTrigger(
    val kind: SvaraTriggerKind,
    val termId: String,
    val marker: ItMarker? = null,
    val designationSutra: String? = null,
    val vowelIndex: Int? = null,
    val lexicalSource: String? = null,
)

data class SvaraContext(val triggers: List<SvaraTrigger> = emptyList()) {
    companion object {
        /** ञ्निति: ञ् has a marker of its own; a final न् (वुन्, क्तिन्) is read from the upadeśa. */
        private fun isNyitOrNit(proof: ItMarkerProvenance, term: DerivationTerm): Boolean = proof.marker == ItMarker.NYIT ||
            proof.marker == ItMarker.GENERIC && term.upadeshaVarnas.lastOrNull() == dev.panini.shiksha.Vyanjana.NA

        fun from(state: DerivationState): SvaraContext = SvaraContext(buildList {
            state.terms.forEach { term ->
                val prefixVowels = DevanagariVowelLoci.positions(state.surfaceBeforeTerm(term.id)).size
                val termHasVowel = DevanagariVowelLoci.positions(term.surface).isNotEmpty()
                if (term.kind == TermKind.PRATYAYA && termHasVowel) {
                    add(SvaraTrigger(SvaraTriggerKind.PRATYAYA, term.id, vowelIndex = prefixVowels))
                }
                term.itMarkerProvenance.filter { term.kind == TermKind.PRATYAYA && termHasVowel && isNyitOrNit(it, term) }.forEach {
                    add(SvaraTrigger(SvaraTriggerKind.NYIT_OR_NIT, term.id, it.marker, it.designationSutra, prefixVowels))
                }
                term.itMarkerProvenance.filter { term.kind == TermKind.PRATYAYA && it.marker == ItMarker.P }.forEach {
                    add(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, term.id, it.marker, it.designationSutra, prefixVowels))
                }
                if (term.kind == TermKind.PRATYAYA && SupAffix.entries.any { affix -> term.matchesUpadesha(affix.upadesha) }) {
                    add(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, term.id, vowelIndex = prefixVowels))
                }
                val lexicalVowelIndex = term.lexicalAccentVowelIndex
                term.grammaticalAccents.filter { it.accent == AccentType.UDATTA }.forEach { accent ->
                    require(term.varnas.getOrNull(accent.varnaIndex) is Svara) { "A grammatical accent must name an operative vowel" }
                    val prefix = state.terms.takeWhile { it.id != term.id }.sumOf { it.varnas.count { sound -> sound is Svara } }
                    add(SvaraTrigger(SvaraTriggerKind.EXPLICIT_UDATTA, term.id,
                        designationSutra = accent.sutra,
                        vowelIndex = prefix + term.varnas.take(accent.varnaIndex).count { it is Svara }))
                }
                if (term.lexicalAccent == Accent.UDATTA && lexicalVowelIndex != null) {
                    add(SvaraTrigger(
                        SvaraTriggerKind.EXPLICIT_UDATTA,
                        term.id,
                        vowelIndex = prefixVowels + lexicalVowelIndex,
                        lexicalSource = term.lexicalAccentSource,
                    ))
                }
            }
            state.droppedTerms.filter {
                it.kind == TermKind.PRATYAYA && it.mergedIntoTermId != null && it.mergedAffixVowelFromEnd != null
            }.forEach { term ->
                val survivorId = requireNotNull(term.mergedIntoTermId)
                val survivor = state.terms.firstOrNull { it.id == survivorId } ?: return@forEach
                val survivorVowels = DevanagariVowelLoci.positions(survivor.surface)
                val localIndex = survivorVowels.lastIndex - requireNotNull(term.mergedAffixVowelFromEnd)
                if (localIndex !in survivorVowels.indices) return@forEach
                val vowelIndex = DevanagariVowelLoci.positions(state.surfaceBeforeTerm(survivorId)).size + localIndex
                add(SvaraTrigger(SvaraTriggerKind.PRATYAYA, term.id, vowelIndex = vowelIndex))
                term.itMarkerProvenance.filter { isNyitOrNit(it, term) }.forEach {
                    add(SvaraTrigger(SvaraTriggerKind.NYIT_OR_NIT, term.id, it.marker, it.designationSutra, vowelIndex))
                }
                term.itMarkerProvenance.filter { it.marker == ItMarker.P }.forEach {
                    add(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, term.id, it.marker, it.designationSutra, vowelIndex))
                }
                if (SupAffix.entries.any { affix -> term.matchesUpadesha(affix.upadesha) }) {
                    add(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, term.id, vowelIndex = vowelIndex))
                }
            }
            val finalWordVowel = DevanagariVowelLoci.positions(state.surface).indices.lastOrNull()
            if (finalWordVowel != null) {
                state.droppedTerms.filter { term ->
                    term.kind == TermKind.PRATYAYA && term.mergedIntoTermId == null &&
                        SupAffix.entries.any { affix -> term.matchesUpadesha(affix.upadesha) }
                }.forEach { term ->
                    add(SvaraTrigger(SvaraTriggerKind.PIT_OR_SUP, term.id, vowelIndex = finalWordVowel))
                }
            }
        })
    }
}

data class SvaraDerivation(
    val state: DerivationState,
    val applications: List<DerivationApplication>,
    val events: List<DerivationEvent>,
    val result: SvaraResult?,
)

object SvaraEngine {
    fun derive(state: DerivationState, context: SvaraContext = SvaraContext.from(state)): SvaraDerivation {
        val positions = DevanagariVowelLoci.positions(state.surface)
        if (positions.isEmpty()) return SvaraDerivation(state, emptyList(), emptyList(), null)
        if (context.triggers.none { it.kind == SvaraTriggerKind.EXPLICIT_UDATTA && it.designationSutra != null })
            SvaraSteps.of(state)?.let { steps -> return render(SvaraWalk.all(state, steps).first(), positions) }
        val explicit = context.triggers.firstOrNull { it.kind == SvaraTriggerKind.EXPLICIT_UDATTA && it.designationSutra != null }
            ?: context.triggers.firstOrNull { it.kind == SvaraTriggerKind.EXPLICIT_UDATTA }
        val prepared = state.copy(
            svaraNimittas = context.triggers.map { SvaraNimitta(SvaraNimittaKind.valueOf(it.kind.name), it.termId, it.vowelIndex) },
            svaraAssignments = explicit?.let {
                val index = requireNotNull(it.vowelIndex) { "An explicit udātta trigger requires a vowel index." }
                listOf(SvaraAssignment(index, AccentType.UDATTA, it.designationSutra?.let(SvaraAssignmentSource::Sutra)
                    ?: SvaraAssignmentSource.Lexical(it.lexicalSource ?: it.termId)))
            }.orEmpty(),
        )
        val derivation = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutrasAt(SutraStage.SVARA))
            .derive(prepared, DerivationConfig(validateFinalItProcessing = false, computeSvara = false))
        if (derivation.final.svaraAssignments.none { it.accent == AccentType.UDATTA }) {
            return SvaraDerivation(derivation.final, derivation.applications, derivation.events.filterNot { it is DerivationEvent.Completed }, null)
        }
        val assignments = derivation.final.svaraAssignments.associateBy { it.vowelIndex }
        // Words joined after each was finished (सम् + अकरोत्) are not one pada, so no accent is settled for the whole.
        if (assignments.size < positions.size) return SvaraDerivation(state, emptyList(), emptyList(), null)
        val udatta = derivation.final.svaraAssignments.single { it.accent == AccentType.UDATTA }.vowelIndex
        val vowels = positions.mapIndexed { index, position -> AccentedVowel(state.surface[position], assignments.getValue(index).accent, position) }
        val result = SvaraResult(
            state.surface, udatta, vowels, format(state.surface, positions, udatta),
            derivation.applications.map { it.trace + ": " + it.explanation },
        )
        return SvaraDerivation(derivation.final, derivation.applications, derivation.events.filterNot { it is DerivationEvent.Completed }, result)
    }

    /** Every accent a verb or kṛt word may have by the optional rules; null where [derive] does not walk the word. */
    fun alternatives(state: DerivationState): List<SvaraDerivation>? {
        val positions = DevanagariVowelLoci.positions(state.surface)
        return SvaraSteps.of(state)?.let { steps -> SvaraWalk.all(state, steps).map { render(it, positions) } }
    }

    private fun render(accented: SvaraWalk.Accented, positions: List<Int>): SvaraDerivation {
        val state = accented.state
        val assignments = state.svaraAssignments.associateBy { it.vowelIndex }
        val carrier = state.svaraAssignments.single { it.accent != AccentType.ANUDATTA }.vowelIndex
        val vowels = positions.mapIndexed { index, position -> AccentedVowel(state.surface[position], assignments.getValue(index).accent, position) }
        return SvaraDerivation(state, accented.applications, emptyList(),
            SvaraResult(state.surface, carrier, vowels, format(state.surface, positions, carrier), accented.applications.map { it.trace + ": " + it.explanation }))
    }

    fun computeSvara(word: String, context: SvaraContext = SvaraContext()): SvaraResult {
        val state = DerivationState(listOf(DerivationTerm("svara-pada", word, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL)
        return requireNotNull(derive(state, context).result) { "No grammatical or lexical rule established an udātta for $word." }
    }

    private fun format(word: String, positions: List<Int>, udatta: Int): String = buildString {
        var vowel = 0
        word.indices.forEach { index ->
            append(word[index])
            if (index in positions) {
                if (vowel != udatta) append('\u0952')
                vowel++
            }
        }
    }
}

/** Adds the final svara stage to a manually assembled result without inventing missing evidence. */
fun DerivationResult.completeSvara(context: SvaraContext = SvaraContext.from(final)): DerivationResult {
    if (svaraResult != null || final.surface.isBlank()) return this
    val svara = SvaraEngine.derive(final, context)
    val completedApplications = applications + svara.applications
    return copy(
        final = svara.state,
        applications = completedApplications,
        events = events.filterNot { it is DerivationEvent.Completed } + svara.events +
            DerivationEvent.Completed(svara.state, completedApplications.size),
        svaraResult = svara.result,
    )
}
