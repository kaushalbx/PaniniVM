package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.109 नदी बन्धुनि: गा॒र्गीब॑न्धुः; but ब्रह्म॑बन्धुः (Kāśikā).
 */
object NadiBandhuniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.109",
    text = "नदी बन्धुनि",
    hindiExplanation = "बहुव्रीहि में बन्धु से पहले नदीसंज्ञक पद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620109,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "बन्धु" && s.first.toVarnas().last() in setOf(Svara.II, Svara.UU)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.109: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
