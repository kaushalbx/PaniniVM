package dev.panini.ashtadhyayi

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** A stem and the taddhita affix (4.1.76) after it, once the affix has lost its markers. */
internal data class TaddhitaJunction(val stem: DerivationTerm, val affix: DerivationTerm)

internal fun DerivationState.taddhitaJunction(): TaddhitaJunction? {
    if (terms.size < 2) return null
    val stem = terms[terms.size - 2]; val affix = terms.last()
    if (stem.kind != TermKind.PRATIPADIKA || affix.itProcessingPhase != ItProcessingPhase.PROCESSED) return null
    if (affix.kind != TermKind.PRATYAYA || affix.sourceSupAffix != null) return null
    if (samjnas.none { it.targetId == affix.id && it.samjna == Samjna.TADDHITA } && !affix.isTaught()) return null
    return TaddhitaJunction(stem, affix)
}

internal fun DerivationState.hasSamjna(term: DerivationTerm, samjna: Samjna) = samjnas.any { it.targetId == term.id && it.samjna == samjna }

/** A sūtra of 4.1.83–5.2.140 has given the affix for the sense stated, so no other is wanted (शतिक, सहस्रिन्). */
internal fun DerivationState.taddhitaIsGiven() = allEffectiveTerms.any { it.id == "taddhita" }

/** The affix is taught in 4.1.76–5.4. */
private fun DerivationTerm.isTaught() = createdBySutra?.split('.')?.mapNotNull(String::toIntOrNull)?.let { n ->
    n.size == 3 && (n[0] == 5 || n[0] == 4 && (n[1] > 1 || n[2] > 76)) } == true

/** The same, where the stem is भ (1.4.18): the affix begins with a vowel or य्. */
internal fun DerivationState.bhaJunction() = taddhitaJunction()?.takeIf { hasSamjna(it.stem, Samjna.BHA) }

internal val an = listOf(Svara.A, Vyanjana.NA)
internal val ishthemeyas = setOf("इमनिँच्", "इष्ठन्", "ईयसुँन्")

/** The place of the ṭi (1.1.64): the last vowel and what follows it. */
internal fun DerivationTerm.tiIndex() = dev.panini.ashtadhyayi.adhyaya1.pada1.AcoAntyadiTiSutra.index(varnas)

internal fun DerivationState.forbid(at: TaddhitaJunction, rule: String, sutra: String) = blockAtBoundary(rule, at.stem.id, at.affix.id, sutra)
internal fun DerivationState.forbidden(at: TaddhitaJunction, rule: String) = isBlockedAtBoundary(rule, at.stem.id, at.affix.id)
