package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.14 शमि धातोः संज्ञायाम्: शङ्कर, शम्भव, शंवद. */
object ShamiDhatohSamjnayamSutra : KrtAffixSutra(
    "3.2.14", "शमि धातोः संज्ञायाम्",
    "शम् उपपद रहते संज्ञा में सब धातुओं से अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.up("शम्") && it.says(SAMJNA) && !it.root("स्था")
}
