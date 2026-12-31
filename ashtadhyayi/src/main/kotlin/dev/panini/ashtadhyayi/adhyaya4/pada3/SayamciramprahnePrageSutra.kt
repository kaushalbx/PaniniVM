package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 4.3.23 सायंचिरंप्राह्णेप्रगेऽव्ययेभ्यष्ट्युट्युलौ तुट् च: सायंतन, चिरंतन, प्राह्णेतन, दिवातन, प्राक्तन. ट्युट् differs in accent only.
 *
 * Vārttikas: `AgrapashcadDimacVartika`, `AntacCaVartika`, `CiraparutparAribhyasTnahVartika`, `PragasyaGalopashCaVartika`.
 */
object SayamciramprahnePrageSutra : TaddhitaAffixSutra(
    "4.3.23", "सायंचिरंप्राह्णेप्रगेऽव्ययेभ्यष्ट्युट्युलौ तुट् च",
    "सायम्, चिरम्, प्राह्णे, प्रगे और कालवाची अव्यय से ट्युल् होता है और उसे तुट् आगम।",
    TaddhitaArtha.shaishika, listOf("ट्युल्"), blocks = setOf("6.1.101", "6.1.97", "6.4.148", "6.1.78", "4.3.11", "4.2.114", "4.2.104"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सायम्", "चिरम्", "प्राह्णे", "प्रगे", "दोषा", "दिवा", "ह्यस्", "श्वस्", "अद्य", "सदा", "सना", "अधुना", "इदानीम्", "पुरा", "प्राक्", "अग्र")

    /** अग्रादिपश्चाड्डिमच् (vārttika): अग्रिम. */
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("अग्र")) "डिमच्" else "ट्युल्")

    /** तुट्, once 7.1.1 has made अन of the affix. */
    private fun awaitsTut(state: DerivationState) = state.taddhitaJunction()?.affix?.takeIf {
        it.upadesha == "ट्युल्" && it.varnas == listOf(Svara.A, Vyanjana.NA, Svara.A) }

    override fun matches(context: DerivationState) = awaitsTut(context) != null || super.matches(context)

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val affix = awaitsTut(state) ?: return super.applyAll(state)
        return listOf(DerivationChange(state.replaceTermVarnaRange(affix.id, 0, 1, listOf(Vyanjana.TA, Svara.A), mapOf(1 to 0), sutra)
            .let { it.copy(samjnas = it.samjnas.filterNot { s -> s.samjna == Samjna.BHA }.toSet()) }, "4.3.23 gives the affix तुट्."))
    }
}
