package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.123 रोपधेतोः प्राचाम्: पाटलिपुत्रक, काकन्दक. That the place lies in the east is stated, except for the names the Kāśikā gives; दात्तामित्रीय is not eastern. */
object RopadhetohPracamSutra : TaddhitaAffixSutra(
    "4.2.123", "रोपधेतोः प्राचाम्",
    "पूर्व देश के वृद्ध-संज्ञक रोपध और ईकारान्त नाम से शैषिक अर्थों में वुञ् होता है।",
    TaddhitaArtha.shaishika, listOf("वुञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = (state.says(DerivationalEnvironment.PRACYA_DESHA) || stem.isIn("पाटलिपुत्र", "ऐकचक्र", "काकन्दी", "माकन्दी")) &&
        // वृद्धाद् इत्येव, where 1.1.75 counts an एङ् of the east as vṛddha.
        (stem.isVrddhaStem() || stem.varnas.firstOrNull { it is dev.panini.shiksha.Svara } in setOf(dev.panini.shiksha.Svara.E, dev.panini.shiksha.Svara.O)) &&
        (stem.varnas.lastOrNull() == dev.panini.shiksha.Svara.II || stem.varnas.getOrNull(stem.varnas.lastIndex - 1) == dev.panini.shiksha.Vyanjana.RA)
}
