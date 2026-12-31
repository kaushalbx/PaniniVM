package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.107: घट्टना, वन्दना, वेदना. */
object GhattiVandiVidibhyahVartika : KrtAffixSutra(
    "vartika:3.3.107:ghatti-vandi-vidibhyah", "घट्टिवन्दिविदिभ्य उपसंख्यानम्",
    "घट्ट्, वन्द् और विद् से स्त्रीलिङ्ग में युच् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("युच्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.root("घट्ट्", "वन्द्", "विद्")
}
