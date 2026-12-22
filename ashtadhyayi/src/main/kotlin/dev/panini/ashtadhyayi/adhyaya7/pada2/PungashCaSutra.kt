package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.51 पूङश्च: क्त्वा, क्त and क्तवतु after पूङ् take इट् optionally, and with it they are not kit (1.2.22): पूतः or पवितः, पूत्वा or पवित्वा
 * (Kāśikā). पूञ् has no such option.
 */
object PungashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.51",
    text = "पूङश्च",
    hindiExplanation = "पूङ् से परे क्त्वा और निष्ठा को विकल्प से इट् होता है: पूतः, पवितः; पूत्वा, पवित्वा।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720051,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private const val DECLINED = "7.2.51:na"

    override val hasAlternatives = true

    private fun index(context: DerivationState): Int? = context.terms.indices.firstOrNull { i -> i > 0 && context.terms[i - 1].sourceDhatuId == "01.1121" &&
        context.terms[i].matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA) && !context.terms[i].itProcessingPending &&
        DECLINED !in context.terms[i].establishedBySutras && context.allEffectiveTerms.none { it.id == "it-agama" } }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(index(state))
        val affix = state.terms[index]
        val it = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = affix.id, mergeIntoAugmentTarget = false)
        return listOf(DerivationChange(state.replaceTerm(affix.id, affix.copy(establishedBySutras = affix.establishedBySutras + DECLINED)), "7.2.51 is optional: no इट् (पूत)."),
            DerivationChange(state.copy(terms = state.terms.take(index) + it + state.terms.drop(index), stage = maxOf(state.stage, DerivationStage.IT_PROCESSED)), "7.2.51 gives ${affix.upadesha} इट् after पूङ् (पवित)."))
    }
}
