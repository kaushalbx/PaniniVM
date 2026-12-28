package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.25 वौ क्षुश्रुवः: विक्षाव, विश्राव. */
object VauKshushruvahSutra : KrtAffixSutra(
    "3.3.25", "वौ क्षुश्रुवः",
    "वि-पूर्वक क्षु, श्रु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.89"),
) {
    override fun applies(it: KrtAsk) = it.pre == "वि" && it.root("क्षु", "श्रु")
}
