package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** युष्मद् or अस्मद् with the sup after it, once that sup has lost its markers; null for any other word. */
internal fun DerivationState.personalPronounBeforeSup(): Pair<DerivationTerm, DerivationTerm>? {
    if ("6.4.1" !in activeAdhikaras) return null
    val stem = terms.getOrNull(terms.lastIndex - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && it.personalPronounIdentity() != null } ?: return null
    val suffix = terms.last()
    if (suffix.sourceSupAffix == null || suffix.itProcessingPhase != ItProcessingPhase.PROCESSED || suffix.itDesignations.isNotEmpty() || suffix.deferredItDesignations.isNotEmpty()) return null
    return stem to suffix
}

/** 7.2.92–7.2.97: the part of the pronoun up to its म् is replaced. [joins] says that the अ of the substitute meets the अ of अद् at once (6.1.97). */
internal fun DerivationState.replaceUpToM(sutra: String, yusmad: String, asmad: String, joins: Boolean): DerivationState {
    val stem = terms[terms.lastIndex - 1]
    val replacement = (if (stem.personalPronounIdentity() == PersonalPronounIdentity.YUSMAD) yusmad else asmad).toVarnas()
    val changed = replacePersonalPronounMaparyanta(stem.id, replacement, sutra)
    val current = changed.terms.single { it.id == stem.id }
    val at = current.varnas.size - 3
    return changed.replaceTerm(stem.id, current.copy(pendingBaseComposition =
        if (joins) PendingBaseComposition(at, current.varnas.subList(at, at + 2), sutra) else null)).copy(stage = DerivationStage.ANGAKARYA)
}

/** The pronoun still has its part up to म् and the sup is one of [sups]. */
internal fun DerivationState.awaitsMaparyanta(sutra: String, sups: (SupAffix) -> Boolean): Boolean {
    if ("7.2.91" !in activeAdhikaras) return false
    val (stem, suffix) = personalPronounBeforeSup() ?: return false
    return sutra !in stem.establishedBySutras && stem.pendingBaseComposition == null && stem.varnas.lastOrNull() == Vyanjana.DA &&
        stem.personalPronounMaparyantaRange() != null && sups(requireNotNull(suffix.sourceSupAffix))
}

/** 7.2.86–7.2.88: आ for the last sound; it joins the अ before it by 6.1.101. */
internal fun DerivationState.pronounFinalAa(sutra: String): DerivationState {
    val stem = terms[terms.lastIndex - 1]
    val changed = replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AA), sutra)
    val current = changed.terms.single { it.id == stem.id }
    return changed.replaceTerm(stem.id, current.copy(pendingBaseComposition =
        PendingBaseComposition(current.varnas.lastIndex - 1, current.varnas.takeLast(2), sutra))).copy(stage = DerivationStage.ANGAKARYA)
}

/** The sup is still the one that was added: no rule of 7.1.27–7.1.33 has replaced it (अनादेशे, 7.2.86). */
internal fun DerivationTerm.isUnreplacedPronounSup(): Boolean = establishedBySutras.none { it in pronounSupSubstitutes }
internal val pronounSupSubstitutes = setOf("7.1.27", "7.1.28", "7.1.29", "7.1.30", "7.1.31", "7.1.32", "7.1.33")

/** 7.1.27–7.1.33: [replacement] stands for the whole sup. The stem is no longer a pada (1.4.17) when its ending now begins with a vowel (1.4.18). */
internal fun DerivationState.replacePronounSup(replacement: String, sutra: String): DerivationState {
    val stem = terms[terms.lastIndex - 1]
    val varnas = replacement.toVarnas()
    val changed = replaceWholeAffix(terms.last().id, varnas, sutra, WholeAffixDesignationPolicy.Consume, upadesha = replacement)
    val current = changed.terms.last()
    return changed.replaceTerm(current.id, current.copy(establishedBySutras = current.establishedBySutras + sutra)).copy(
        samjnas = if (varnas.first() is Svara) changed.samjnas.filterNot { it.targetId == stem.id && it.samjna == Samjna.PADA }.toSet() else changed.samjnas,
        stage = DerivationStage.ANGAKARYA)
}

internal fun DerivationState.awaitsPronounSup(vararg sups: SupAffix): Boolean =
    personalPronounBeforeSup()?.second?.let { it.sourceSupAffix in sups && it.isUnreplacedPronounSup() } == true
