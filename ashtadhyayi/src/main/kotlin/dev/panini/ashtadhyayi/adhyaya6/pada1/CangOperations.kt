package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya3.pada1.isBhavaKarman
import dev.panini.core.*
import dev.panini.derivation.*

/**
 * A ṇyanta root in the active लुङ् takes चङ् and is doubled first (6.1.2, 6.1.11). The आट् joins the root's vowel, and तुक् comes
 * before its छ्, only after that: ऐरिरत्, अचच्छर्दत्.
 */
internal fun DerivationState.awaitsCangDoubling(): Boolean =
    effectiveContext.rupa.lakara == Lakara.LUNG && !isBhavaKarman() && "3.1.44" !in appliedSutras &&
        terms.none { it.upadesha == "सन्" } &&
        terms.none { it.id == "abhyasa" } &&
        (terms.any { it.kind == TermKind.DHATU && it.gana == DhatuGana.CURADI } || terms.any { it.matchesAffix(SanadiAffix.NIC) } || terms.any { it.upadesha == "चङ्" })

/** The आ of गाङ् meets the अ of शप् (6.1.101) before any rule that looks for an अ before the ending: गाते, गावहे. */
internal fun DerivationState.awaitsGaShap(): Boolean = isBareGa() && "6.1.101" !in appliedSutras &&
    effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING) && !effectiveContext.isAshirling

/** The root गा (01.1101) itself, with no sanādi affix asked for: its शप् gives गा, not an अ-final stem. Not गापयति, nor गीयते. */
fun DerivationState.isBareGa(): Boolean = terms.any { it.sourceDhatuId == "01.1101" } && effectiveContext.requestedSanadi.isEmpty() && !isBhavaKarman()
