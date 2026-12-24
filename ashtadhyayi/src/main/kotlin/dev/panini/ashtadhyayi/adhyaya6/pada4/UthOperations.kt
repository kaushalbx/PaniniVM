package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

internal val notJhal = setOf<Varna>(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA,
    Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA)

/**
 * The root before a झलादि kit or ṅit affix, or before क्वि (6.4.15 क्विझलोः क्ङिति, read on into 6.4.19–21):
 * धुर्व् + क्विप् → धुर् (6.4.21).
 */
internal fun DerivationState.rootBeforeJhaladiKngit(): DerivationTerm? {
    rootBeforeKvi()?.let { return it }
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    val next = followingAffix(root) ?: return null
    return root.takeIf { next.firstVarna is Vyanjana && next.firstVarna !in notJhal && isKngit(next.affix) }
}

/** The same, or a nasal-initial kit or ṅit affix: अनुनासिके is read in 6.4.19 and 6.4.20, not in 6.4.21 (Kāśikā): प्रश्न, विश्न. */
internal fun DerivationState.rootBeforeAnunasikaKviJhal(): DerivationTerm? = rootBeforeJhaladiKngit() ?: run {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    val next = followingAffix(root) ?: return null
    root.takeIf { next.firstVarna in nasals && isKngit(next.affix) }
}

/** The root right before क्विप्, whose own sounds are its its and the dropped व् (6.1.67). */
internal fun DerivationState.rootBeforeKvi(): DerivationTerm? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    val kvi = terms.getOrNull(terms.indexOf(root) + 1) ?: return null
    return root.takeIf { kvi.hasCurrentAffix(KrtAffix.KVIP) && kvi.varnas.size <= 1 && kvi.itProcessingPhase == ItProcessingPhase.PROCESSED }
}

private val nasals = setOf<Varna>(Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA, Vyanjana.MA)

internal val jvaradi = setOf("ज्वरँ", "ञित्वराँ", "स्रिवुँ", "अवँ", "मवँ")

internal fun DerivationTerm.isJvaradi() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } in jvaradi

internal val chhVa = setOf<Varna>(Vyanjana.CHA, Vyanjana.VA)
