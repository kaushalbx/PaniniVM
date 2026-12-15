package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.core.KrtAffix
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.56 उदितो वा: after an उदित् root, क्त्वा takes इट् optionally (Kāśikā: शमित्वा, शान्त्वा; दमित्वा, दान्त्वा).
 * The इट् branch comes first, as the default derivation keeps it (क्रमित्वा); the other gives क्रान्त्वा and, by
 * 6.4.18 क्रमश्च क्त्वि, क्रन्त्वा.
 */
object UditoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.56", text = "उदितो वा",
    hindiExplanation = "उदित् धातु से परे क्त्वा को विकल्प से इट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = false, kramaValue = 720056,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
    stage = dev.panini.sutra.SutraStage.IT_PROCESSING,
), DerivationSutra {
    // Both outcomes are prescribed; the aniṭ one marks the root aniṭ, so a later pass cannot reopen it.
    override val hasAlternatives = true

    override fun matches(context: DerivationState): Boolean = targetIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(targetIndex(state))
        val itAgama = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = state.terms[index].id,
            mergeIntoAugmentTarget = false)
        return listOf(
            DerivationChange(state.copy(terms = state.terms.take(index) + itAgama + state.terms.drop(index),
                stage = maxOf(state.stage, DerivationStage.IT_PROCESSED)), "7.2.56 inserts the optional इट् before क्त्वा."),
            DerivationChange(state.copy(terms = state.terms.mapIndexed { i, t ->
                if (i == index - 1) t.copy(itStatus = dev.panini.shiksha.ItStatus.ANIT) else t }),
                "7.2.56: क्त्वा stays aniṭ; the root is aniṭ here."),
        )
    }

    private fun targetIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        if (context.terms.any { it.kind == TermKind.DHATU && it.itStatus == dev.panini.shiksha.ItStatus.ANIT }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0 || rootIndex != context.terms.lastIndex - 1) return null
        val ending = context.terms.last()
        if (!ending.matchesAffix(KrtAffix.KTVA) || !uditRoot(context.terms[rootIndex])) return null
        return rootIndex + 1
    }
}
