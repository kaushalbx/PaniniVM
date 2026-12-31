package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.172 स्वपितृषोर्नजिङ्: स्वप्नज्, तृष्णज्.
 *
 * Vārttika: `DhrsheshCaVartika`.
 */
object SvapitrshorNajingSutra : KrtAffixSutra(
    "3.2.172", "स्वपितृषोर्नजिङ्",
    "स्वप्, तृष् और धृष् से शील अर्थ में नजिङ् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("नजिँङ्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("स्वप्", "तृष्")
}
