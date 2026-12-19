package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.*

/** Where क्वसु stands directly after its doubled root with no इट् yet, for 7.2.67 and 7.2.68. */
internal fun DerivationState.kvasuAwaitingIt(): Int? {
    val index = terms.indexOfFirst { it.matchesAffix(KrtAffix.KVASU) }
    if (index <= 0 || terms.any { it.itProcessingPending } || allEffectiveTerms.any { it.id == "it-agama" }) return null
    if (terms[index - 1].kind != TermKind.DHATU || terms[index - 1].id == "abhyasa") return null
    return index.takeIf { "6.1.8" in appliedSutras }
}

internal fun DerivationState.insertKvasuIt(index: Int, sutra: String): DerivationState = copy(
    terms = terms.take(index) + DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
        itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = terms[index].id, mergeIntoAugmentTarget = false) + terms.drop(index),
    stage = maxOf(stage, DerivationStage.IT_PROCESSED))
