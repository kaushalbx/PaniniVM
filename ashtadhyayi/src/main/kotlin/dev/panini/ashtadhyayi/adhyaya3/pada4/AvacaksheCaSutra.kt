package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.15 अवचक्षे च: रिपुणा नावचक्षे. */
object AvacaksheCaSutra : KrtAffixSutra(
    "3.4.15", "अवचक्षे च",
    "वेद में कृत्य के अर्थ में अवचक्षे निपातित है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("एश्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.root("चक्ष्") && it.pre == "अव"
    override fun readyForm(ask: KrtAsk) = "अवचक्षे"
}
