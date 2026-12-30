package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.77 तावतिथं ग्रहणमिति लुग्वा: द्विक, द्वितीयक: a text gone over for the second time. The affix always goes when the person is meant (षट्क: vārttika). */
object TavatithamGrahanamItiSutra : TaddhitaAffixSutra(
    "5.2.77", "तावतिथं ग्रहणमिति लुग्वा",
    "पूरणप्रत्ययान्त से ग्रहण के अर्थ में कन् होता है और पूरण प्रत्यय का विकल्प से लुक्।",
    setOf(DerivationalMeaning.TAVATITHA_GRAHANA), listOf("कन्"),
) {
    private val cardinal = mapOf("द्वितीय" to "द्वि", "तृतीय" to "त्रि", "चतुर्थ" to "चतुर्", "पञ्चम" to "पञ्चन्", "षष्ठ" to "षष्", "सप्तम" to "सप्तन्", "अष्टम" to "अष्टन्", "नवम" to "नवन्", "दशम" to "दशन्")

    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.surface in cardinal

    override val hasAlternatives: Boolean get() = true

    /** The affix with the ordinal's own affix gone, and beside it with that affix kept. */
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = state.terms.first()
        val kept = super.applyAll(state)
        val gone = kept.map { it.copy(state = it.state.copy(terms = it.state.terms.map { term -> if (term.id == stem.id) DerivationTerm(stem.id, cardinal.getValue(stem.surface), TermKind.PRATIPADIKA) else term }), explanation = it.explanation + " The ordinal's affix goes.") }
        return if (state.says(DerivationalEnvironment.PURUSHA_GRAHITR)) gone else gone + kept
    }
}
