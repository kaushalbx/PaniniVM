package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.175 बहोर्नञ्वदुत्तरपदभूम्नि: ब॒हु॒य॒वः, ब॒हु॒व्री॒हिः (Kāśikā). The sense is the speaker's to state.
 */
object BahorNanvadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.175",
    text = "बहोर्नञ्वदुत्तरपदभूम्नि",
    hindiExplanation = "बहुत होने के अर्थ में बहु के बाद वही स्वर होता है जो नञ् के बाद।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620175,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "बहु" && !(SamasaSense.AVAYAVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.175: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
