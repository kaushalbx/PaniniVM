package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.144 अपे च लषः: विलाषिन्. */
object ApeCaLashahSutra : KrtAffixSutra(
    "3.2.144", "अपे च लषः",
    "अप और वि-पूर्वक लष् से शील अर्थ में घिनुण् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घिनुँण्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("अप", "वि") && it.root("लष्")
}
