package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.55 जॄव्रश्च्योः क्त्वि: क्त्वा takes इट् after जॄ, against 7.2.11, and after व्रश्च्, against the option of 7.2.44: जरित्वा, जरीत्वा, व्रश्चित्वा.
 */
object JrvrashchyohKtviSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.55",
    text = "जॄव्रश्च्योः क्त्वि",
    hindiExplanation = "जॄ और व्रश्च् से परे क्त्वा को इट् होता है: जरित्वा, जरीत्वा, व्रश्चित्वा।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720055,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    /** 7.2.35 and 7.2.44 leave these two to this rule. */
    fun governs(root: DerivationTerm, affix: DerivationTerm) = affix.matchesAffix(KrtAffix.KTVA) &&
        root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.derivationalSurface } in setOf("जॄ", "व्रश्च्", "व्रस्च्")

    private fun index(context: DerivationState): Int? = context.terms.zipWithNext().indexOfFirst { (root, affix) -> root.kind == TermKind.DHATU && governs(root, affix) }
        .takeIf { it >= 0 && sutra !in context.appliedSutras }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(index(context)) + 1
        val it = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = context.terms[at].id, mergeIntoAugmentTarget = false)
        return DerivationChange(context.copy(terms = context.terms.take(at) + it + context.terms.drop(at), stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)),
            "7.2.55 gives क्त्वा the augment इट्.")
    }
}
