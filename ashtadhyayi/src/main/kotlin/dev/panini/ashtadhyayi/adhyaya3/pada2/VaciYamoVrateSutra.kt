package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.40 वाचि यमो व्रते: वाचंयम. */
object VaciYamoVrateSutra : KrtAffixSutra(
    "3.2.40", "वाचि यमो व्रते",
    "वाच् उपपद रहते व्रत में यम् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("वाच्") && it.root("यम्") && it.says(VRATA)

    // 6.3.69 वाचंयमपुरंदरौ च
    override fun upapadaForm(ask: KrtAsk): String? = "वाचम्"
}
