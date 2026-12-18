package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind

internal fun DerivationState.hanti(): DerivationTerm? =
    terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { it.upadesha in setOf("हनँ", "हन्") }

/** The first affix after हन् (kṛt, vikaraṇa, sanādi or tiṅ), when it is ञित् or णित्. */
internal fun DerivationState.nnitAfterHanti(dhatu: DerivationTerm): DerivationTerm? =
    terms.drop(terms.indexOf(dhatu) + 1).firstOrNull { it.kind == TermKind.PRATYAYA && it.varnas.isNotEmpty() }
        ?.takeIf { it.hasEffectiveMarker(ItMarker.NYIT) || it.hasEffectiveMarker(ItMarker.NIT) }
