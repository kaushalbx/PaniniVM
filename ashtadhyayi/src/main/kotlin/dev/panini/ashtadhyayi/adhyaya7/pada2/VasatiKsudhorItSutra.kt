package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.DhatuGana
import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 7.2.52 वसतिक्षुधोरिट् (in 7.2.50's क्त्वानिष्ठयोः): the aniṭ वस् (bhvādi, निवासे) and क्षुध् take इट् before
 * क्त्वा and the niṣṭhā: उषितः, उषित्वा, क्षुधितः, क्षुधित्वा.
 */
object VasatiKsudhorItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.52", text = "वसतिक्षुधोरिट्",
    hindiExplanation = "वस् और क्षुध् धातु से क्त्वा और निष्ठा को इट् आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720052,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private fun affixIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0) return null
        val root = context.terms[rootIndex]
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        val gana = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.gana } ?: root.gana
        val eligible = (upadesha == "वसँ" && gana == DhatuGana.BHVADI) || upadesha == "क्षुधँ"
        if (!eligible) return null
        val affix = context.terms.getOrNull(rootIndex + 1) ?: return null
        return (rootIndex + 1).takeIf { affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA) }
    }

    override fun matches(context: DerivationState) = affixIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(affixIndex(context))
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA,
            upadesha = "इट्",
            createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = context.terms[index].id,
            mergeIntoAugmentTarget = false,
        )
        return DerivationChange(
            context.copy(
                terms = context.terms.take(index) + itAgama + context.terms.drop(index),
                stage = maxOf(context.stage, DerivationStage.IT_PROCESSED),
            ),
            "7.2.52 inserts इट् before क्त्वा or the niṣṭhā after वस् or क्षुध्.",
        )
    }
}
