package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.110 निष्ठोपसर्गपूर्वमन्यतरस्याम्: प्र॒धौ॒तमु॑खः, प्रधौ॑तमुखः; but शुष्क॑मुखः (Kāśikā).
 */
object NishthopasargapurvamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.110",
    text = "निष्ठोपसर्गपूर्वमन्यतरस्याम्",
    hindiExplanation = "बहुव्रीहि में उपसर्गपूर्व निष्ठान्त पूर्वपद विकल्प से अन्तोदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620110,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && SamasaSense.NISHTHANTA_PURVA in s.senses && SamasaSvara.upasargas.any { s.first.startsWith(it) }

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.110: the first member is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.110 is optional.", applied = false))
}
