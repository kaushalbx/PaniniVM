package dev.panini.derivation

import dev.panini.shiksha.LexicalUse
import dev.panini.core.Karaka
import dev.panini.core.Linga
import dev.panini.core.ItMarker
import dev.panini.core.NominalCategory
import dev.panini.core.Prayoga
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.analysis.SemanticRelation
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.analysis.ParticipantFacts

/** Typed input for a nominal (sup) derivation. */
data class SubantaDerivationRequest(
    val pratipadika: String,
    val vibhakti: Vibhakti,
    val vacana: Vacana,
    val linga: Linga = Linga.PUMS,
    val stemFormation: NominalStemFormation = NominalStemFormation.UNSPECIFIED,
    /** Underlying lexical head when [pratipadika] is a compound surface. */
    val compoundHeadUpadesha: String? = null,
    val samasaType: SamasaType? = null,
    val sourceSuffixUpadeshas: Set<String> = emptySet(),
    /** Explicit lexical identity of a supplied formed stem; never guessed from its spelling. */
    val pratipadikaUpadesha: String = pratipadika,
    /** प्रथमा in address (2.3.47 सम्बोधने च); its singular is सम्बुद्धि (2.3.49). */
    val sambodhana: Boolean = false,
    /** Dhātupāṭha id of the root a supplied kṛt stem was formed from (प्राच् from अञ्च्); never guessed from spelling. */
    val sourceDhatuId: String? = null,
    /** First member of a supplied compound stem before sandhi (प्रति for प्रत्यच्). */
    val purvapadaUpadesha: String? = null,
    /** Circumstances the speaker states, such as `BHASHITAPUMSKA` for 7.1.74; never inferred from the stem. */
    val environments: Set<DerivationalEnvironment> = emptySet(),
    /** What the word is said of, for the gaṇas that ask it: पूर्व of a relative position is a sarvanāma. */
    val lexicalUses: Set<LexicalUse> = emptySet(),
) {
    init {
        require(pratipadika.isNotBlank()) { "A prātipadika is required." }
        require(pratipadikaUpadesha.isNotBlank()) { "A lexical prātipadika identity is required." }
        require(!sambodhana || vibhakti == Vibhakti.PRATHAMA) { "Address takes प्रथमा (2.3.47)." }
    }

    fun initialState(): DerivationState = DerivationState(
        terms = listOf(
            DerivationTerm(
                "pratipadika",
                pratipadika,
                TermKind.PRATIPADIKA,
                upadesha = pratipadikaUpadesha,
                itMarkers = stemFormation.retainedItMarkers,
                establishedBySutras = stemFormation.establishedBySutras,
                compoundHeadUpadesha = compoundHeadUpadesha,
                sourceSuffixUpadeshas = sourceSuffixUpadeshas,
                sourceDhatuId = sourceDhatuId,
                purvapadaUpadesha = purvapadaUpadesha,
                lexicalUses = lexicalUses,
            ),
        ),
        context = DerivationalContext(
            rupa = Rupa(linga = linga, vibhakti = vibhakti, vacana = vacana, isVocative = sambodhana),
            samasaType = samasaType,
            environments = environments,
        ),
    )
}

/** Explicit provenance of a supplied, already-formed nominal stem. */
enum class NominalStemFormation(
    internal val retainedItMarkers: Set<ItMarker>,
    internal val establishedBySutras: Set<String>,
) {
    UNSPECIFIED(emptySet(), emptySet()),
    AP(setOf(ItMarker.P), setOf("4.1.4")),
}

/** Input request for deriving a nominal form from a semantic Kāraka relation. */
data class KarakaSubantaDerivationRequest(
    val pratipadika: String,
    val karaka: Karaka,
    val vacana: Vacana,
    val dhatu: String,
    val linga: Linga = Linga.PUMS,
    val isSakarmaka: Boolean = true,
    val prayoga: Prayoga = Prayoga.KARTARI,
    val semanticRelations: Set<SemanticRelation>? = null,
    val categories: Set<NominalCategory>? = null,
    val upapada: String? = null,
    val otherParticipants: List<ParticipantFacts>? = null,
    /** Written IDs address otherParticipants; an omitted object must be explicit. */
    val intendedObject: dev.panini.analysis.IntendedObject? = null,
)
