package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.174 ह्रस्वान्तेऽन्त्यात् पूर्वम्: अ॒यव॑कः, सु॒व्रीहि॑कः; but अ॒ज्ञ॒कः (Kāśikā).
 */
object HrasvanteAntyatPurvamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.174",
    text = "ह्रस्वान्तेऽन्त्यात् पूर्वम्",
    hindiExplanation = "कप् रहते, ह्रस्वान्त उत्तरपद में अन्तिम से पहले का स्वर उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620174,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first in setOf("अ", "अन्", "न", "नञ्", "सु") && SamasaSense.KAP in s.senses && s.secondVowels > 2 && s.second.toVarnas().filterIsInstance<Svara>().let { it[it.size - 2] } in setOf(Svara.A, Svara.I, Svara.U, Svara.R)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last - 2, sutra), "6.2.174: the vowel before the last one of the member is accented (${s.first} + ${s.second}).")
    }
}
