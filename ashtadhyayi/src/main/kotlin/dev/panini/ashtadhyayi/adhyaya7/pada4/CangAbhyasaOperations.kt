package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.adhyaya3.pada1.hasAyaStem
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.isDirgha

internal fun DerivationState.hasCang(): Boolean = terms.any { it.upadesha == "चङ्" }

/** The root that carries णिच् before चङ्, or null when this is not a ṇyanta caṅ aorist. */
internal fun DerivationState.cangNicRoot(): DerivationTerm? {
    if (!hasCang()) return null
    val nicSeen = terms.any { it.matchesAffix(SanadiAffix.NIC) } ||
        droppedTerms.any { it.matchesAffix(SanadiAffix.NIC) }
    if (!nicSeen) return null
    return terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
}

/** 1.4.10–11 laghu: a short vowel followed by at most one consonant before the next vowel. */
internal fun isLightRootSyllable(root: DerivationTerm): Boolean {
    val v = root.varnas
    val vowel = v.indexOfFirst { it is Svara }
    if (vowel < 0 || (v[vowel] as Svara).isDirgha || v[vowel] in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU)) return false
    return v.size - vowel - 1 <= 1
}

internal fun rootUpadeshaOf(root: DerivationTerm): String =
    root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha

/** The finished abhyāsa (one consonant and one vowel) of a ṇyanta caṅ aorist whose root syllable is light. */
internal fun sanvatAbhyasa(context: DerivationState): DerivationTerm? {
    val root = context.cangNicRoot() ?: return null
    if (NauCangyUpadhayaHrasvahSutra.matches(context) || BhrajadiSutra.matches(context)) return null
    if ("6.4.48" in context.appliedSutras || context.hasAyaStem()) return null // अग्लोप
    if (AtSmrdrtvaraSutra.governs(root)) return null // अपस्पशत्
    val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
    // Wait for 7.4.59–7.4.66 and 8.4.54 to leave one consonant and a short vowel.
    val v = abhyasa.varnas
    if (v.size != 2 || v[0] !is Vyanjana || v[1] !is Svara || (v[1] as Svara).isDirgha) return null
    if (v[0] in setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.HA)) return null
    return abhyasa.takeIf { isLightRootSyllable(root) }
}
