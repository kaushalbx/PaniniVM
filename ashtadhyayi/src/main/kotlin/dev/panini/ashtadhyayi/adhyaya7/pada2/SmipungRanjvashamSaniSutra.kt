package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.74 स्मिपूङ्रञ्ज्वशां सनि: स्मि, पूङ्, ऋ, अञ्ज् and अश् take इट् before सन्, though स्मि is aniṭ and 7.2.12 would
 * keep it from पूङ् and ऋ: सिस्मयिषते, पिपविषते (Kāśikā). ऋ, अञ्ज् and अश् begin with a vowel and wait for 6.1.2 to double them.
 */
object SmipungRanjvashamSaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.74", text = "स्मिपूङ्रञ्ज्वशां सनि",
    hindiExplanation = "सन् परे होने पर स्मि, पूङ्, ऋ, अञ्ज् और अश् धातुओं को इट् का आगम होता है, जैसे पिपविषते।",
    type = SutraType.APAVADA, chapter = 7, pada = 2, optional = false, kramaValue = 720074,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    val roots = setOf("ष्मिङ्", "पूङ्", "ऋ", "अन्जूँ", "अशूँ")

    private fun sanIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        if (index <= 0 || context.terms[index].varnas.firstOrNull() != Vyanjana.SA) return null
        val dhatu = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val upadesha = dhatu.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
        return index.takeIf { upadesha in roots }
    }

    override fun matches(context: DerivationState) = sanIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(sanIndex(context))
        val target = context.terms[index]
        val itAgama = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = target.id, mergeIntoAugmentTarget = false)
        return DerivationChange(context.copy(terms = context.terms.take(index) + itAgama + context.terms.drop(index),
            stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)), "7.2.74 inserts इट् before सन्.")
    }
}
