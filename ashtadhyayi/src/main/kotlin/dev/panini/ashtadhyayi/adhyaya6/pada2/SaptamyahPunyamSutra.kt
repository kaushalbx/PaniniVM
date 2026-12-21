package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.152 सप्तम्याः पुण्यम्: वे॒द॒पु॒ण्यम्; but वे॒दपु॑ण्यम् with the third case (Kāśikā).
 */
object SaptamyahPunyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.152",
    text = "सप्तम्याः पुण्यम्",
    hindiExplanation = "सप्तम्यन्त के बाद पुण्य अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620152,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "SAPTAMI" && s.second == "पुण्य"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.152: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
