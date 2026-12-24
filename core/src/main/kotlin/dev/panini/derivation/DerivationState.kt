package dev.panini.derivation

import dev.panini.shiksha.OrthographicSign

import dev.panini.core.DhatuGana
import dev.panini.core.ItMarker
import dev.panini.core.LopaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Accent
import dev.panini.shiksha.LexicalUse
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Varna
import dev.panini.shiksha.VarnaToken
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.OrthographicSignPlacement
import dev.panini.shiksha.SanskritText
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.toSanskritText
import dev.panini.shiksha.renderWithOrthographicSigns

/**
 * The shared state passed through an Ashtadhyayi derivation.
 */
class DerivationState(
    terms: List<DerivationTerm>,
    droppedTerms: List<DerivationTerm> = emptyList(),
    samjnas: Set<SamjnaAssignment> = emptySet(),
    stage: DerivationStage = DerivationStage.INITIAL,
    context: DerivationalContext = DerivationalContext(),
    activeAdhikaras: Set<String> = emptySet(),
    inheritedAnuvrtti: Set<String> = emptySet(),
    blockedSutras: Map<String, String> = emptyMap(),
    blockedOperations: Map<BlockedOperationDomain, String> = emptyMap(),
    halantyamExemptTermIds: Set<String> = emptySet(),
    varnaComparisons: Set<VarnaComparison> = emptySet(),
    substitutions: List<VarnaSubstitution> = emptyList(),
    appliedSutras: List<String> = emptyList(),
    svaraNimittas: List<SvaraNimitta> = emptyList(),
    svaraAssignments: List<SvaraAssignment> = emptyList(),
    boundaryRuleBlocks: Map<BoundaryRuleKey, String> = emptyMap(),
    nonAdvancingTripadiApplications: Set<Int> = emptySet(),
) {
    // Each part is read through a getter that notes it was read, so that an engine knows what an answer about a state rests on.
    private var reads = 0
    private val termsPart: List<DerivationTerm> = terms
    val terms: List<DerivationTerm> get() { reads = reads or 1; return termsPart }
    private val droppedTermsPart: List<DerivationTerm> = droppedTerms
    val droppedTerms: List<DerivationTerm> get() { reads = reads or 2; return droppedTermsPart }
    private val samjnasPart: Set<SamjnaAssignment> = samjnas
    val samjnas: Set<SamjnaAssignment> get() { reads = reads or 4; return samjnasPart }
    private val stagePart: DerivationStage = stage
    val stage: DerivationStage get() { reads = reads or 8; return stagePart }
    private val contextPart: DerivationalContext = context
    val context: DerivationalContext get() { reads = reads or 16; return contextPart }
    private val activeAdhikarasPart: Set<String> = activeAdhikaras
    val activeAdhikaras: Set<String> get() { reads = reads or 32; return activeAdhikarasPart }
    private val inheritedAnuvrttiPart: Set<String> = inheritedAnuvrtti
    val inheritedAnuvrtti: Set<String> get() { reads = reads or 64; return inheritedAnuvrttiPart }
    private val blockedSutrasPart: Map<String, String> = blockedSutras
    val blockedSutras: Map<String, String> get() { reads = reads or 128; return blockedSutrasPart }
    private val blockedOperationsPart: Map<BlockedOperationDomain, String> = blockedOperations
    val blockedOperations: Map<BlockedOperationDomain, String> get() { reads = reads or 256; return blockedOperationsPart }
    private val halantyamExemptTermIdsPart: Set<String> = halantyamExemptTermIds
    val halantyamExemptTermIds: Set<String> get() { reads = reads or 512; return halantyamExemptTermIdsPart }
    private val varnaComparisonsPart: Set<VarnaComparison> = varnaComparisons
    val varnaComparisons: Set<VarnaComparison> get() { reads = reads or 1024; return varnaComparisonsPart }
    private val substitutionsPart: List<VarnaSubstitution> = substitutions
    val substitutions: List<VarnaSubstitution> get() { reads = reads or 2048; return substitutionsPart }

    private val appliedSutrasPart: List<String> = appliedSutras
    /** Applied grammatical rules, separate from concrete varṇa substitutions. */
    val appliedSutras: List<String> get() { reads = reads or 4096; return appliedSutrasPart }
    private val svaraNimittasPart: List<SvaraNimitta> = svaraNimittas
    val svaraNimittas: List<SvaraNimitta> get() { reads = reads or 8192; return svaraNimittasPart }
    private val svaraAssignmentsPart: List<SvaraAssignment> = svaraAssignments
    val svaraAssignments: List<SvaraAssignment> get() { reads = reads or 16384; return svaraAssignmentsPart }

    private val boundaryRuleBlocksPart: Map<BoundaryRuleKey, String> = boundaryRuleBlocks
    /** Prohibitions scoped to a particular adjacent pair, not the whole derivation. */
    val boundaryRuleBlocks: Map<BoundaryRuleKey, String> get() { reads = reads or 32768; return boundaryRuleBlocksPart }

    private val nonAdvancingTripadiApplicationsPart: Set<Int> = nonAdvancingTripadiApplications
    /** Exact application indices that retained sounds rather than advancing
     * the phonological Tripādī frontier. Rule alternatives can differ here. */
    val nonAdvancingTripadiApplications: Set<Int> get() { reads = reads or 65536; return nonAdvancingTripadiApplicationsPart }

    /** This state as a separate object, whose [partsRead] no one else touches. */
    fun observed(): DerivationState = copy()

    /** The parts of an [observed] state read since the last call, one bit each. */
    fun partsRead(): Int = reads.also { reads = 0 }

    /** The parts that are not the very same objects in [other], as the bits of [partsRead]. */
    fun partsChangedFrom(other: DerivationState): Int {
        var changed = 0
        if (termsPart !== other.termsPart) changed = changed or 1
        if (droppedTermsPart !== other.droppedTermsPart) changed = changed or 2
        if (samjnasPart !== other.samjnasPart) changed = changed or 4
        if (stagePart !== other.stagePart) changed = changed or 8
        if (contextPart !== other.contextPart) changed = changed or 16
        if (activeAdhikarasPart !== other.activeAdhikarasPart) changed = changed or 32
        if (inheritedAnuvrttiPart !== other.inheritedAnuvrttiPart) changed = changed or 64
        if (blockedSutrasPart !== other.blockedSutrasPart) changed = changed or 128
        if (blockedOperationsPart !== other.blockedOperationsPart) changed = changed or 256
        if (halantyamExemptTermIdsPart !== other.halantyamExemptTermIdsPart) changed = changed or 512
        if (varnaComparisonsPart !== other.varnaComparisonsPart) changed = changed or 1024
        if (substitutionsPart !== other.substitutionsPart) changed = changed or 2048
        if (appliedSutrasPart !== other.appliedSutrasPart) changed = changed or 4096
        if (svaraNimittasPart !== other.svaraNimittasPart) changed = changed or 8192
        if (svaraAssignmentsPart !== other.svaraAssignmentsPart) changed = changed or 16384
        if (boundaryRuleBlocksPart !== other.boundaryRuleBlocksPart) changed = changed or 32768
        if (nonAdvancingTripadiApplicationsPart !== other.nonAdvancingTripadiApplicationsPart) changed = changed or 65536
        return changed
    }

    fun isBlockedAtBoundary(sutra: String, leftId: String, rightId: String): Boolean =
        BoundaryRuleKey(sutra, leftId, rightId) in boundaryRuleBlocks

    fun blockAtBoundary(sutra: String, leftId: String, rightId: String, blocker: String): DerivationState =
        copy(boundaryRuleBlocks = boundaryRuleBlocks + (BoundaryRuleKey(sutra, leftId, rightId) to blocker))

    init {
        require(terms.isNotEmpty()) { "A derivation requires at least one term." }
    }

    /** Validates the it-processing boundary for workflows that have completed migration. */
    fun requireCompleteItProcessing(): DerivationState {
        require(terms.none { it.feminineTargetId != null }) {
            "A completed derivation cannot retain an uncomposed owned feminine suffix."
        }
        require(terms.none { it.pendingBaseComposition != null }) {
            "A completed derivation cannot retain pending base composition."
        }
        require(terms.none { it.kind == TermKind.ADESHA }) {
            "A completed derivation cannot retain an unintegrated ādeśa carrier."
        }
        // An empty scope names no operative upadeśa varṇa (an affix stated after its it-analysis), so nothing is pending.
        require(allEffectiveTerms.none { !it.itUpadeshaVarnaIndices.isNullOrEmpty() }) {
            "A completed derivation cannot retain a pending scoped upadesha."
        }
        require(allEffectiveTerms.none { it.pendingRutvaUpadeshaIndex != null }) {
            "A completed derivation cannot contain a fresh unprocessed ru substitution."
        }
        require(allEffectiveTerms.none { it.itProcessingPhase != ItProcessingPhase.PROCESSED }) {
            val incomplete = allEffectiveTerms.filter { it.itProcessingPhase != ItProcessingPhase.PROCESSED }
                .joinToString { "${it.id}:${it.surface}:${it.itProcessingPhase}" }
            "A completed derivation cannot contain incomplete it-processing: $incomplete."
        }
        require(allEffectiveTerms.none { it.itDesignations.isNotEmpty() }) {
            val pending = allEffectiveTerms.filter { it.itDesignations.isNotEmpty() }
                .joinToString { "${it.id}:${it.surface}=${it.itDesignations}" }
            "A completed derivation cannot contain unconsumed it-designations: $pending."
        }
        require(allEffectiveTerms.none { it.deferredItDesignations.isNotEmpty() }) {
            val pending = allEffectiveTerms.filter { it.deferredItDesignations.isNotEmpty() }
                .joinToString { "${it.id}:${it.surface}=${it.deferredItDesignations}" }
            "A completed derivation cannot contain deferred it-designations: $pending."
        }
        return this
    }

    val surface: String
        get() = combinedSurface(terms)

    val rawJoinedSurface: String
        get() {
            val nonExistentOrEmptyFiltered = terms.filter { it.surface.isNotEmpty() }
            if (nonExistentOrEmptyFiltered.size > 1) {
                return nonExistentOrEmptyFiltered.joinToString(" + ") { it.surface }
            }
            return combinedSurface(terms)
        }

    private fun combinedSurface(termList: List<DerivationTerm>): String {
        return termList.fold("") { rendered, term ->
            val next = term.surface
            if (rendered.lastOrNull()?.let(Varnamala::isConsonant) == true && next.firstOrNull() == 'अ') {
                rendered + next.drop(1)
            } else if (rendered.endsWith('्') && next.firstOrNull() == 'अ') {
                rendered.dropLast(1) + next.drop(1)
            } else if (rendered.endsWith('्') && next.firstOrNull() == 'आ') {
                rendered.dropLast(1) + "ा" + next.drop(1)
            } else if (rendered.endsWith('्') && next.firstOrNull() in setOf('इ', 'ई', 'उ', 'ऊ', 'ऋ', 'ॠ', 'ऌ', 'ए', 'ऐ', 'ओ', 'औ')) {
                val vowelSign = when (next.first()) {
                    'इ' -> "ि"
                    'ई' -> "ी"
                    'उ' -> "ु"
                    'ऊ' -> "ू"
                    'ऋ' -> "ृ"
                    'ॠ' -> "ॄ"
                    'ऌ' -> "ॢ"
                    'ए' -> "े"
                    'ऐ' -> "ै"
                    'ओ' -> "ो"
                    'औ' -> "ौ"
                    else -> error("Unsupported independent vowel ${next.first()}")
                }
                rendered.dropLast(1) + vowelSign + next.drop(1)
            } else if (rendered.lastOrNull()?.let(Varnamala::isConsonant) == true &&
                next.firstOrNull() in setOf('आ', 'इ', 'ई', 'उ', 'ऊ', 'ऋ', 'ॠ', 'ऌ', 'ए', 'ऐ', 'ओ', 'औ')) {
                val vowelSign = mapOf(
                    'आ' to "ा", 'इ' to "ि", 'ई' to "ी", 'उ' to "ु", 'ऊ' to "ू", 'ऋ' to "ृ",
                    'ॠ' to "ॄ", 'ऌ' to "ॢ", 'ए' to "े", 'ऐ' to "ै", 'ओ' to "ो", 'औ' to "ौ",
                ).getValue(next.first())
                rendered + vowelSign + next.drop(1)
            } else if (rendered.endsWith('्') && next.firstOrNull() in setOf('ा', 'ि', 'ी', 'ु', 'ू', 'ृ', 'ॄ', 'ॢ', 'े', 'ै', 'ो', 'ौ')) {
                rendered.dropLast(1) + next
            } else {
                rendered + next
            }
        }
    }

    fun surfaceBeforeTerm(termId: String): String {
        val index = terms.indexOfFirst { it.id == termId }
        require(index >= 0) { "Unknown active term $termId." }
        return combinedSurface(terms.take(index))
    }

    /** Read by hundreds of sūtras at every step, so it is put together once. */
    private val everyTerm: List<DerivationTerm> = if (droppedTerms.isEmpty()) terms else terms + droppedTerms
    val allEffectiveTerms: List<DerivationTerm> get() { reads = reads or 3; return everyTerm }

    private class Answer(val value: Any?, val partsRead: Int)
    @Volatile private var answers: Map<Any, Answer> = emptyMap()

    /**
     * What [answer] says of this state, worked out the first time [question] is asked. For a question several sūtras ask
     * of the same state; the answer may depend on nothing but the state, which never changes.
     */
    fun <T> once(question: Any, answer: (DerivationState) -> T): T {
        val before = reads
        val known = answers[question] ?: run {
            reads = 0
            Answer(answer(this), reads).also { answers = answers + (question to it) }
        }
        reads = before or known.partsRead // Whoever is given the answer rests on what it rests on.
        @Suppress("UNCHECKED_CAST")
        return known.value as T
    }

    val effectiveContext: DerivationalContext
        get() = context

    fun withSamjnas(additions: Set<SamjnaAssignment>): DerivationState =
        copy(samjnas = samjnas + additions)

    /** Decode an explicitly analyzed completed-pada input at the term boundary.
     * This is not reverse application of 8.3.15 and must not fabricate a rule trace.
     * The normal engine subsequently applies actual rutva and sandhi rules. */
    fun withCompletedPadaVisargaSource(id: String, source: VisargaSource): DerivationState {
        val term = terms.single { it.id == id }
        require(term.varnas.lastOrNull() in rutvaCarrierVarnas && term.varnas.lastOrNull() != dev.panini.shiksha.Vyanjana.RA) {
            "Explicit visarga source requires a visarga-final completed pada: $id"
        }
        require(term.completedPadaVisargaInput == null || source == VisargaSource.ESTABLISHED_RU) {
            "Completed-pada input already decoded: $id"
        }
        require(term.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            term.itDesignations.isEmpty() && term.deferredItDesignations.isEmpty()) {
            "Visarga-source decoding requires completed it-processing: $id"
        }
        val underlying = when (source) {
            VisargaSource.S -> dev.panini.shiksha.Vyanjana.SA
            VisargaSource.R -> dev.panini.shiksha.Vyanjana.RA
            VisargaSource.ESTABLISHED_RU -> {
                require(term.hasRutvaAt(term.varnas.lastIndex)) {
                    "Established ru input requires an exact surviving occurrence on $id."
                }
                dev.panini.shiksha.Vyanjana.RA
            }
        }
        val decoded = replaceTermVarna(id, term.varnas.lastIndex, listOf(underlying), "completed-pada-input")
        val operative = decoded.terms.single { it.id == id }
        return decoded.replaceTerm(id, operative.copy(
            completedPadaVisargaInput = term.completedPadaVisargaInput ?: CompletedPadaVisargaInput(term.surface, source)
        )).copy(substitutions = substitutions)
    }

    fun replaceTerm(id: String, replacement: DerivationTerm): DerivationState =
        copy(terms = terms.map { if (it.id == id) replacement else it })

    /**
     * Replaces a complete non-affix surface when a grammatical rule prescribes
     * a lexical/member-level substitute rather than a single-varṇa operation.
     * Affixes must use [replaceWholeAffix] so their exact it-designations receive
     * an explicit preserve, consume, or fresh-upadeśa policy.
     */
    fun replaceWholeTermSurface(id: String, surface: String, sutra: String): DerivationState {
        val term = terms.single { it.id == id }
        require(term.kind !in itBearingCarrierKinds) {
            "$sutra must use replaceWholeAffix for ${term.kind} term $id."
        }
        require(term.itDesignations.isEmpty() && term.deferredItDesignations.isEmpty()) {
            "$sutra cannot replace $id while exact it-designations remain pending."
        }
        return replaceTerm(id, term.copy(surface = surface, rutvaOccurrences = emptyList()))
    }

    /** Applies a segment-level phonological change and records its sūtra atomically. */
    fun substituteTermSurface(
        id: String,
        surface: String,
        source: Char,
        replacement: String,
        sutra: String,
        sourceVarnaIndex: Int? = null,
        projectedPadaOrigins: List<Set<String>>? = null,
        projectedGrammaticalAccents: List<GrammaticalAccent>? = null,
        projectedRutvaOccurrences: List<RutvaOccurrence>? = null,
    ): DerivationState {
        val term = terms.singleOrNull { it.id == id }
            ?: error("Varṇa substitution $sutra requires exactly one term named $id.")
        require(surface != term.surface) { "$sutra must change the surface of $id." }
        require(term.itDesignations.all { designation ->
            designation.endExclusive <= surface.length &&
                surface.substring(designation.start, designation.endExclusive) == designation.designatedText
        }) {
            "$sutra would invalidate an exact it-designation on $id; use replaceWholeAffix with an explicit policy."
        }
        require(term.deferredItDesignations.all { designation ->
            designation.endExclusive <= surface.length &&
                surface.substring(designation.start, designation.endExclusive) == designation.designatedText
        }) {
            "$sutra would invalidate a deferred it-designation on $id; use replaceWholeAffix with an explicit policy."
        }
        val designations = term.itDesignations + term.deferredItDesignations
        if (designations.isNotEmpty()) {
            val oldTokens = term.phonologicalText.effectiveVarnas
            val newTokens = surface.toSanskritText().effectiveVarnas
            require(designations.flatMap { it.varnaIndices }.all { index ->
                index in oldTokens.indices && index in newTokens.indices &&
                    oldTokens[index].varna == newTokens[index].varna &&
                    oldTokens[index].sourceSpan == newTokens[index].sourceSpan
            }) { "$sutra would shift a designated varṇa on $id; use an explicit designation remap." }
        }
        val newTerm = term.copy(surface = surface)
        val origins = projectedPadaOrigins ?: when {
            term.completedPadaOrigins.isEmpty() -> emptyList()
            sourceVarnaIndex != null -> term.projectPadaOrigins(sourceVarnaIndex, 1, replacement.toVarnas().size)
            newTerm.varnas.size == term.varnas.size -> term.completedPadaOrigins
            term.completedPadaOrigins.distinct().size == 1 -> List(newTerm.varnas.size) { term.completedPadaOrigins.first() }
            else -> error("$sutra requires an exact pada-origin projection on $id")
        }
        require(origins.isEmpty() || origins.size == newTerm.varnas.size) { "$sutra has an incomplete pada-origin projection" }
        val accents = projectedGrammaticalAccents ?: when {
            term.grammaticalAccents.isEmpty() -> emptyList()
            sourceVarnaIndex != null -> term.projectGrammaticalAccents(sourceVarnaIndex, 1, replacement.toVarnas())
            newTerm.varnas.size == term.varnas.size -> term.grammaticalAccents
            else -> error("$sutra requires an exact grammatical-accent projection on $id")
        }
        require(accents.all { newTerm.varnas.getOrNull(it.varnaIndex) is dev.panini.shiksha.Svara }) {
            "$sutra has an invalid grammatical-accent locus on $id"
        }
        val rutva = projectedRutvaOccurrences ?: when {
            term.rutvaOccurrences.isEmpty() -> emptyList()
            sourceVarnaIndex != null -> term.projectRutvaOccurrences(sourceVarnaIndex, 1, replacement.toVarnas())
            newTerm.varnas == term.varnas -> term.rutvaOccurrences
            else -> error("$sutra requires an exact rutva-occurrence projection on $id")
        }
        require(rutva.all { newTerm.varnas.getOrNull(it.varnaIndex) in rutvaCarrierVarnas }) {
            "$sutra has an invalid rutva-occurrence locus on $id"
        }
        return replaceTerm(id, newTerm.copy(completedPadaOrigins = origins, grammaticalAccents = accents,
            rutvaOccurrences = rutva))
            .addSubstitution(
                VarnaSubstitution(
                    targetId = id,
                    source = source,
                    replacement = replacement,
                    sutra = sutra,
                    originalSurface = term.surface,
                    originalOrthographicSigns = term.orthographicSigns,
                    originalRutvaOccurrences = term.rutvaOccurrences,
                    sourceVarnaIndex = sourceVarnaIndex,
                ),
            )
    }

    /** Transitional varṇa-native entry point while substitution traces still serialize text. */
    fun substituteTermSurface(
        id: String,
        surface: String,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
        sourceVarnaIndex: Int? = null,
        projectedPadaOrigins: List<Set<String>>? = null,
        projectedGrammaticalAccents: List<GrammaticalAccent>? = null,
        projectedRutvaOccurrences: List<RutvaOccurrence>? = null,
    ): DerivationState = substituteTermSurface(
        id = id,
        surface = surface,
        source = source.devanagari.single(),
        replacement = replacement.toDevanagari(),
        sutra = sutra,
        sourceVarnaIndex = sourceVarnaIndex,
        projectedPadaOrigins = projectedPadaOrigins,
        projectedGrammaticalAccents = projectedGrammaticalAccents,
        projectedRutvaOccurrences = projectedRutvaOccurrences,
    )

    /** Applies a phonological substitution and renders explicit non-phonological signs at the term boundary. */
    fun substituteTermVarnas(
        id: String,
        varnas: List<Varna>,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
    ): DerivationState {
        val signs = terms.single { it.id == id }.orthographicSigns
        return substituteTermVarnas(id, varnas, signs, source, replacement, sutra)
    }

    /** Applies a phonological substitution and renders explicit non-phonological signs at the term boundary. */
    fun substituteTermVarnas(
        id: String,
        varnas: List<Varna>,
        orthographicSigns: List<OrthographicSignPlacement>,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
    ): DerivationState {
        val original = terms.single { it.id == id }
        val originalTokens = original.phonologicalText.effectiveVarnas
        val adjustedSigns = orthographicSigns.map { placement ->
            placement.copy(afterVarnaCount = placement.afterVarnaCount.coerceAtMost(varnas.size))
        }
        val rendered = if (adjustedSigns.isEmpty() && originalTokens.size == varnas.size) {
            SanskritText(originalTokens.mapIndexed { index, token -> token.copy(varna = varnas[index]) }).render()
        } else {
            varnas.toDevanagari(adjustedSigns)
        }
        val substituted = substituteTermSurface(id, rendered, source, replacement, sutra)
        val term = substituted.terms.single { it.id == id }
        return substituted.replaceTerm(id, term.copy(orthographicSigns = adjustedSigns))
    }

    /** Identity substitution: records a grammatical prescription without rewriting its token or signs. */
    fun retainTermVarna(id: String, index: Int, expected: Varna, sutra: String): DerivationState {
        val original = terms.single { it.id == id }
        require(original.varnas.getOrNull(index) == expected) {
            "$sutra requires the specified occurrence for an identity substitution."
        }
        return replaceTerm(id, original.copy(establishedBySutras = original.establishedBySutras + sutra))
            .addSubstitution(VarnaSubstitution(id, expected.devanagari.single(),
                listOf(expected).toDevanagari(), sutra, original.surface,
                original.orthographicSigns, index, original.rutvaOccurrences))
    }

    /** Replaces one exact occurrence, retaining unaffected annotations and remapping written signs. */
    fun replaceTermVarna(
        id: String, index: Int, replacement: List<Varna>, sutra: String,
        nasalizedReplacement: Boolean = false,
        annotationDonor: dev.panini.shiksha.VarnaToken? = null,
    ): DerivationState {
        require(!nasalizedReplacement || replacement.singleOrNull() is dev.panini.shiksha.Svara ||
            replacement.singleOrNull() in dev.panini.shiksha.VarnaToken.nasalizableSemivowels) {
            "Explicit nasalization requires one vowel or nasalizable semivowel."
        }
        val original = terms.single { it.id == id }
        val tokens = original.phonologicalText.effectiveVarnas
        require(index in tokens.indices) { "$sutra requires an existing varṇa occurrence on $id." }
        val source = tokens[index]
        val annotationSource = annotationDonor ?: source
        val nasalVowel = replacement.indexOfFirst { it is dev.panini.shiksha.Svara }
        val nasalTarget = if (annotationSource.varna in dev.panini.shiksha.VarnaToken.nasalizableSemivowels) {
            replacement.indexOfFirst { it in dev.panini.shiksha.VarnaToken.nasalizableSemivowels }
        } else if (nasalVowel >= 0) nasalVowel
        else replacement.indexOfFirst { it in dev.panini.shiksha.VarnaToken.nasalizableSemivowels }
        val inserted = replacement.mapIndexed { position, varna ->
            dev.panini.shiksha.VarnaToken(id = dev.panini.shiksha.VarnaTokenId("replacement:$id:$index:$sutra:$position"), varna = varna,
                accent = annotationSource.accent.takeIf { position == nasalVowel },
                nasalized = nasalizedReplacement || (annotationSource.nasalized && position == nasalTarget))
        }
        val result = tokens.take(index) + inserted + tokens.drop(index + 1)
        val signs = original.sourceAndCurrentSigns().mapNotNull { placement ->
            if (placement.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU &&
                placement.afterVarnaCount == index + 1 && (nasalTarget < 0 || annotationDonor != null)) null
            else placement.copy(afterVarnaCount = when {
                placement.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU && placement.afterVarnaCount == index + 1 ->
                    index + nasalTarget + 1
                placement.afterVarnaCount > index -> placement.afterVarnaCount + replacement.size - 1
                else -> placement.afterVarnaCount
            })
        }
        val rendered = SanskritText(result).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, source.varna, replacement, sutra, sourceVarnaIndex = index)
        val term = substituted.terms.single { it.id == id }
        return substituted.replaceTerm(id, term.copy(orthographicSigns = signs))
    }

    /** One-to-one replacements at exact occurrences, with a single grammatical
     * trace summarized by the first changed occurrence (as in grouped abhyāsa rules).
     * Token annotations and all written-sign boundaries remain attached to their positions.
     */
    fun replaceTermVarnaOccurrences(id: String, replacements: Map<Int, Varna>, sutra: String): DerivationState {
        val original = terms.single { it.id == id }
        val tokens = original.phonologicalText.effectiveVarnas
        require(replacements.isNotEmpty() && replacements.keys.all { it in tokens.indices })
        val changed = tokens.mapIndexed { index, token ->
            replacements[index]?.let { token.copy(varna = it) } ?: token
        }
        val signs = original.sourceAndCurrentSigns()
        val first = replacements.keys.min()
        val rendered = SanskritText(changed).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, tokens[first].varna, listOf(replacements.getValue(first)), sutra,
            sourceVarnaIndex = first, projectedGrammaticalAccents = original.grammaticalAccents.filter {
                (replacements[it.varnaIndex] ?: tokens[it.varnaIndex].varna) is dev.panini.shiksha.Svara
            }, projectedRutvaOccurrences = original.rutvaOccurrences.filter {
                (replacements[it.varnaIndex] ?: tokens[it.varnaIndex].varna) in rutvaCarrierVarnas
            })
        return substituted.replaceTerm(id, substituted.terms.single { it.id == id }.copy(orthographicSigns = signs))
    }

    /** Replaces an exact range. Mapping keys are replacement positions and values
     * are source positions relative to the consumed range; only mapped annotations survive.
     */
    fun replaceTermVarnaRange(
        id: String, fromIndex: Int, count: Int, replacement: List<Varna>,
        annotationSources: Map<Int, Int>, sutra: String,
    ): DerivationState {
        val original = terms.single { it.id == id }
        val tokens = original.phonologicalText.effectiveVarnas
        require(count > 0 && fromIndex >= 0 && fromIndex <= tokens.size - count)
        require(annotationSources.all { (target, source) -> target in replacement.indices && source in 0 until count })
        require(annotationSources.values.distinct().size == annotationSources.size)
        val inserted = replacement.mapIndexed { position, varna ->
            val source = annotationSources[position]?.let { tokens[fromIndex + it] }
            dev.panini.shiksha.VarnaToken(
                dev.panini.shiksha.VarnaTokenId("range:$id:$fromIndex:$sutra:$position"), varna,
                accent = source?.accent, nasalized = source?.nasalized == true,
            )
        }
        val end = fromIndex + count
        val signs = original.sourceAndCurrentSigns().mapNotNull { sign ->
            val mapped = annotationSources.entries.singleOrNull { it.value == sign.afterVarnaCount - fromIndex - 1 }?.key
            if (sign.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU &&
                sign.afterVarnaCount in (fromIndex + 1)..end && mapped == null) null
            else sign.copy(afterVarnaCount = when {
                sign.afterVarnaCount <= fromIndex -> sign.afterVarnaCount
                sign.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU && mapped != null -> fromIndex + mapped + 1
                sign.afterVarnaCount >= end -> sign.afterVarnaCount + replacement.size - count
                mapped != null -> fromIndex + mapped + 1
                else -> fromIndex + replacement.size
            })
        }
        val rendered = SanskritText(tokens.take(fromIndex) + inserted + tokens.drop(end)).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, tokens[fromIndex].varna, replacement, sutra,
            sourceVarnaIndex = fromIndex, projectedPadaOrigins = original.projectPadaOrigins(fromIndex, count, replacement.size),
            projectedGrammaticalAccents = original.projectGrammaticalAccents(fromIndex, count, replacement),
            projectedRutvaOccurrences = original.projectRutvaOccurrences(fromIndex, count, replacement, annotationSources))
        return substituted.replaceTerm(id, substituted.terms.single { it.id == id }.copy(orthographicSigns = signs))
    }

    /** Deletes selected occurrences together, retaining surviving token annotations.
     * Every sign is projected onto the boundary after its surviving prefix.
     */
    fun deleteTermVarnaOccurrences(id: String, indices: Set<Int>, sutra: String): DerivationState {
        val original = terms.single { it.id == id }
        val tokens = original.phonologicalText.effectiveVarnas
        require(indices.isNotEmpty() && indices.all { it in tokens.indices })
        val signs = original.sourceAndCurrentSigns().mapNotNull { sign ->
            if (sign.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU && sign.afterVarnaCount - 1 in indices) null
            else sign.copy(afterVarnaCount = sign.afterVarnaCount - indices.count { it < sign.afterVarnaCount })
        }
        val rendered = SanskritText(tokens.filterIndexed { index, _ -> index !in indices }).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, tokens[indices.min()].varna, emptyList(), sutra,
            projectedPadaOrigins = original.completedPadaOrigins.filterIndexed { index, _ -> index !in indices },
            projectedGrammaticalAccents = original.grammaticalAccents.filter { it.varnaIndex !in indices }
                .map { it.copy(varnaIndex = it.varnaIndex - indices.count { removed -> removed < it.varnaIndex }) },
            projectedRutvaOccurrences = original.rutvaOccurrences.filter { it.varnaIndex !in indices }
                .map { it.copy(varnaIndex = it.varnaIndex - indices.count { removed -> removed < it.varnaIndex }) })
        return substituted.replaceTerm(id, substituted.terms.single { it.id == id }.copy(orthographicSigns = signs))
    }

    /** Add a rendering sign without introducing a phonological substitution. */
    fun addTermOrthographicSign(id: String, placement: OrthographicSignPlacement): DerivationState {
        val original = terms.single { it.id == id }
        require(placement.afterVarnaCount in 0..original.varnas.size)
        val signs = original.sourceAndCurrentSigns().let { if (placement in it) it else it + placement }
        val changed = original.copy(
            surface = original.phonologicalText.renderWithOrthographicSigns(signs),
            orthographicSigns = signs,
        )
        return copy(terms = terms.map { if (it.id == id) changed else it })
    }

    /** Deletes an exact range and remaps surviving इत् occurrences by token position.
     * Deleting a designated occurrence still requires an explicit consumption policy.
     * Signs inside the deleted range collapse onto its surviving left boundary.
     */
    fun deleteTermVarnas(id: String, fromIndex: Int, count: Int, sutra: String): DerivationState {
        val original = terms.single { it.id == id }
        val tokens = original.phonologicalText.effectiveVarnas
        require(count > 0 && fromIndex >= 0 && fromIndex <= tokens.size - count) {
            "$sutra requires an existing nonempty varṇa range on $id."
        }
        val end = fromIndex + count
        val designations = original.itDesignations + original.deferredItDesignations
        require(designations.none { designation -> designation.varnaIndices.any { it in fromIndex until end } }) {
            "$sutra cannot delete a designated varṇa on $id without an explicit consumption policy."
        }
        if (designations.isNotEmpty()) {
            val survivors = tokens.indices.filterNot { it in fromIndex until end }
            val changed = original.replaceWholeAffixWithVarnaMapping(
                survivors.map { tokens[it].varna },
                survivors.mapIndexed { target, source -> source to target }.toMap(),
                emptySet(), sutra,
            )
            return replaceTerm(id, changed).addSubstitution(VarnaSubstitution(
                targetId = id, source = tokens[fromIndex].varna.devanagari.single(),
                replacement = "", sutra = sutra, originalSurface = original.surface,
                originalOrthographicSigns = original.orthographicSigns, sourceVarnaIndex = fromIndex,
                originalRutvaOccurrences = original.rutvaOccurrences,
            ))
        }
        val signs = original.sourceAndCurrentSigns().mapNotNull {
            if (it.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU && it.afterVarnaCount in (fromIndex + 1)..end) null
            else it.copy(afterVarnaCount = when {
                it.afterVarnaCount >= end -> it.afterVarnaCount - count
                it.afterVarnaCount > fromIndex -> fromIndex
                else -> it.afterVarnaCount
            })
        }
        val rendered = SanskritText(tokens.take(fromIndex) + tokens.drop(end)).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, tokens[fromIndex].varna, emptyList(), sutra,
            sourceVarnaIndex = fromIndex, projectedPadaOrigins = original.projectPadaOrigins(fromIndex, count, 0),
            projectedGrammaticalAccents = original.projectGrammaticalAccents(fromIndex, count, emptyList()),
            projectedRutvaOccurrences = original.projectRutvaOccurrences(fromIndex, count, emptyList()))
        return substituted.replaceTerm(id, substituted.terms.single { it.id == id }.copy(orthographicSigns = signs))
    }

    /** Inserts phonological material at a varṇa boundary and records the āgama without exposing text offsets. */
    fun insertTermVarnas(
        id: String,
        beforeVarnaIndex: Int,
        insertion: List<Varna>,
        sutra: String,
    ): DerivationState {
        val term = terms.single { it.id == id }
        require(beforeVarnaIndex in 0..term.varnas.size)
        val tokens = term.phonologicalText.effectiveVarnas
        val inserted = insertion.mapIndexed { position, varna ->
            dev.panini.shiksha.VarnaToken(
                dev.panini.shiksha.VarnaTokenId("insertion:$id:$beforeVarnaIndex:$sutra:$position"), varna,
            )
        }
        val result = tokens.take(beforeVarnaIndex) + inserted + tokens.drop(beforeVarnaIndex)
        // A sign exactly at the boundary belongs to the preceding material.
        val signs = term.sourceAndCurrentSigns().map {
            if (it.afterVarnaCount > beforeVarnaIndex) it.copy(afterVarnaCount = it.afterVarnaCount + insertion.size)
            else it
        }
        val rendered = SanskritText(result).renderWithOrthographicSigns(signs)
        val substituted = substituteTermSurface(id, rendered, '∅', insertion.toDevanagari(), sutra,
            projectedPadaOrigins = term.projectPadaOrigins(beforeVarnaIndex, 0, insertion.size),
            projectedGrammaticalAccents = term.projectGrammaticalAccents(beforeVarnaIndex, 0, insertion),
            projectedRutvaOccurrences = term.projectRutvaOccurrences(beforeVarnaIndex, 0, insertion))
        val current = substituted.terms.single { it.id == id }
        return substituted.replaceTerm(id, current.copy(orthographicSigns = signs))
    }

    /** Moves an exact prefix across an adjacent term boundary without deleting
     * either term. This is resegmentation; the caller records the sound change.
     */
    fun transferFollowingPrefix(leftId: String, rightId: String, count: Int, sutra: String): DerivationState {
        val index = terms.indexOfFirst { it.id == leftId }
        require(index >= 0 && index < terms.lastIndex && terms[index + 1].id == rightId)
        val left = terms[index]
        val right = terms[index + 1]
        require(listOf(left, right).all {
            it.itProcessingPhase == ItProcessingPhase.PROCESSED &&
                it.itDesignations.isEmpty() && it.deferredItDesignations.isEmpty()
        }) { "$sutra requires complete it-processing before boundary transfer." }
        val leftTokens = left.phonologicalText.effectiveVarnas
        val rightTokens = right.phonologicalText.effectiveVarnas
        require(count in 1..rightTokens.size)
        val rightSigns = right.sourceAndCurrentSigns()
        val leftSigns = (left.sourceAndCurrentSigns() +
            rightSigns.filter { it.afterVarnaCount <= count }.map {
                it.copy(afterVarnaCount = leftTokens.size + it.afterVarnaCount)
            })
        val remainingSigns = rightSigns.filter { it.afterVarnaCount > count }.map {
            it.copy(afterVarnaCount = it.afterVarnaCount - count)
        }
        return replaceTerm(leftId, left.copy(
            surface = SanskritText(leftTokens + rightTokens.take(count)).renderWithOrthographicSigns(leftSigns),
            orthographicSigns = leftSigns,
            completedPadaOrigins = if (left.completedPadaOrigins.isEmpty() && right.completedPadaOrigins.isEmpty()) emptyList()
                else left.varnas.indices.map(left::padaOriginsAt) + (0 until count).map(right::padaOriginsAt),
            grammaticalAccents = left.grammaticalAccents + right.grammaticalAccents.filter { it.varnaIndex < count }
                .map { it.copy(varnaIndex = it.varnaIndex + left.varnas.size) },
            rutvaOccurrences = left.rutvaOccurrences + right.rutvaOccurrences.filter { it.varnaIndex < count }
                .map { it.copy(varnaIndex = it.varnaIndex + left.varnas.size) },
        )).replaceTerm(rightId, right.copy(
            surface = SanskritText(rightTokens.drop(count)).renderWithOrthographicSigns(remainingSigns),
            orthographicSigns = remainingSigns,
            completedPadaOrigins = right.completedPadaOrigins.drop(count),
            grammaticalAccents = right.grammaticalAccents.filter { it.varnaIndex >= count }.map { it.copy(varnaIndex = it.varnaIndex - count) },
            rutvaOccurrences = right.rutvaOccurrences.filter { it.varnaIndex >= count }
                .map { it.copy(varnaIndex = it.varnaIndex - count) },
        ))
    }

    /** Compose a processed preceding augment into its target, retaining target identity.
     * The caller must record the exact phonological coalescence separately.
     */
    fun concatenatePrecedingAugment(targetId: String, augmentId: String, sutra: String): DerivationState {
        val index = terms.indexOfFirst { it.id == targetId }
        require(index > 0 && terms[index - 1].id == augmentId) {
            "$sutra requires an ordered adjacent augment and target."
        }
        val target = terms[index]
        val augment = terms[index - 1]
        require(augment.kind == TermKind.AGAMA && augment.augmentTargetId == targetId &&
            !augment.mergeIntoAugmentTarget && "1.1.46" in augment.establishedBySutras) {
            "$sutra requires a designated beginning augment of $targetId."
        }
        require(augment.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            augment.itDesignations.isEmpty() && augment.deferredItDesignations.isEmpty()) {
            "$sutra requires the augment's exact it-processing to be complete."
        }
        // The empty operand is the identity: do not re-render or deduplicate
        // the already-transformed target when no sound or sign remains to add.
        val composed = if (augment.varnas.isEmpty() && augment.orthographicSigns.isEmpty() &&
            augment.phonologicalText.sourceOrthographicSigns.isEmpty()) target
            else target.insertDesignatedTerm(augment, 0)
        return replaceTerm(targetId, composed).removeTerm(augmentId, sutra)
    }

    /** Coalesce a placed a/ā augment with its target's initial vowel. The target
     * survives and the complete original augment remains in the drop ledger. */
    fun coalescePrecedingAugmentVowel(targetId: String, augmentId: String,
        replacement: List<Varna>, sutra: String): DerivationState {
        val augment = terms.single { it.id == augmentId }
        val target = terms.single { it.id == targetId }
        require(augment.varnas.singleOrNull() in setOf(dev.panini.shiksha.Svara.A, dev.panini.shiksha.Svara.AA) &&
            replacement.isNotEmpty() && target.varnas.firstOrNull() is dev.panini.shiksha.Svara)
        val changed = if (target.varnas.take(1) == replacement) this
            else replaceTermVarna(targetId, 0, replacement, sutra)
        val deleted = changed.deleteTermVarnas(augmentId, 0, 1, sutra)
        val current = deleted.terms.single { it.id == targetId }
        val sourceSigns = augment.sourceAndCurrentSigns()
        val augmentSigns = sourceSigns.filterNot { it.sign == OrthographicSign.CHANDRABINDU }
            .map { it.copy(afterVarnaCount = if (it.afterVarnaCount == 0) 0 else replacement.size) }
        val signs = current.orthographicSigns + augmentSigns
        val tracked = target.completedPadaOrigins.isNotEmpty() || augment.completedPadaOrigins.isNotEmpty()
        val origins = if (!tracked) emptyList() else current.varnas.indices.map {
            current.padaOriginsAt(it) + if (it < replacement.size) augment.padaOriginsAt(0) else emptySet()
        }
        val rendered = current.phonologicalText.renderWithOrthographicSigns(signs)
        require(rendered.toVarnas() == current.varnas) { "$sutra must preserve the graded target's exact phonology." }
        val prepared = deleted.replaceTerm(targetId, current.copy(surface = rendered,
            orthographicSigns = signs, completedPadaOrigins = origins,
            grammaticalAccents = current.grammaticalAccents + augment.grammaticalAccents.filter { it.varnaIndex == 0 }
                .map { it.copy(varnaIndex = replacement.indexOfFirst { sound -> sound is dev.panini.shiksha.Svara }) }))
            .replaceTerm(augmentId, deleted.terms.single { it.id == augmentId }.copy(surface = "", orthographicSigns = emptyList()))
        val composed = prepared.concatenatePrecedingAugment(targetId, augmentId, sutra)
        return composed.copy(droppedTerms = composed.droppedTerms.map {
            if (it.id != augmentId) it else it.copy(originalSurfaceBeforeDrop = augment.surface,
                originalCompletedPadaOriginsBeforeDrop = augment.completedPadaOrigins, orthographicSigns = sourceSigns,
                originalRutvaOccurrencesBeforeDrop = augment.rutvaOccurrences,
                originalGrammaticalAccentsBeforeDrop = augment.grammaticalAccents)
        })
    }

    /** Concatenates an already transformed stem and its following processed term.
     * This is composition, not another substitution: the caller records its exact mutation.
     * Token annotations and signs are retained, and the consumed affix stays in the lifecycle ledger.
     */
    fun concatenateFollowingTerm(
        survivorId: String, consumedId: String, sutra: String,
        transferDeferredDesignations: Boolean = false,
    ): DerivationState {
        val index = terms.indexOfFirst { it.id == survivorId }
        require(index >= 0 && index < terms.lastIndex && terms[index + 1].id == consumedId) {
            "$sutra requires an ordered adjacent pair $survivorId and $consumedId."
        }
        val survivor = terms[index]
        val consumed = terms[index + 1]
        require(consumed.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            consumed.itDesignations.isEmpty() &&
            (consumed.deferredItDesignations.isEmpty() || transferDeferredDesignations)) {
            "$sutra cannot compose an affix before its exact it-processing is complete."
        }
        val composed = survivor.insertDesignatedTerm(consumed, survivor.varnas.size).copy(
            itProcessingPhase = if (transferDeferredDesignations && consumed.deferredItDesignations.isNotEmpty())
                ItProcessingPhase.DESIGNATED else survivor.itProcessingPhase,
            itUpadeshaVarnaIndices = if (transferDeferredDesignations && consumed.deferredItDesignations.isNotEmpty())
                emptySet() else survivor.itUpadeshaVarnaIndices,
            sourceSuffixUpadeshas = survivor.sourceSuffixUpadeshas + if (consumed.kind == TermKind.PRATYAYA)
                consumed.sourceSuffixUpadeshas + consumed.upadesha else emptySet(),
        )
        // A sup/tiṅ boundary belongs to the completed combination. Consuming
        // the suffix must not erase its already established pada designation.
        val completedPada = consumed.kind == TermKind.PRATYAYA &&
            samjnas.any { it.targetId == consumedId && it.samjna == Samjna.PADA }
        val removed = replaceTerm(survivorId, composed).removeTerm(consumedId, sutra).let {
            if (completedPada) it.withSamjnas(setOf(SamjnaAssignment(survivorId, Samjna.PADA))) else it
        }
        val suffixVowels = consumed.varnas.count { it is dev.panini.shiksha.Svara }
        return if (consumed.kind != TermKind.PRATYAYA || suffixVowels == 0) removed else removed.copy(
            droppedTerms = removed.droppedTerms.map { term ->
                if (term.id == consumedId) term.copy(mergedIntoTermId = survivorId,
                    mergedAffixVowelFromEnd = suffixVowels - 1) else term
            },
        )
    }

    /** Composes after the following term's initial vowel has coalesced with the
     * survivor. The original term supplies the consumed surface and vowel locus.
     */
    fun concatenateAfterInitialVowelCoalescence(
        survivorId: String, originalFollowingTerm: DerivationTerm, sutra: String,
        transferDeferredDesignations: Boolean = false,
        coalescedLeftVarnaIndices: IntRange? = null,
    ): DerivationState {
        val current = terms.single { it.id == originalFollowingTerm.id }
        require(originalFollowingTerm.varnas.firstOrNull() is dev.panini.shiksha.Svara &&
            current.varnas == originalFollowingTerm.varnas.drop(1) &&
            current.kind == originalFollowingTerm.kind && current.upadesha == originalFollowingTerm.upadesha) {
            "$sutra requires the exact following term after initial-vowel coalescence."
        }
        val left = terms.single { it.id == survivorId }
        val coalesced = coalescedLeftVarnaIndices ?: (left.varnas.lastIndex..left.varnas.lastIndex)
        require(coalesced.all { it in left.varnas.indices })
        val tracked = left.completedPadaOrigins.isNotEmpty() || originalFollowingTerm.completedPadaOrigins.isNotEmpty()
        val enrichedLeft = if (!tracked) left else left.copy(completedPadaOrigins = left.varnas.indices.map {
            left.padaOriginsAt(it) + if (it in coalesced) originalFollowingTerm.padaOriginsAt(0) else emptySet()
        })
        val sharedVowel = coalesced.firstOrNull { enrichedLeft.varnas[it] is dev.panini.shiksha.Svara }
        val accentEnriched = enrichedLeft.copy(grammaticalAccents = enrichedLeft.grammaticalAccents +
            originalFollowingTerm.grammaticalAccents.filter { it.varnaIndex == 0 }.map {
                it.copy(varnaIndex = requireNotNull(sharedVowel) { "$sutra must identify the shared accent vowel" })
            })
        val composed = replaceTerm(survivorId, accentEnriched)
            .concatenateFollowingTerm(survivorId, current.id, sutra, transferDeferredDesignations)
        val vowels = originalFollowingTerm.varnas.count { it is dev.panini.shiksha.Svara }
        return composed.copy(droppedTerms = composed.droppedTerms.map {
            if (it.id != current.id) it else it.copy(
                originalSurfaceBeforeDrop = originalFollowingTerm.surface,
                originalCompletedPadaOriginsBeforeDrop = originalFollowingTerm.completedPadaOrigins,
                originalRutvaOccurrencesBeforeDrop = originalFollowingTerm.rutvaOccurrences,
                originalGrammaticalAccentsBeforeDrop = originalFollowingTerm.grammaticalAccents,
                mergedIntoTermId = if (current.kind == TermKind.PRATYAYA) survivorId else it.mergedIntoTermId,
                mergedAffixVowelFromEnd = if (current.kind == TermKind.PRATYAYA) vowels - 1 else it.mergedAffixVowelFromEnd,
            )
        })
    }

    /** Final-varṇa substitution whose replacement incorporates the following affix.
     * Unlike concatenation, the following affix contributes no additional sounds.
     * Keep its complete original form in the drop ledger and link its vowel locus.
     */
    fun substituteFinalVarnaAndConsumeFollowingTerm(
        survivorId: String, consumedId: String, replacement: List<Varna>, sutra: String,
        incorporatedAffixVowelIndex: Int?,
        annotationDonor: VarnaToken? = null,
        consumedSignProjection: Map<OrthographicSignPlacement, OrthographicSignPlacement?> = emptyMap(),
    ): DerivationState {
        require(incorporatedAffixVowelIndex == null ||
            replacement.getOrNull(incorporatedAffixVowelIndex) is dev.panini.shiksha.Svara) {
            "$sutra must explicitly identify the replacement vowel incorporating the affix."
        }
        val index = terms.indexOfFirst { it.id == survivorId }
        require(index >= 0 && terms.getOrNull(index + 1)?.id == consumedId) {
            "$sutra requires an ordered adjacent pair $survivorId and $consumedId."
        }
        val survivor = terms[index]
        val consumed = terms[index + 1]
        require(consumed.kind == TermKind.PRATYAYA) { "$sutra requires a following affix." }
        val consumedSigns = consumed.sourceAndCurrentSigns()
        require(consumedSignProjection.keys == consumedSigns.toSet()) {
            "$sutra must explicitly project or consume each written sign of $consumedId."
        }
        val projectedSigns = consumedSigns.mapNotNull { consumedSignProjection[it] }
        require(projectedSigns.all { it.afterVarnaCount in 0..replacement.size }) {
            "$sutra sign projection must use replacement-relative Varna boundaries."
        }
        // The whole affix is replaced, not concatenated. removeTerm explicitly
        // consumes pending/deferred designations and retains their it-status
        // provenance under this sūtra, including pre-lopa sup substitutions.
        val transformed = replaceTermVarna(survivorId, survivor.varnas.lastIndex, replacement, sutra,
            annotationDonor = annotationDonor)
        val current = transformed.terms.single { it.id == survivorId }
        val signs = (current.orthographicSigns + projectedSigns.map {
            it.copy(afterVarnaCount = it.afterVarnaCount + survivor.varnas.lastIndex)
        })
        val rendered = current.phonologicalText.renderWithOrthographicSigns(signs)
        require(rendered.toVarnas() == current.varnas) { "$sutra written-sign projection must not change phonology." }
        val removed = transformed.replaceTerm(survivorId, current.copy(
            surface = rendered, orthographicSigns = signs,
            sourceSuffixUpadeshas = current.sourceSuffixUpadeshas + consumed.sourceSuffixUpadeshas + consumed.upadesha,
        )).removeTerm(consumedId, sutra)
        if (incorporatedAffixVowelIndex == null || consumed.varnas.none { it is dev.panini.shiksha.Svara }) return removed
        val vowelsAfterLocus = replacement.drop(incorporatedAffixVowelIndex + 1).count { it is dev.panini.shiksha.Svara }
        return removed.copy(droppedTerms = removed.droppedTerms.map {
            if (it.id == consumedId) it.copy(mergedIntoTermId = survivorId,
                mergedAffixVowelFromEnd = vowelsAfterLocus) else it
        })
    }

    /** Merges two adjacent terms while preserving the survivor and lifecycle-dropping the consumed term. */
    fun mergeTermsByVarnaSubstitution(
        survivorId: String,
        consumedId: String,
        surface: String,
        source: Char,
        replacement: String,
        sutra: String,
    ): DerivationState {
        require(survivorId != consumedId) { "$sutra cannot merge a term into itself." }
        val survivorIndex = terms.indexOfFirst { it.id == survivorId }
        val consumedIndex = terms.indexOfFirst { it.id == consumedId }
        require(survivorIndex >= 0 && consumedIndex >= 0) {
            "$sutra requires both $survivorId and $consumedId for a term merger."
        }
        require(kotlin.math.abs(survivorIndex - consumedIndex) == 1) {
            "$sutra can merge only adjacent terms: $survivorId and $consumedId."
        }
        val survivor = terms[survivorIndex]
        val consumed = terms[consumedIndex]
        require(consumed.completedPadaOrigins.isEmpty()) {
            "$sutra must use exact composition to retain the consumed completed pada's origins."
        }
        val consumedAffixVowelIndex = if (consumed.kind == TermKind.PRATYAYA &&
            DevanagariVowelLoci.positions(consumed.surface).isNotEmpty()
        ) DevanagariVowelLoci.positions(combinedSurface(terms.take(consumedIndex))).size else null
        val substituted = if (surface == survivor.surface) {
            // The visible result can already equal the survivor (for example,
            // अ + अ after inherent-vowel serialization); consuming the adjacent
            // term is still a real two-term substitution.
            addSubstitution(VarnaSubstitution(survivorId, source, replacement, sutra))
        } else {
            substituteTermSurface(survivorId, surface, source, replacement, sutra)
        }
        val withAffixProvenance = if (consumed.kind == TermKind.PRATYAYA) {
            val currentSurvivor = substituted.terms.single { it.id == survivorId }
            substituted.replaceTerm(survivorId, currentSurvivor.copy(
                sourceSuffixUpadeshas = currentSurvivor.sourceSuffixUpadeshas +
                    consumed.sourceSuffixUpadeshas + consumed.upadesha,
            ))
        } else substituted
        val removed = withAffixProvenance.removeTerm(consumedId, sutra)
        val survivingLocus = consumedAffixVowelIndex?.let { oldIndex ->
            val wordIndex = DevanagariVowelLoci.positions(removed.surface).indices.lastOrNull()
                ?.let(oldIndex::coerceAtMost) ?: return@let null
            val currentSurvivor = removed.terms.firstOrNull { it.id == survivorId } ?: return@let null
            val prefixCount = DevanagariVowelLoci.positions(removed.surfaceBeforeTerm(survivorId)).size
            val survivorVowelCount = DevanagariVowelLoci.positions(currentSurvivor.surface).size
            val localIndex = wordIndex - prefixCount
            if (localIndex !in 0 until survivorVowelCount) null
            else survivorId to (survivorVowelCount - 1 - localIndex)
        }
        return if (survivingLocus == null) removed else removed.copy(
            droppedTerms = removed.droppedTerms.map { dropped ->
                if (dropped.id == consumedId) dropped.copy(
                    mergedIntoTermId = survivingLocus.first,
                    mergedAffixVowelFromEnd = survivingLocus.second,
                ) else dropped
            },
        )
    }

    /** Transitional varṇa-native entry point while substitution traces still serialize text. */
    fun mergeTermsByVarnaSubstitution(
        survivorId: String,
        consumedId: String,
        surface: String,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
    ): DerivationState = mergeTermsByVarnaSubstitution(
        survivorId = survivorId,
        consumedId = consumedId,
        surface = surface,
        source = source.devanagari.single(),
        replacement = replacement.toDevanagari(),
        sutra = sutra,
    )

    /** Redistributes material across two adjacent surviving terms as one phonological operation. */
    fun redistributeAdjacentTermsByVarnaSubstitution(
        leftId: String,
        rightId: String,
        leftSurface: String,
        rightSurface: String,
        source: Char,
        replacement: String,
        sutra: String,
    ): DerivationState {
        val leftIndex = terms.indexOfFirst { it.id == leftId }
        val rightIndex = terms.indexOfFirst { it.id == rightId }
        require(leftIndex >= 0 && rightIndex == leftIndex + 1) {
            "$sutra requires adjacent ordered terms $leftId and $rightId."
        }
        val left = terms[leftIndex]
        val right = terms[rightIndex]
        require(left.surface != leftSurface || right.surface != rightSurface) {
            "$sutra must change at least one surface across $leftId and $rightId."
        }

        fun requireStableDesignations(term: DerivationTerm, newSurface: String) {
            require((term.itDesignations + term.deferredItDesignations).all { designation ->
                designation.endExclusive <= newSurface.length &&
                    newSurface.substring(designation.start, designation.endExclusive) == designation.designatedText
            }) {
                "$sutra would invalidate an exact it-designation on ${term.id}; " +
                    "use replaceWholeAffix with an explicit policy."
            }
        }
        requireStableDesignations(left, leftSurface)
        requireStableDesignations(right, rightSurface)

        return copy(
            terms = terms.map { term ->
                when (term.id) {
                    leftId -> term.copy(surface = leftSurface)
                    rightId -> term.copy(surface = rightSurface)
                    else -> term
                }
            },
        ).addSubstitution(VarnaSubstitution(leftId, source, replacement, sutra))
    }

    /** Transitional varṇa-native entry point while substitution traces still serialize text. */
    fun redistributeAdjacentTermsByVarnaSubstitution(
        leftId: String,
        rightId: String,
        leftSurface: String,
        rightSurface: String,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
    ): DerivationState = redistributeAdjacentTermsByVarnaSubstitution(
        leftId = leftId,
        rightId = rightId,
        leftSurface = leftSurface,
        rightSurface = rightSurface,
        source = source.devanagari.single(),
        replacement = replacement.toDevanagari(),
        sutra = sutra,
    )

    /** Replaces an entire affix while making the fate of every exact it-designation explicit. */
    fun replaceWholeAffix(
        id: String,
        surface: String,
        sutra: String,
        policy: WholeAffixDesignationPolicy,
        upadesha: String? = null,
        replacementId: String = id,
    ): DerivationState {
        val term = terms.singleOrNull { it.id == id }
            ?: error("Whole-affix substitution $sutra requires exactly one term named $id.")
        require(term.kind == TermKind.PRATYAYA || term.kind == TermKind.AGAMA || term.kind == TermKind.AUGMENT || term.kind == TermKind.ADESHA) {
            "Whole-affix substitution $sutra cannot target non-affix term $id."
        }
        val replacementUpadesha = upadesha ?: when (policy) {
            WholeAffixDesignationPolicy.FreshUpadesha -> surface
            else -> term.upadesha
        }
        val replaced = replaceTerm(
            id,
            term.replaceWholeAffix(surface, replacementUpadesha, sutra, policy).copy(id = replacementId),
        )
        if (replacementId == id) return replaced
        return replaced.copy(
            samjnas = replaced.samjnas.mapTo(mutableSetOf()) { assignment ->
                if (assignment.targetId == id) assignment.copy(targetId = replacementId) else assignment
            },
            halantyamExemptTermIds = replaced.halantyamExemptTermIds
                .let { ids -> if (id in ids) ids - id + replacementId else ids },
        )
    }

    /** Varṇa-native whole-affix substitution; rendering occurs only at the term boundary. */
    fun replaceWholeAffix(
        id: String,
        varnas: List<Varna>,
        sutra: String,
        policy: WholeAffixDesignationPolicy,
        upadesha: String? = null,
        replacementId: String = id,
    ): DerivationState = replaceWholeAffix(
        id = id,
        surface = varnas.toDevanagari(),
        sutra = sutra,
        policy = policy,
        upadesha = upadesha,
        replacementId = replacementId,
    )

    fun removeTerm(id: String, sutra: String? = null): DerivationState {
        val term = terms.find { it.id == id } ?: return this
        require(sutra != null || term.kind !in itBearingCarrierKinds) {
            "Removing affix $id requires a sūtra so its designations can be consumed explicitly."
        }
        return copy(
            terms = terms.filter { it.id != id },
            droppedTerms = droppedTerms + if (sutra == null) {
                term.copy(surface = "", originalSurfaceBeforeDrop = term.surface,
                    rutvaOccurrences = emptyList(), originalRutvaOccurrencesBeforeDrop = term.rutvaOccurrences,
                    completedPadaOrigins = emptyList(), originalCompletedPadaOriginsBeforeDrop = term.completedPadaOrigins,
                    grammaticalAccents = emptyList(), originalGrammaticalAccentsBeforeDrop = term.grammaticalAccents)
            } else {
                dropTermWithLifecycle(term, sutra)
            },
        )
    }

    fun addTerm(term: DerivationTerm): DerivationState {
        require(terms.none { it.id == term.id }) { "A derivation term id must be unique: ${term.id}" }
        return copy(terms = terms + term)
    }

    /** Inserts a stem-forming affix before a liṅ augment, or directly before tiṅ. */
    fun insertBeforeTingOrLingAugment(term: DerivationTerm): DerivationState {
        require(terms.none { it.id == term.id }) { "A derivation term id must be unique: ${term.id}" }
        val tingId = terms.last().id
        val insertionIndex = terms.indexOfFirst {
            it.id == "yasut" || it.id == "siyut" ||
                (it.kind == TermKind.AGAMA &&
                    !it.mergeIntoAugmentTarget &&
                    it.augmentTargetId == tingId &&
                    "1.1.46" in it.establishedBySutras)
        }
            .takeIf { it >= 0 }
            ?: terms.lastIndex
        return copy(terms = terms.take(insertionIndex) + term + terms.drop(insertionIndex))
    }

    fun activateAdhikara(sutraNumber: String): DerivationState =
        copy(activeAdhikaras = activeAdhikaras + sutraNumber)

    fun carryAnuvrtti(item: String): DerivationState =
        copy(inheritedAnuvrtti = inheritedAnuvrtti + item)

    fun blockSutra(sutraNumber: String, blocker: String): DerivationState =
        copy(blockedSutras = blockedSutras + (sutraNumber to blocker))

    fun blockOperation(operation: BlockedOperationDomain, blocker: String): DerivationState =
        copy(blockedOperations = blockedOperations + (operation to blocker))

    fun addSubstitution(substitution: VarnaSubstitution): DerivationState =
        copy(substitutions = substitutions + substitution)

    /** Records a phonological substitution without exposing Unicode serialization to a sūtra. */
    fun addVarnaSubstitution(
        targetId: String,
        source: Varna,
        replacement: List<Varna>,
        sutra: String,
        orthographicSigns: List<OrthographicSignPlacement> = emptyList(),
    ): DerivationState = addSubstitution(
        VarnaSubstitution(targetId, source.devanagari.single(), replacement.toDevanagari(orthographicSigns), sutra),
    )

    fun recordAppliedSutra(sutraNumber: String, advancesTripadiFrontier: Boolean = true): DerivationState =
        copy(appliedSutras = appliedSutras + sutraNumber,
            nonAdvancingTripadiApplications = if (advancesTripadiFrontier) nonAdvancingTripadiApplications
                else nonAdvancingTripadiApplications + appliedSutras.size)

    fun assignSvara(vowelIndex: Int, accent: AccentType, sutra: String): DerivationState =
        copy(svaraAssignments = svaraAssignments + SvaraAssignment(vowelIndex, accent, SvaraAssignmentSource.Sutra(sutra)))

    fun copy(
        terms: List<DerivationTerm> = this.terms,
        droppedTerms: List<DerivationTerm> = this.droppedTerms,
        samjnas: Set<SamjnaAssignment> = this.samjnas,
        stage: DerivationStage = this.stage,
        context: DerivationalContext = this.context,
        activeAdhikaras: Set<String> = this.activeAdhikaras,
        inheritedAnuvrtti: Set<String> = this.inheritedAnuvrtti,
        blockedSutras: Map<String, String> = this.blockedSutras,
        blockedOperations: Map<BlockedOperationDomain, String> = this.blockedOperations,
        halantyamExemptTermIds: Set<String> = this.halantyamExemptTermIds,
        varnaComparisons: Set<VarnaComparison> = this.varnaComparisons,
        substitutions: List<VarnaSubstitution> = this.substitutions,
        appliedSutras: List<String> = this.appliedSutras,
        svaraNimittas: List<SvaraNimitta> = this.svaraNimittas,
        svaraAssignments: List<SvaraAssignment> = this.svaraAssignments,
        boundaryRuleBlocks: Map<BoundaryRuleKey, String> = this.boundaryRuleBlocks,
        nonAdvancingTripadiApplications: Set<Int> = this.nonAdvancingTripadiApplications,
    ): DerivationState {
        return DerivationState(
            terms = terms,
            droppedTerms = droppedTerms,
            samjnas = samjnas,
            stage = stage,
            context = context,
            activeAdhikaras = activeAdhikaras,
            inheritedAnuvrtti = inheritedAnuvrtti,
            blockedSutras = blockedSutras,
            blockedOperations = blockedOperations,
            halantyamExemptTermIds = halantyamExemptTermIds,
            varnaComparisons = varnaComparisons,
            substitutions = substitutions,
            appliedSutras = appliedSutras,
            nonAdvancingTripadiApplications = nonAdvancingTripadiApplications,
            svaraNimittas = svaraNimittas,
            svaraAssignments = svaraAssignments,
            boundaryRuleBlocks = boundaryRuleBlocks,
        )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is DerivationState) return false
        return terms == other.terms &&
            droppedTerms == other.droppedTerms &&
            samjnas == other.samjnas &&
            stage == other.stage &&
            context == other.context &&
            activeAdhikaras == other.activeAdhikaras &&
            inheritedAnuvrtti == other.inheritedAnuvrtti &&
            blockedSutras == other.blockedSutras &&
            blockedOperations == other.blockedOperations &&
            halantyamExemptTermIds == other.halantyamExemptTermIds &&
            varnaComparisons == other.varnaComparisons &&
            substitutions == other.substitutions
            && appliedSutras == other.appliedSutras &&
            nonAdvancingTripadiApplications == other.nonAdvancingTripadiApplications &&
            svaraNimittas == other.svaraNimittas &&
            svaraAssignments == other.svaraAssignments && boundaryRuleBlocks == other.boundaryRuleBlocks
    }

    override fun hashCode(): Int {
        var result = terms.hashCode()
        result = 31 * result + droppedTerms.hashCode()
        result = 31 * result + samjnas.hashCode()
        result = 31 * result + stage.hashCode()
        result = 31 * result + context.hashCode()
        result = 31 * result + activeAdhikaras.hashCode()
        result = 31 * result + inheritedAnuvrtti.hashCode()
        result = 31 * result + blockedSutras.hashCode()
        result = 31 * result + blockedOperations.hashCode()
        result = 31 * result + halantyamExemptTermIds.hashCode()
        result = 31 * result + varnaComparisons.hashCode()
        result = 31 * result + substitutions.hashCode()
        result = 31 * result + appliedSutras.hashCode()
        result = 31 * result + nonAdvancingTripadiApplications.hashCode()
        result = 31 * result + svaraNimittas.hashCode()
        result = 31 * result + svaraAssignments.hashCode()
        result = 31 * result + boundaryRuleBlocks.hashCode()
        return result
    }

    override fun toString(): String {
        return "DerivationState(terms=$terms, droppedTerms=$droppedTerms, samjnas=$samjnas, stage=$stage, context=$context, activeAdhikaras=$activeAdhikaras, inheritedAnuvrtti=$inheritedAnuvrtti, blockedSutras=$blockedSutras, blockedOperations=$blockedOperations, halantyamExemptTermIds=$halantyamExemptTermIds, varnaComparisons=$varnaComparisons, substitutions=$substitutions, appliedSutras=$appliedSutras, svaraNimittas=$svaraNimittas, svaraAssignments=$svaraAssignments)"
    }
}

enum class BlockedOperationDomain { STRI_PRATYAYA_SELECTION }

data class BoundaryRuleKey(val sutra: String, val leftId: String, val rightId: String)

enum class AccentType { UDATTA, ANUDATTA, SVARITA }
enum class SvaraNimittaKind { PRATYAYA, NYIT_OR_NIT, PIT_OR_SUP, EXPLICIT_UDATTA }
data class SvaraNimitta(val kind: SvaraNimittaKind, val termId: String, val vowelIndex: Int? = null)
sealed interface SvaraAssignmentSource {
    data class Sutra(val number: String) : SvaraAssignmentSource
    data class Lexical(val source: String) : SvaraAssignmentSource
}
data class SvaraAssignment(val vowelIndex: Int, val accent: AccentType, val source: SvaraAssignmentSource)

private val itBearingCarrierKinds = setOf(TermKind.PRATYAYA, TermKind.AGAMA, TermKind.AUGMENT, TermKind.ADESHA)

data class VarnaComparison(
    val leftTermId: String, val rightTermId: String,
    val left: Char, val right: Char,
    val samePlaceAndEffort: Boolean,
    val leftIsVowel: Boolean, val rightIsVowel: Boolean,
    val forbidden: Boolean = false,
)

data class VarnaSubstitution(
    val targetId: String, val source: Char,
    val replacement: String, val sutra: String,
    /** Exact occurrence for positional operations; null for legacy summary-only traces. */
    val sourceVarnaIndex: Int? = null,
    /** Exact pre-operation occurrence ledger paired with originalSurface; null for legacy summaries. */
    val originalRutvaOccurrences: List<RutvaOccurrence>? = null,
) {
    /** Cached phonological payload at the trace boundary; rules never inspect
     * rendered replacement characters to determine grammatical sounds. */
    val replacementVarnas: List<Varna> by lazy { replacement.toVarnas() }
    val originalVarnas: List<Varna>? by lazy { originalSurface?.toVarnas() }
    /** Exact pre-operation term boundary used by asiddhavat visibility rollback. */
    var originalSurface: String? = null
        private set
    var originalOrthographicSigns: List<OrthographicSignPlacement>? = null
        private set

    constructor(
        targetId: String,
        source: Char,
        replacement: String,
        sutra: String,
        originalSurface: String?,
        originalOrthographicSigns: List<OrthographicSignPlacement>?,
        sourceVarnaIndex: Int? = null,
        originalRutvaOccurrences: List<RutvaOccurrence>? = null,
    ) : this(targetId, source, replacement, sutra, sourceVarnaIndex, originalRutvaOccurrences?.toList()) {
        this.originalSurface = originalSurface
        this.originalOrthographicSigns = originalOrthographicSigns
    }
}

/** Explicit construction domain; never inferred from a term identifier. */
enum class TermCompositionDomain { SANKHYA }

data class DerivationTerm(
    val id: String,
    val surface: String,
    val kind: TermKind,
    val itMarkers: Set<ItMarker> = emptySet(),
    val upadesha: String = surface,
    val deletionType: LopaType? = null,
    val sthaniProps: SthaniProperties? = null,
    val lexicalUses: Set<LexicalUse> = emptySet(),
    val itStatus: ItStatus? = null,
    val gana: DhatuGana? = null,
    val blocksNicGuna: Boolean = false,
    val droppedBySutra: String? = null,
    val originalSurfaceBeforeDrop: String? = null,
    val createdBySutra: String? = null,
    val establishedBySutras: Set<String> = emptySet(),
    /** Written upadeśa material retained for provenance but excluded from the operative surface. */
    val nonOperativeUpadeshaSegments: List<NonOperativeUpadeshaSegment> = emptyList(),
    /** Explicit lifecycle of an upadeśa as it moves through 1.3.2–1.3.9. */
    val itProcessingPhase: ItProcessingPhase = dev.panini.derivation.ItProcessingPhase.PROCESSED,
    /** Exact र् position of a newly introduced रुँ segment. Only its following
     * nasalized उ is new upadeśa; earlier nasalized vowels remain pronounced. */
    val pendingRutvaUpadeshaIndex: Int? = null,
    /** Exact spans designated as इत् in the current upadeśa. */
    val itDesignations: List<ItDesignation> = emptyList(),
    /** Exact designations whose lopa waits for intervening substitution rules. */
    val deferredItDesignations: List<ItDesignation> = emptyList(),
    /** The term into which an āgama is placed by 1.1.46. */
    val augmentTargetId: String? = null,
    /** Whether 1.1.46 should fold this āgama into its target immediately. */
    val mergeIntoAugmentTarget: Boolean = true,
    /** Exact target occurrence for a vowel-dependent augment, not an inferred string offset. */
    val augmentTargetVarnaIndex: Int? = null,
    val augmentTargetVarna: Varna? = null,
    /** Underlying lexical head of a compound term, when rules target head identity after surface sandhi. */
    val compoundHeadUpadesha: String? = null,
    /** Persistent provenance for markers established by exact it-designations. */
    val itMarkerProvenance: Set<ItMarkerProvenance> = emptySet(),
    /** Accent stated by the lexical source, rather than assigned by an Aṣṭādhyāyī rule. */
    val lexicalAccent: Accent? = null,
    val lexicalAccentSource: String? = null,
    /** Zero-based vowel ordinal inside this term; null means the lexical source did not identify a usable locus. */
    val lexicalAccentVowelIndex: Int? = null,
    /** Surviving term that contains this consumed affix's vowel after a phonological merge. */
    val mergedIntoTermId: String? = null,
    /** Vowel ordinal counted from that surviving term's end, stable across changes before the locus. */
    val mergedAffixVowelFromEnd: Int? = null,
    /** Non-phonological written signs anchored to boundaries in [varnas]. */
    val orthographicSigns: List<OrthographicSignPlacement> = emptyList(),
    /** Affixes that produced an already-formed stem; never inferred from its spelling. */
    val sourceSuffixUpadeshas: Set<String> = emptySet(),
    /** Morphosyntax of a completed external pada, not the whole sandhi expression. */
    val formedPadaRupa: Rupa? = null,
    /** Original sup slot; survives ādeśa/lopa and is never inferred from a term ID or spelling. */
    val sourceSupAffix: dev.panini.core.SupAffix? = null,
    /** Original tiṅ slot, distinct from the current substitute's upadeśa. */
    val sourceTingAffix: dev.panini.core.TingAffix? = null,
    /** Original nominal derivational affix; spelling alone cannot distinguish kṛt homonyms. */
    val sourceTaddhitaAffix: dev.panini.core.TaddhitaAffix? = null,
    val compositionDomain: TermCompositionDomain? = null,
    /** Exact newly operative upadeśa occurrences after raw material is inserted
     * into a processed carrier. Null means the whole term is upadeśa. */
    val itUpadeshaVarnaIndices: Set<Int>? = null,
    /** One origin set per Varna after completed-pada handoff; empty before handoff. */
    val completedPadaOrigins: List<Set<String>> = emptyList(),
    /** Original occurrence ownership paired with originalSurfaceBeforeDrop. */
    val originalCompletedPadaOriginsBeforeDrop: List<Set<String>> = emptyList(),
    val grammaticalAccents: List<GrammaticalAccent> = emptyList(),
    val originalGrammaticalAccentsBeforeDrop: List<GrammaticalAccent> = emptyList(),
    val completedPadaVisargaInput: CompletedPadaVisargaInput? = null,
    /** Exact surviving ru occurrences; historical rule applications alone are insufficient. */
    val rutvaOccurrences: List<RutvaOccurrence> = emptyList(),
    /** Occurrences paired with originalSurfaceBeforeDrop, never operative on an empty archive. */
    val originalRutvaOccurrencesBeforeDrop: List<RutvaOccurrence> = emptyList(),
    val adeshaTarget: AdeshaTarget? = null,
    val adeshaOrigins: List<AdeshaOrigin> = emptyList(),
    /** Owner of an explicitly introduced feminine suffix awaiting stem composition. */
    val feminineTargetId: String? = null,
    val pendingBaseComposition: PendingBaseComposition? = null,
    val itMarkerEffects: Map<ItMarker, ItMarkerEffectDecision> = emptyMap(),
    /** Stable Dhātupāṭha identity retained after the root surface changes. */
    val sourceDhatuId: String? = null,
    /** Source sequence within its gaṇa; used only with [gana] to identify attested subgroups. */
    val sourceDhatuKrama: Int? = null,
    /** For a completed word given as a compound member: its stem (prātipadika with any नुम्) as it stands in the
     * word, before the sup ending. Lets 8.4.11–8.4.13 tell a stem-final, नुम् or ending न् from one inside the stem. */
    val completedStem: List<dev.panini.shiksha.Varna>? = null,
    /** First member of a supplied compound stem as uttered before sandhi (प्रति in प्रत्यच्); never guessed. */
    val purvapadaUpadesha: String? = null,
) {
    init {
        require(feminineTargetId == null || (kind == TermKind.PRATYAYA && feminineTargetId.isNotBlank() && feminineTargetId != id)) {
            "An owned feminine suffix requires a distinct nonblank stem target."
        }
        require((kind == TermKind.ADESHA) == (adeshaTarget != null)) {
            "An ādeśa carrier requires its own explicit target; noncarriers cannot carry a pending target."
        }
    }

    fun isItUpadeshaVarna(index: Int): Boolean = itUpadeshaVarnaIndices?.contains(index) ?: true
    /**
     * Cached phonological form of [surface]. During the transition [surface]
     * remains the constructor boundary, but sūtras must reason over this field.
     * A data-class copy that changes [surface] creates a new term and therefore
     * a new cache, so the two representations cannot become stale.
     */
    val phonologicalText by lazy(LazyThreadSafetyMode.PUBLICATION) { surface.toSanskritText("term:$id") }
    val varnas: List<Varna> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        phonologicalText.effectiveVarnas.map { it.varna }
    }
    val upadeshaPhonologicalText by lazy(LazyThreadSafetyMode.PUBLICATION) { upadesha.toSanskritText("upadesha:$id") }
    val upadeshaVarnas: List<Varna> by lazy(LazyThreadSafetyMode.PUBLICATION) { upadeshaPhonologicalText.effectiveVarnas.map { it.varna } }
    val yuvAffixConvention: dev.panini.core.YuvAffixConvention? by lazy(LazyThreadSafetyMode.PUBLICATION) {
        if (kind != TermKind.PRATYAYA) null
        else dev.panini.core.YuvAffixConvention.fromUpadesha(upadesha) ?: when {
            upadeshaPhonologicalText.effectiveVarnas.any { it.varna == dev.panini.shiksha.Vyanjana.YA && it.nasalized } ->
                dev.panini.core.YuvAffixConvention.YU
            upadeshaPhonologicalText.effectiveVarnas.any { it.varna == dev.panini.shiksha.Vyanjana.VA && it.nasalized } ->
                dev.panini.core.YuvAffixConvention.VU
            else -> null
        }
    }
    val compoundHeadVarnas: List<Varna>? by lazy(LazyThreadSafetyMode.PUBLICATION) {
        compoundHeadUpadesha?.toVarnas()
    }

    /** Exact written text for इत् provenance; this is orthographic bookkeeping, not phonological reasoning. */
    fun orthographicDesignationText(start: Int, endExclusive: Int): String =
        surface.substring(start, endExclusive)

    /** Projects an already-selected phonological occurrence into the legacy written इत् ledger.
     * Selection belongs to the rule; spelling repair and exact provenance belong to this boundary.
     */
    fun designateVarnaIt(index: Int, marker: ItMarker, sutra: String): ItDesignation {
        val token = phonologicalText.effectiveVarnas[index]
        val span = requireNotNull(token.sourceSpan) { "A parsed source span is required on $id." }
        return ItDesignation(
            start = span.start,
            endExclusive = span.endExclusive,
            marker = marker,
            sutra = sutra,
            designatedText = orthographicDesignationText(span.start, span.endExclusive),
            varnaIndices = setOf(index),
        )
    }

    /** Whole-affix substitution with an explicit map of surviving old occurrences to new positions.
     * Written spans are projected from the replacement parser, never shifted by character counts.
     */
    fun replaceWholeAffixWithVarnaMapping(
        replacementVarnas: List<Varna>,
        survivingPositions: Map<Int, Int>,
        consumedDesignations: Set<ItDesignation>,
        sutra: String,
    ): DerivationTerm {
        val originalTokens = phonologicalText.effectiveVarnas
        require(survivingPositions.keys.all { it in originalTokens.indices } &&
            survivingPositions.values.all { it in replacementVarnas.indices }) {
            "$sutra has an out-of-range surviving varṇa mapping on $id."
        }
        require(survivingPositions.values.distinct().size == survivingPositions.size) {
            "$sutra must map surviving varṇas to distinct replacement positions on $id."
        }
        val orderedPositions = survivingPositions.toSortedMap().values.toList()
        require(orderedPositions == orderedPositions.sorted()) {
            "$sutra must preserve the order of surviving varṇas on $id."
        }
        val sourceForTarget = survivingPositions.entries.associate { (source, target) -> target to source }
        val annotatedReplacement = replacementVarnas.mapIndexed { index, varna ->
            sourceForTarget[index]?.let { originalTokens[it].copy(varna = varna) }
                ?: dev.panini.shiksha.VarnaToken(dev.panini.shiksha.VarnaTokenId("replacement:$id:$sutra:$index"), varna)
        }
        val signs = sourceAndCurrentSigns().mapNotNull { placement ->
            val oldBoundary = placement.afterVarnaCount
            val boundary = when {
                placement.sign == OrthographicSign.CHANDRABINDU ->
                    survivingPositions[oldBoundary - 1]?.plus(1) ?: return@mapNotNull null
                oldBoundary == 0 -> 0
                oldBoundary == originalTokens.size -> replacementVarnas.size
                survivingPositions.containsKey(oldBoundary - 1) -> survivingPositions.getValue(oldBoundary - 1) + 1
                else -> survivingPositions.toSortedMap().entries.firstOrNull { it.key >= oldBoundary }?.value
                    ?: replacementVarnas.size
            }
            placement.copy(afterVarnaCount = boundary)
        }
        val replacementSurface = SanskritText(annotatedReplacement).renderWithOrthographicSigns(signs)
        val replacementTokens = replacementSurface.toSanskritText().effectiveVarnas
        val all = itDesignations + deferredItDesignations
        require(consumedDesignations.all { it in all }) { "$sutra cannot consume an unknown designation on $id." }
        val remaps = all.filterNot { it in consumedDesignations }.map { designation ->
            val indices = designation.varnaIndices.mapTo(mutableSetOf()) {
                requireNotNull(survivingPositions[it]) { "$sutra must remap or consume designated varṇa $it on $id." }
            }
            val spans = indices.map { requireNotNull(replacementTokens[it].sourceSpan) }
            ItDesignationRemap(designation.start, designation.endExclusive,
                spans.minOf { it.start }, spans.maxOf { it.endExclusive }, indices)
        }
        val projectedOrigins = if (completedPadaOrigins.isEmpty()) emptyList() else replacementVarnas.indices.map { target ->
            val sources = survivingPositions.filterValues { it == target }.keys
            if (sources.isNotEmpty()) sources.flatMap { padaOriginsAt(it) }.toSet()
            else requireNotNull(completedPadaOrigins.distinct().singleOrNull()) {
                "$sutra must explicitly project new occurrences across completed pada origins on $id"
            }
        }
        return replaceWholeAffix(replacementSurface, upadesha, sutra,
            WholeAffixDesignationPolicy.PreserveAndRemap(remaps,
                consumedDesignations.map { ItDesignationConsumption(it.start, it.endExclusive) })).copy(
                    orthographicSigns = signs, completedPadaOrigins = projectedOrigins,
                    grammaticalAccents = grammaticalAccents.mapNotNull { accent -> survivingPositions[accent.varnaIndex]
                        ?.let { accent.copy(varnaIndex = it) } },
                    rutvaOccurrences = rutvaOccurrences.mapNotNull { occurrence ->
                        survivingPositions[occurrence.varnaIndex]?.takeIf { replacementVarnas[it] in rutvaCarrierVarnas }
                            ?.let { occurrence.copy(varnaIndex = it) }
                    })
    }

    /** Inserts an annotated term at a phonological boundary and reprojects both इत् ledgers.
     * [preserveMemberBoundary] retains existing written member forms for an outer insertion;
     * it is a rendering choice, never an insertion-point calculation.
     */
    fun insertDesignatedTerm(
        insertion: DerivationTerm,
        beforeVarnaIndex: Int,
        preserveMemberBoundary: Boolean = false,
    ): DerivationTerm {
        val targetTokens = phonologicalText.effectiveVarnas
        val insertedTokens = insertion.phonologicalText.effectiveVarnas
        require(beforeVarnaIndex in 0..targetTokens.size)
        val combined = targetTokens.take(beforeVarnaIndex) + insertedTokens + targetTokens.drop(beforeVarnaIndex)
        val signs = (sourceAndCurrentSigns().map {
            it.copy(afterVarnaCount = if (it.afterVarnaCount > beforeVarnaIndex)
                it.afterVarnaCount + insertedTokens.size else it.afterVarnaCount)
        } + insertion.sourceAndCurrentSigns().map {
            it.copy(afterVarnaCount = it.afterVarnaCount + beforeVarnaIndex)
        })
        val rendered = if (preserveMemberBoundary) {
            require(beforeVarnaIndex == 0 || beforeVarnaIndex == targetTokens.size)
            if (beforeVarnaIndex == 0) insertion.surface + surface else surface + insertion.surface
        } else SanskritText(combined).renderWithOrthographicSigns(signs)
        val parsed = rendered.toSanskritText().effectiveVarnas
        require(parsed.map { it.varna } == combined.map { it.varna }) { "Insertion must preserve the exact varṇa sequence on $id." }
        fun project(designations: List<ItDesignation>, position: (Int) -> Int) = designations.map { designation ->
            val indices = designation.varnaIndices.mapTo(mutableSetOf(), position)
            val spans = indices.map { requireNotNull(parsed[it].sourceSpan) }
            val start = spans.minOf { it.start }
            val end = spans.maxOf { it.endExclusive }
            designation.copy(start = start, endExclusive = end,
                designatedText = rendered.substring(start, end), varnaIndices = indices)
        }
        fun targetPosition(index: Int) = if (index >= beforeVarnaIndex) index + insertedTokens.size else index
        fun insertedPosition(index: Int) = index + beforeVarnaIndex
        return copy(
            surface = rendered,
            orthographicSigns = signs,
            completedPadaOrigins = if (completedPadaOrigins.isEmpty() && insertion.completedPadaOrigins.isEmpty()) emptyList() else {
                val targetOrigins = varnas.indices.map(::padaOriginsAt)
                val inherited = targetOrigins.getOrNull(beforeVarnaIndex) ?: targetOrigins.lastOrNull().orEmpty()
                val insertedOrigins = if (insertion.completedPadaOrigins.isEmpty()) List(insertedTokens.size) { inherited }
                    else insertion.completedPadaOrigins
                targetOrigins.take(beforeVarnaIndex) + insertedOrigins + targetOrigins.drop(beforeVarnaIndex)
            },
            itDesignations = project(itDesignations, ::targetPosition) + project(insertion.itDesignations, ::insertedPosition),
            grammaticalAccents = grammaticalAccents.map { it.copy(varnaIndex = targetPosition(it.varnaIndex)) } +
                insertion.grammaticalAccents.map { it.copy(varnaIndex = insertedPosition(it.varnaIndex)) },
            rutvaOccurrences = rutvaOccurrences.map { it.copy(varnaIndex = targetPosition(it.varnaIndex)) } +
                insertion.rutvaOccurrences.map { it.copy(varnaIndex = insertedPosition(it.varnaIndex)) },
            deferredItDesignations = project(deferredItDesignations, ::targetPosition) + project(insertion.deferredItDesignations, ::insertedPosition),
        )
    }

    /** Deletes exactly the designated phonological occurrences, validating written provenance first. */
    fun lopaOfDesignatedVarnas(designations: List<ItDesignation>): DerivationTerm {
        designations.forEach { designation ->
            require(designation.start >= 0 && designation.endExclusive <= surface.length &&
                orthographicDesignationText(designation.start, designation.endExclusive) == designation.designatedText) {
                "1.3.9 cannot delete stale designation ${designation.start}..${designation.endExclusive} " +
                    "(${designation.designatedText}) on $id:$surface; the substituting rule must remap or consume it."
            }
        }
        val tokens = phonologicalText.effectiveVarnas
        val deleted = designations.flatMapTo(mutableSetOf()) { it.varnaIndices }
        require(deleted.all { it in tokens.indices }) { "1.3.9 has an out-of-range varṇa designation on $id." }
        val surviving = tokens.filterIndexed { index, _ -> index !in deleted }
        val signs = sourceAndCurrentSigns().mapNotNull { placement ->
            if (placement.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU &&
                placement.afterVarnaCount - 1 in deleted) null
            else placement.copy(afterVarnaCount = placement.afterVarnaCount - deleted.count { it < placement.afterVarnaCount })
        }
        // Nasalization is already carried by surviving vowel tokens, not emitted twice as a sign.
        val renderedSigns = signs.filterNot { it.sign == dev.panini.shiksha.OrthographicSign.CHANDRABINDU &&
            surviving.getOrNull(it.afterVarnaCount - 1)?.nasalized == true }
        val rendered = buildString {
            var start = 0
            renderedSigns.sortedBy { it.afterVarnaCount }.groupBy { it.afterVarnaCount }.forEach { (boundary, placements) ->
                append(SanskritText(surviving.subList(start, boundary)).render())
                placements.forEach { append(it.sign.devanagari) }
                start = boundary
            }
            append(SanskritText(surviving.subList(start, surviving.size)).render())
        }
        return copy(surface = rendered, orthographicSigns = signs,
            rutvaOccurrences = rutvaOccurrences.filter { it.varnaIndex !in deleted }
                .map { it.copy(varnaIndex = it.varnaIndex - deleted.count { removed -> removed < it.varnaIndex }) },
            completedPadaOrigins = completedPadaOrigins.filterIndexed { index, _ -> index !in deleted },
            grammaticalAccents = grammaticalAccents.filter { it.varnaIndex !in deleted }
                .map { it.copy(varnaIndex = it.varnaIndex - deleted.count { removed -> removed < it.varnaIndex }) })
    }

    /** UTF-16 boundary after the first phonological varṇa in the written upadeśa. */
    fun orthographicEndAfterInitialVarna(): Int {
        require(varnas.isNotEmpty()) { "An initial varṇa is required for $id." }
        return if (varnas.first() is dev.panini.shiksha.Vyanjana && varnas.getOrNull(1) == dev.panini.shiksha.Svara.A) 1
        else listOf(varnas.first()).toDevanagari().length
    }

    init {
        nonOperativeUpadeshaSegments.forEach { segment ->
            require(segment.start >= 0 && segment.endExclusive <= upadesha.length && segment.start < segment.endExclusive) {
                "Non-operative upadeśa segment ${segment.start}..${segment.endExclusive} is outside $id:$upadesha."
            }
            require(upadesha.substring(segment.start, segment.endExclusive) == segment.text) {
                "Non-operative upadeśa segment ${segment.start}..${segment.endExclusive} (${segment.text}) is stale on $id:$upadesha."
            }
        }
    }

    val itProcessingPending: Boolean
        get() = itProcessingPhase == dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA ||
            itProcessingPhase == dev.panini.derivation.ItProcessingPhase.DESIGNATED

    companion object {
        /** Preserves Dhātupāṭha metadata when a root enters a derivation. */
        fun fromDhatu(dhatu: Dhatu, id: String = "dhatu"): DerivationTerm = DerivationTerm(
            id = id,
            surface = dhatu.derivationalSurface,
            kind = TermKind.DHATU,
            upadesha = dhatu.upadesha,
            itStatus = dhatu.itStatus,
            gana = dhatu.gana,
            blocksNicGuna = dhatu.blocksNicGuna,
            lexicalAccent = dhatu.svara,
            lexicalAccentSource = "Dhātupāṭha:${dhatu.id}",
            lexicalAccentVowelIndex = DevanagariVowelLoci.positions(dhatu.derivationalSurface)
                .takeIf { it.size == 1 }
                ?.let { 0 },
            sourceDhatuId = dhatu.id,
            sourceDhatuKrama = dhatu.krama,
        )
    }

    fun hasEffectiveMarker(marker: ItMarker): Boolean =
        itMarkerEffects[marker]?.enabled ?: (marker in itMarkers || (sthaniProps?.itMarkers?.contains(marker) == true))

    fun matchesUpadesha(value: String): Boolean =
        upadesha == value || sthaniProps?.upadesha == value

    fun replaceWholeAffix(
        replacementSurface: String,
        replacementUpadesha: String,
        sutra: String,
        policy: WholeAffixDesignationPolicy,
    ): DerivationTerm {
        val allDesignations = itDesignations + deferredItDesignations
        val inherited = SthaniProperties(
            upadesha = sthaniProps?.upadesha ?: upadesha,
            itMarkers = sthaniProps?.itMarkers.orEmpty() + itMarkers,
        )
        return when (policy) {
            is WholeAffixDesignationPolicy.PreserveAndRemap -> {
                require(policy.remaps.size + policy.consumed.size == allDesignations.size) {
                    "$sutra must explicitly remap or consume every designation on $id " +
                        "(${allDesignations.size} designations, ${policy.remaps.size} remaps, ${policy.consumed.size} consumed)."
                }
                fun remap(designation: ItDesignation): ItDesignation? {
                    val matchingRemaps = policy.remaps.filter {
                        it.oldStart == designation.start && it.oldEndExclusive == designation.endExclusive
                    }
                    val matchingConsumptions = policy.consumed.filter {
                        it.oldStart == designation.start && it.oldEndExclusive == designation.endExclusive
                    }
                    require(matchingRemaps.size + matchingConsumptions.size == 1) {
                        "$sutra must uniquely remap or consume ${designation.start}..${designation.endExclusive} on $id."
                    }
                    if (matchingConsumptions.isNotEmpty()) return null
                    val remap = matchingRemaps.single()
                    require(remap.newStart >= 0 && remap.newEndExclusive <= replacementSurface.length && remap.newStart < remap.newEndExclusive)
                    val newText = replacementSurface.substring(remap.newStart, remap.newEndExclusive)
                    return designation.copy(start = remap.newStart, endExclusive = remap.newEndExclusive,
                        designatedText = newText, varnaIndices = remap.newVarnaIndices)
                }
                val remappedActive = itDesignations.mapNotNull(::remap)
                val remappedDeferred = deferredItDesignations.mapNotNull(::remap)
                val consumedMarkers = allDesignations.filter { designation ->
                    policy.consumed.any {
                        it.oldStart == designation.start && it.oldEndExclusive == designation.endExclusive
                    }
                }.mapTo(mutableSetOf()) { it.marker }
                copy(
                    surface = replacementSurface,
                    upadesha = replacementUpadesha,
                    rutvaOccurrences = emptyList(),
                    itDesignations = remappedActive,
                    deferredItDesignations = remappedDeferred,
                    itProcessingPhase = if (remappedActive.isNotEmpty()) ItProcessingPhase.DESIGNATED else itProcessingPhase,
                    sthaniProps = if (consumedMarkers.isEmpty()) sthaniProps else SthaniProperties(
                        upadesha = sthaniProps?.upadesha ?: upadesha,
                        itMarkers = sthaniProps?.itMarkers.orEmpty() + consumedMarkers,
                    ),
                )
            }
            WholeAffixDesignationPolicy.Consume -> copy(
                surface = replacementSurface,
                upadesha = replacementUpadesha,
                rutvaOccurrences = emptyList(),
                nonOperativeUpadeshaSegments = emptyList(),
                itDesignations = emptyList(),
                deferredItDesignations = emptyList(),
                itProcessingPhase = ItProcessingPhase.PROCESSED,
                itUpadeshaVarnaIndices = null,
                sthaniProps = inherited,
            )
            WholeAffixDesignationPolicy.FreshUpadesha -> copy(
                surface = replacementSurface,
                upadesha = replacementUpadesha,
                rutvaOccurrences = emptyList(),
                nonOperativeUpadeshaSegments = emptyList(),
                itUpadeshaVarnaIndices = null,
                itMarkers = emptySet(),
                itMarkerProvenance = emptySet(),
                itMarkerEffects = emptyMap(),
                itDesignations = emptyList(),
                deferredItDesignations = emptyList(),
                itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
                // A fresh annotated upadeśa supersedes the former affix's
                // it-status. Keep its identity for substitution provenance,
                // but do not let consumed markers govern the new raw affix.
                sthaniProps = SthaniProperties(upadesha = inherited.upadesha, itMarkers = emptySet()),
                createdBySutra = sutra,
            )
        }
    }
}

sealed interface WholeAffixDesignationPolicy {
    data class PreserveAndRemap(
        val remaps: List<ItDesignationRemap>,
        val consumed: List<ItDesignationConsumption> = emptyList(),
    ) : WholeAffixDesignationPolicy
    data object Consume : WholeAffixDesignationPolicy
    data object FreshUpadesha : WholeAffixDesignationPolicy
}

/** Consumes every designation before an affix is moved out of the active derivation. */
fun consumeAffixForDrop(
    term: DerivationTerm,
    sutra: String,
    droppedSurface: String = "",
): DerivationTerm {
    require(term.kind == TermKind.PRATYAYA || term.kind == TermKind.AGAMA || term.kind == TermKind.AUGMENT || term.kind == TermKind.ADESHA) {
        "$sutra cannot consume non-affix term ${term.id}."
    }
    val originalSurface = term.surface
    return term.replaceWholeAffix(
        replacementSurface = droppedSurface,
        replacementUpadesha = term.upadesha,
        sutra = sutra,
        policy = WholeAffixDesignationPolicy.Consume,
    ).copy(
        droppedBySutra = sutra,
        originalSurfaceBeforeDrop = originalSurface,
        rutvaOccurrences = emptyList(),
        originalRutvaOccurrencesBeforeDrop = term.rutvaOccurrences,
        // These spans describe the retained source upadeśa, not the empty operative surface.
        nonOperativeUpadeshaSegments = term.nonOperativeUpadeshaSegments,
        completedPadaOrigins = if (droppedSurface.isEmpty()) emptyList() else term.completedPadaOrigins,
        originalCompletedPadaOriginsBeforeDrop = term.completedPadaOrigins,
        grammaticalAccents = if (droppedSurface.isEmpty()) emptyList() else term.grammaticalAccents,
        originalGrammaticalAccentsBeforeDrop = term.grammaticalAccents,
    )
}

/** Drops a merged term, enforcing explicit designation consumption whenever that term is an affix. */
fun dropTermWithLifecycle(term: DerivationTerm, sutra: String): DerivationTerm =
    if (term.kind == TermKind.PRATYAYA || term.kind == TermKind.AGAMA || term.kind == TermKind.AUGMENT || term.kind == TermKind.ADESHA) {
        consumeAffixForDrop(term, sutra)
    } else {
        term.copy(surface = "", droppedBySutra = sutra, originalSurfaceBeforeDrop = term.surface,
            rutvaOccurrences = emptyList(), originalRutvaOccurrencesBeforeDrop = term.rutvaOccurrences,
            completedPadaOrigins = emptyList(), originalCompletedPadaOriginsBeforeDrop = term.completedPadaOrigins,
            grammaticalAccents = emptyList(), originalGrammaticalAccentsBeforeDrop = term.grammaticalAccents)
    }

data class ItDesignationRemap(
    val oldStart: Int,
    val oldEndExclusive: Int,
    val newStart: Int,
    val newEndExclusive: Int,
    val newVarnaIndices: Set<Int>,
)

data class ItDesignationConsumption(val oldStart: Int, val oldEndExclusive: Int)

enum class ItProcessingPhase {
    /** The term is already an effective form or has no it-processing to perform. */
    PROCESSED,
    /** The raw upadeśa is waiting for 1.3.2–1.3.8 to designate exact spans. */
    RAW_UPADESHA,
    /** At least one exact span has been designated and awaits 1.3.9. */
    DESIGNATED,
    /** Substitution rules must finish before the replacement upadeśa can enter it-processing. */
    DEFERRED_SUBSTITUTION,
}

data class ItDesignation(
    val start: Int,
    val endExclusive: Int,
    val marker: ItMarker,
    val sutra: String,
    /** Original designated segment; detects a designation consumed by a later whole-term substitution. */
    val designatedText: String,
    /** Exact phonological occurrences designated for lopa; written spans are provenance only. */
    val varnaIndices: Set<Int>,
) {
    init {
        require(varnaIndices.isNotEmpty() && varnaIndices.all { it >= 0 })
    }
}

data class ItMarkerProvenance(
    val marker: ItMarker,
    val designationSutra: String,
    val designatedText: String,
)

/** An exact written span that explains an upadeśa but never enters grammatical operations. */
data class NonOperativeUpadeshaSegment(
    val start: Int,
    val endExclusive: Int,
    val text: String,
    val function: NonOperativeUpadeshaFunction,
)

enum class NonOperativeUpadeshaFunction {
    UCCARANARTHA,
}

data class SthaniProperties(
    val upadesha: String?,
    val itMarkers: Set<ItMarker>
)

enum class TermKind { DHATU, PRATIPADIKA, PRATYAYA, AGAMA, AUGMENT, ADESHA }
enum class DerivationStage { INITIAL, PRATYAYA_SELECTED, IT_PROCESSED, ANGAKARYA, PADA_FORMED, FINAL }

data class SamjnaAssignment(val targetId: String, val samjna: Samjna)

/**
 * The term's written signs together with those of its source text, each kept as often as either list has it. Two
 * avagrahas at one place (भिक्षाऽऽदिभ्यः) are two signs, not one written twice; a plain distinct() would drop one.
 */
internal fun DerivationTerm.sourceAndCurrentSigns(): List<OrthographicSignPlacement> {
    val result = orthographicSigns.toMutableList()
    val unmatched = orthographicSigns.toMutableList()
    for (sign in phonologicalText.sourceOrthographicSigns) if (!unmatched.remove(sign)) result += sign
    return result
}
