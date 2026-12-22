package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.75 किरश्च पञ्चभ्यः: कॄ, गॄ, दृङ्, धृङ् and प्रच्छ् take इट् before सन्: चिकरिषति, जिगरिषति, दिदरिषते, दिधरिषते, पिपृच्छिषति (Kāśikā).
 */
object KirashCaPancabhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.75",
    text = "किरश्च पञ्चभ्यः",
    hindiExplanation = "कॄ, गॄ, दृङ्, धृङ् और प्रच्छ् से परे सन् को इट् आगम होता है: चिकरिषति, पिपृच्छिषति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720075,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val roots = setOf("06.0145", "06.0146", "06.0147", "06.0148", "06.0149")

    private fun san(context: DerivationState): Int? = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        .takeIf { it > 0 && context.terms[it - 1].sourceDhatuId in roots && context.allEffectiveTerms.none { term -> term.id == "it-agama" || term.id == "it-agama-san" } }

    override fun matches(context: DerivationState) = san(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(san(context))
        val it = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = context.terms[index].id, mergeIntoAugmentTarget = false)
        return DerivationChange(context.copy(terms = context.terms.take(index) + it + context.terms.drop(index),
            stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)), "7.2.75 gives सन् इट् after ${context.terms[index - 1].surface}.")
    }
}
