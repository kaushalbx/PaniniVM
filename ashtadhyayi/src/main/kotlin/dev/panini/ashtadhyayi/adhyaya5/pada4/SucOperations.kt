package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.core.FrequencyAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.derivation.rawTerm
import dev.panini.shiksha.Samjna

/** The frequency sense of 5.4.17 (क्रियाभ्यावृत्तिगणन), which 5.4.18 and 5.4.19 continue by anuvṛtti. */
internal fun DerivationState.requestsFrequency(): Boolean {
    if (samjnas.any { it.samjna == Samjna.PURANA || it.samjna == Samjna.DHATU }) return false
    if (terms.any { it.kind == TermKind.DHATU }) return false
    val requested = samjnas.map { it.samjna }.toSet()
    return Samjna.KRTVASUC in requested || Samjna.SUC in requested
}

internal fun DerivationState.hasSuc(): Boolean = terms.any { it.upadesha == FrequencyAffix.SUC.upadesha }

/** Adds the raw सुच्; इत् processing, 8.2.66, 8.2.23 and 8.3.15 then complete द्विः, चतुः, सकृत्. */
internal fun DerivationState.withSuc(sutra: String): DerivationState {
    val suc = FrequencyAffix.SUC.rawTerm("taddhita_suc", sutra)
    return copy(terms = terms + suc, samjnas = samjnas + SamjnaAssignment(suc.id, Samjna.TADDHITA))
}
