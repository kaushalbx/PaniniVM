package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.146 निन्दहिंसक्लिशखादविनाशपरिक्षिपपरिरटपरिवादिव्याभाषासूयो वुञ्: निन्दक, हिंसक, क्लेशक. */
object NindahimsaklishaVunSutra : KrtAffixSutra(
    "3.2.146", "निन्दहिंसक्लिशखादविनाशपरिक्षिपपरिरटपरिवादिव्याभाषासूयो वुञ्",
    "निन्द्, हिंस् आदि से शील अर्थ में वुञ् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("वुञ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("निन्द्") || it.pres.isEmpty() && it.root("हिंस्") || it.pres.isEmpty() && it.root("क्लिश्") || it.pres.isEmpty() && it.root("खाद्") || it.pre == "परि" && it.root("क्षिप्") || it.pre == "परि" && it.root("रट्") || it.pre == "परि" && it.root("वद्") || it.pre == "वि" && it.root("नश्") && it.nic || it.pres == listOf("वि", "आङ्") && it.root("भाष्")
}
