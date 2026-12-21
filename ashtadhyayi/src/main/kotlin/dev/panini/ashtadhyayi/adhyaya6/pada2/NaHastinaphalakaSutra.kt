package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.101 न हास्तिनफलकमार्देयाः: हा॒स्ति॒न॒पु॒रम्, फ॒ल॒क॒पु॒रम् (Kāśikā).
 */
object NaHastinaphalakaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.101",
    text = "न हास्तिनफलकमार्देयाः",
    hindiExplanation = "हास्तिन, फलक और मार्देय पर वह नियम नहीं लगता।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620101,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पुर" && s.first in setOf("हास्तिन", "फलक", "मार्देय")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.101: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
