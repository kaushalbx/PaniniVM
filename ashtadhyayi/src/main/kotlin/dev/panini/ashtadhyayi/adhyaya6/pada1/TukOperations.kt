package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationState
import dev.panini.shiksha.Svara
import dev.panini.shiksha.isHrasva

internal fun DerivationState.longVowelTukSites(padaFinal: Boolean) =
    cheTukSites().filter { (it.vowel.varna as Svara).isHrasva != true && it.padaFinal == padaFinal &&
        !(padaFinal && isAngMang(it)) }

internal fun DerivationState.isAngMang(site: CheTukSite) =
    terms.single { it.id == site.vowel.termId }.upadesha in setOf("आङ्", "माङ्")
