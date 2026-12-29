package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.188 अधेरुपरिस्थम्: अ॒धि॒द॒न्तः, a tooth over a tooth; but अ॒धि॒कर॑णम् (Kāśikā).
 */
object AdherUparisthamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.188",
    text = "अधेरुपरिस्थम्",
    hindiExplanation = "अधि से परे ऊपर स्थित वस्तु का नाम अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620188,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first == "अधि" && SamasaSense.UPARISTHA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.188: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
