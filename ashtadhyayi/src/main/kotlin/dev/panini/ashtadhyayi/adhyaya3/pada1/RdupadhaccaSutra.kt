package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.110 ऋदुपधाच्चाकॢपिचृतेः: वृत्यम्, वृध्यम्; but कल्प्यम्, चर्त्यम्. With पाणि and with सम् and अव together सृज् has ण्यत्: पाणिसर्ग्या. */
object RdupadhaccaSutra : KrtAffixSutra(
    "3.1.110", "ऋदुपधाच्चाकॢपिचृतेः",
    "क्ऌप् और चृत् को छोड़ ऋकारोपध धातु से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = !it.nic && it.hasRUpadha && !it.root("कृप्", "चृत्") && !(it.root("सृज्") && (it.up("पाणि") || it.pres == listOf("सम्", "अव")))
}
