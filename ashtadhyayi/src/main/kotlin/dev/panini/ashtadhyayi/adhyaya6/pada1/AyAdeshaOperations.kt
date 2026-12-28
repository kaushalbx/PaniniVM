package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** The dhātu's guṇa ए made before यत् itself (7.3.84), with यत् directly after: the tannimitta of 6.1.80. */
internal fun guneBeforeYat(state: DerivationState, roots: Set<String>, meaning: DerivationalMeaning): DerivationTerm? {
    return if (state.effectiveContext.requestedMeaning != meaning) null else guneBeforeYat(state, roots)
}

internal fun guneBeforeYat(state: DerivationState, roots: Set<String>): DerivationTerm? {
    val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU }
    val dhatu = state.terms.getOrNull(index) ?: return null
    val affix = state.terms.getOrNull(index + 1) ?: return null
    if (dhatu.upadesha !in roots || dhatu.varnas.lastOrNull() != Svara.E) return null
    if (affix.upadesha != "यत्" || affix.varnas.firstOrNull() != Vyanjana.YA) return null
    val caused = state.substitutions.any { it.targetId == dhatu.id && it.sourceVarnaIndex == dhatu.varnas.lastIndex && it.sutra == "7.3.84" }
    return dhatu.takeIf { caused }
}

internal fun DerivationState.ayAdesha(dhatu: DerivationTerm, sutra: String) =
    replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Svara.A, Vyanjana.YA), sutra)
