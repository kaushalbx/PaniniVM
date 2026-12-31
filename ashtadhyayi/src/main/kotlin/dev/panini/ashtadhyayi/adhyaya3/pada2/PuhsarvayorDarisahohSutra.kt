package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.41 पूःसर्वयोर्दारिसहोः: पुरन्दर, सर्वंसह.
 *
 * Vārttika: `BhageCaDarehVartika`.
 */
object PuhsarvayorDarisahohSutra : KrtAffixSutra(
    "3.2.41", "पूःसर्वयोर्दारिसहोः",
    "पुर् रहते ण्यन्त दॄ से और सर्व रहते सह् से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.up("पुर्") && it.root("दॄ") && it.nic || it.up("सर्व") && it.root("सह्"))

    // 6.3.69 वाचंयमपुरंदरौ च
    override fun upapadaForm(ask: KrtAsk): String? = if (ask.up("पुर्")) "पुरम्" else null
}
