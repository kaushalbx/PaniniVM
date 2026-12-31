package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.5 तुन्दशोकयोः परिमृजापनुदोः: तुन्दपरिमृज, शोकापनुद.
 *
 * Vārttika: `MulavibhujadibhyahVartika`.
 */
object TundashokayohParimrjapanudohSutra : KrtAffixSutra(
    "3.2.5", "तुन्दशोकयोः परिमृजापनुदोः",
    "तुन्द उपपद रहते परि-मृज् से और शोक रहते अप-नुद् से क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.up("तुन्द") && it.pre == "परि" && it.root("मृज्") || it.up("शोक") && it.pre == "अप" && it.root("नुद्"))
}
