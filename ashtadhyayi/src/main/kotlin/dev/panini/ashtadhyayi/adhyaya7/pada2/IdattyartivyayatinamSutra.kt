package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Lakara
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
 * 7.2.66 इडत्त्यर्तिव्ययतीनाम्. थल् always takes इट् after अद्, ऋ (अर्ति) and व्येञ्, which 7.2.61–7.2.63 would leave
 * aniṭ or optional: आरिथ, आदिथ, विव्ययिथ.
 */
object IdattyartivyayatinamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.66",
    text = "इडत्त्यर्तिव्ययतीनाम्",
    hindiExplanation = "अद्, ऋ और व्येञ् धातुओं से परे थल् को नित्य इट् का आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720066,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = targetIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(targetIndex(context))
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = context.terms[index].id, mergeIntoAugmentTarget = false,
        )
        return DerivationChange(context.copy(terms = context.terms.take(index) + itAgama + context.terms.drop(index),
            stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)), "7.2.66 inserts इट् before थल्.")
    }

    private val roots = setOf("अद्", "ऋ", "व्ये")

    private fun targetIndex(context: DerivationState): Int? {
        if (sutra in context.appliedSutras) return null
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return null
        if ((context.allEffectiveTerms + context.droppedTerms).any { it.upadesha == "इट्" }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0 || rootIndex != context.terms.lastIndex - 1) return null
        val ending = context.terms.last()
        if (ending.upadesha != "थल्" || ending.varnas.firstOrNull() != Vyanjana.THA || ending.itProcessingPending) return null
        val surface = context.terms[rootIndex].sourceDhatuId?.let { DhatuPatha.find(it)?.sourceSurface }
        return if (surface in roots) rootIndex + 1 else null
    }
}
