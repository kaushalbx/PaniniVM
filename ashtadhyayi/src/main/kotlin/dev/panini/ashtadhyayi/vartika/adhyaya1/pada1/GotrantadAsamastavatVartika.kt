package dev.panini.ashtadhyayi.vartika.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 1.1.73: a compound that ends in a gotra name takes the affix that name would take alone: घृतरौढीय, ओदनपाणिनीय, वृद्धकाश्यपीय; but not जिह्वाकात्य and हरितकात्य: जैह्वाकात, हारितकात. */
object GotrantadAsamastavatVartika : TaddhitaAffixSutra(
    "vartika:1.1.73:gotrantad", "गोत्रान्तादसमस्तवत् प्रत्ययो भवतीति वक्तव्यम्",
    "गोत्र से अन्त होने वाले समास से वही प्रत्यय होता है जो बिना समास के होता।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.112", "4.3.80", "4.3.126"),
) {
    private val gotra = listOf("रौढि", "पाणिनि", "काश्यप", "आम्भि")
    /** आम्भि has lost its first sound to the vowel before it: वृद्धाम्भि. */
    override fun applies(stem: DerivationTerm, state: DerivationState) = !stem.isVrddhaStem() && gotra.any { stem.endsWith(it) }
}
