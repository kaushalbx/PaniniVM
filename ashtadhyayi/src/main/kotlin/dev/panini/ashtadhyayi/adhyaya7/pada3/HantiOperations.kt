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

/** A noun that is हन् with क्विप् after another word, once 6.4.134 has brought its ह् and न् together: वृत्रह्न्. */
internal fun DerivationState.hantiStem(): DerivationTerm? = terms.firstOrNull { it.kind == TermKind.PRATIPADIKA && (it.sourceDhatuId == "02.0002" &&
    "क्विप्" in it.sourceSuffixUpadeshas || it.upadesha in setOf("ब्रह्महन्", "भ्रूणहन्", "वृत्रहन्")) && it.varnas.takeLast(2) == listOf(dev.panini.shiksha.Vyanjana.HA, dev.panini.shiksha.Vyanjana.NA) }
