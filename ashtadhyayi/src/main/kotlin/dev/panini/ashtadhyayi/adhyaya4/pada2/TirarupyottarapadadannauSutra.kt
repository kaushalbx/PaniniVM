package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.106 तीररूप्योत्तरपदादञ्ञौ: काकतीर, पाल्वलतीर, वार्करूप्य, शैवरूप्य. */
object TirarupyottarapadadannauSutra : TaddhitaAffixSutra(
    "4.2.106", "तीररूप्योत्तरपदादञ्ञौ",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.shaishika, listOf("अञ्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("तीर") || stem.endsWith("रूप्य")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.endsWith("तीर")) "अञ्" else "ञ")
}
