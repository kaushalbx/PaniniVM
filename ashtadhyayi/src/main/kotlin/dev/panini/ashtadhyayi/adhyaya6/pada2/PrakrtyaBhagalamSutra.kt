package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.137 प्रकृत्या भगालम्: कु॒म्भी॒भ॒गाल॑म्, कु॒म्भी॒क॒पाल॑म् (Kāśikā).
 */
object PrakrtyaBhagalamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.137",
    text = "प्रकृत्या भगालम्",
    hindiExplanation = "तत्पुरुष में भगालवाची उत्तरपद अपना स्वर रखता है; ये मध्योदात्त हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620137,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && !s.dvigu && s.second in setOf("भगाल", "कपाल", "नदाल")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi + 1, sutra), "6.2.137: the second member keeps its accent (${s.first} + ${s.second}).")
    }
}
