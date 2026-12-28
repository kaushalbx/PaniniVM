package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.143 वौ कषलसकत्थस्रम्भः: विकाषिन्, विलासिन्, विकत्थिन्. */
object VauKashalasakatthasrambhahSutra : KrtAffixSutra(
    "3.2.143", "वौ कषलसकत्थस्रम्भः",
    "वि-पूर्वक कष्, लस्, कत्थ्, स्रम्भ् से शील अर्थ में घिनुण् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घिनुँण्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "वि" && it.root("कष्") || it.pre == "वि" && it.root("लस्") || it.pre == "वि" && it.root("कत्थ्") || it.pre == "वि" && it.root("स्रम्भ्")
}
