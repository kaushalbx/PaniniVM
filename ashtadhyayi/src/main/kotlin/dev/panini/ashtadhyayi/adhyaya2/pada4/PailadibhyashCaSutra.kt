package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.59 पैलादिभ्यश्च: पैल and its like name the युवन् too: पैल the father, पैल the son. The list is open (आकृतिगण), and the Kāśikā puts बौधि, जाबालि, औदुम्बरि and भाण्डीजङ्घि there. */
object PailadibhyashCaSutra : TaddhitaLukSutra(
    "2.4.59", "पैलादिभ्यश्च",
    "पैल आदि से युव-प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.YUVAN_APATYA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.inGana(26) || stem.isIn("बौधि", "जाबालि", "औदुम्बरि", "भाण्डीजङ्घि")
}
