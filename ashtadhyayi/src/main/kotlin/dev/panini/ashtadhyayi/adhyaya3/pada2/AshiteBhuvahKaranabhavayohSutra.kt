package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.45 आशिते भुवः करणभावयोः: आशितम्भव. */
object AshiteBhuvahKaranabhavayohSutra : KrtAffixSutra(
    "3.2.45", "आशिते भुवः करणभावयोः",
    "आशित उपपद रहते करण और भाव में भू से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.BHAVA),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.up("आशित") && it.root("भू")
}
