package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.157 जिदृक्षिविश्रीण्वमाव्यथाभ्यमपरिभूप्रसूभ्यश्च: जित्वर, दरिन्, क्षयिन्. */
object JidrkshivishriInihSutra : KrtAffixSutra(
    "3.2.157", "जिदृक्षिविश्रीण्वमाव्यथाभ्यमपरिभूप्रसूभ्यश्च",
    "जि, दृ, क्षि, विश्रि, इण् आदि से शील अर्थ में इनि होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("इनिँ"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("जि") || it.pres.isEmpty() && it.root("दृ") || it.pres.isEmpty() && it.root("क्षि") || it.pre == "वि" && it.root("श्रि") || it.pre == "अति" && it.root("इ") || it.pres.isEmpty() && it.root("वम्") || it.pre == "अभि" && it.root("अम्") || it.pre == "परि" && it.root("भू") || it.pre == "प्र" && it.root("सू")
}
