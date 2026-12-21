package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.176 न गुणादयोऽवयवाः: ब॒हुगु॑णा रज्जुः; but ब॒हु॒गु॒णो ब्राह्मणः (Kāśikā). The sense is the speaker's to state.
 */
object NaGunadayovayavahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.176",
    text = "न गुणादयोऽवयवाः",
    hindiExplanation = "अवयव बताने वाले गुण आदि पर वह नियम नहीं लगता।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620176,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "बहु" && (SamasaSense.AVAYAVA in s.senses) && s.second in setOf("गुण", "अक्षर", "छन्दोमान", "सूक्त", "अध्याय")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.176: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
