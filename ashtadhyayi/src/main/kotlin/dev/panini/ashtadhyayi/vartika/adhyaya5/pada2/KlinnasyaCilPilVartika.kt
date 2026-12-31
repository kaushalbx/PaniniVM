package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.33: चिल्ल, पिल्ल, one with wet eyes. */
object KlinnasyaCilPilVartika : TaddhitaAffixSutra(
    "vartika:5.2.33:klinnasya-cil-pil", "क्लिन्नस्य चिल्पिल्लश्चास्य चक्षुषी",
    "क्लिन्न से उसकी आँखों के अर्थ में ल होता है और उसे चिल् और पिल् आदेश होते हैं।",
    setOf(DerivationalMeaning.KLINNA_CAKSHUS), listOf("ल"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क्लिन्न")

    override val hasAlternatives: Boolean get() = true

    /** The affix with each of the two that may stand for the stem. */
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = state.terms.single()
        return super.applyAll(state).flatMap { given -> listOf("चिल्", "पिल्").map { given.copy(state = given.state.stemBecomes(stem, it)) } }
    }
}
