package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** The noun and the sup after it, once the sup has lost its markers. */
internal fun DerivationState.stemBeforeSup(): Pair<DerivationTerm, DerivationTerm>? {
    val stem = terms.getOrNull(terms.lastIndex - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas.isNotEmpty() && it.pendingBaseComposition == null } ?: return null
    val sup = terms.last()
    if (sup.sourceSupAffix == null || !sup.hasShedMarkers() || sup.itDesignations.isNotEmpty() || sup.deferredItDesignations.isNotEmpty()) return null
    return stem to sup
}

/** The stem and the case ending while the ending may still have its markers, for rules that put another ending in its place. */
internal fun DerivationState.stemBeforeRawSup(): Pair<DerivationTerm, DerivationTerm>? {
    val stem = terms.getOrNull(terms.lastIndex - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas.isNotEmpty() && it.pendingBaseComposition == null } ?: return null
    return terms.last().takeIf { it.sourceSupAffix != null }?.let { stem to it }
}

/** The sup no longer stands as it is taught: the markers of सुँ, जस्, औट्, शस्, टा and the rest are gone (1.3.9). भिस्, अम् and the like have none. */
internal fun DerivationTerm.hasShedMarkers(): Boolean = itProcessingPhase == ItProcessingPhase.PROCESSED && itDesignations.isEmpty() &&
    (sourceSupAffix !in marked || varnas != requireNotNull(sourceSupAffix).upadesha.toVarnas())

private val marked = setOf(SupAffix.SU, SupAffix.JAS, SupAffix.AUT, SupAffix.SAS, SupAffix.TA, SupAffix.NGE, SupAffix.NGASI, SupAffix.NGAS, SupAffix.NGI, SupAffix.SUP)

private val strong = setOf(SupAffix.SU, SupAffix.AU, SupAffix.JAS, SupAffix.AM, SupAffix.AUT)

/** The sup is a सर्वनामस्थान of a word that is not neuter (1.1.43), and not the one of address when [notInAddress]. */
internal fun DerivationState.isStrongSup(sup: DerivationTerm, notInAddress: Boolean = false): Boolean =
    sup.sourceSupAffix in strong && !HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(this) &&
        !(notInAddress && samjnas.any { it.targetId == sup.id && it.samjna == Samjna.SAMBUDDHI })

/** The stem is भ before [sup] (1.4.18): the ending begins with a vowel and is not a सर्वनामस्थान. */
internal fun isWeakVowelSup(sup: DerivationTerm): Boolean = sup.sourceSupAffix !in strong && sup.varnas.firstOrNull() is Svara

/** 7.1.85 names पथिन्, मथिन् and ऋभुक्षिन्; the later rules carry them on. */
internal val pathyadi = setOf("पथिन्", "मथिन्", "ऋभुक्षिन्")

/** रूपातिदेश (Kāśikā on 7.1.95): क्रोष्टु takes the form क्रोष्टृ, which the later rules see as a stem in तृच्. */
internal fun DerivationState.krostuAsTrc(stem: DerivationTerm, sutra: String): DerivationState {
    val changed = replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.R), sutra)
    val current = changed.terms.single { it.id == stem.id }
    return changed.replaceTerm(stem.id, current.copy(upadesha = "क्रोष्टृ", sourceSuffixUpadeshas = setOf("तृच्"))).copy(
        // A stem in ऋ is not घि (1.4.7).
        samjnas = changed.samjnas.filterNot { it.targetId == stem.id && it.samjna == Samjna.GHI }.toSet(), stage = DerivationStage.ANGAKARYA)
}
