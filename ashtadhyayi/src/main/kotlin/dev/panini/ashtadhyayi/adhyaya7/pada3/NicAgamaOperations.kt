package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/**
 * The listed root of a term, found by its upadeśa or, where a derivation carries the marker-free
 * root (स्था for ष्ठा, मे for मेङ्), by that surface; true when it ends in one of [finals].
 */
internal fun listedRootEndsIn(term: DerivationTerm, finals: Set<Svara>): Boolean = DhatuPatha.all.any {
    (it.upadesha == term.upadesha && it.sourceVarnas.lastOrNull() in finals) ||
        (it.derivationalSurface == term.upadesha &&
            it.derivationalSurface.toVarnas().lastOrNull() in finals)
}
