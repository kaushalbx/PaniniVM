package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.105 ऋतोरण्: आर्तव.
 *
 * Vārttika: `UpavastradibhyaVartika`.
 */
object RtoranSutra : TaddhitaAffixSutra(
    "5.1.105", "ऋतोरण्",
    "ऋतु से इसका समय आ गया है के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PRAPTAM), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ऋतु")
}
