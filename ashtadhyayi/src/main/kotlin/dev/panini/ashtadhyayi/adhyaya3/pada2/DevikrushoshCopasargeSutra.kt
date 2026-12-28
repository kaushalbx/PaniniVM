package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.147 देविक्रुशोश्चोपसर्गे: आक्रोशक, परिक्रोशक, आदेवक. */
object DevikrushoshCopasargeSutra : KrtAffixSutra(
    "3.2.147", "देविक्रुशोश्चोपसर्गे",
    "उपसर्ग-पूर्वक ण्यन्त दिव् और क्रुश् से शील अर्थ में वुञ् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("वुञ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isNotEmpty() && (it.root("दिव्") && it.nic || it.root("क्रुश्"))
}
