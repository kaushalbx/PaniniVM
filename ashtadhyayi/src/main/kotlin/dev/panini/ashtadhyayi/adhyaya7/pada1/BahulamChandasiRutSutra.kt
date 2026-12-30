package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.8 बहुलं छन्दसि: देवा अदुह्र, गन्धर्वाप्सरसो अदुह्र; and not always: अदुहत. */
object BahulamChandasiRutSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.8", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में झ के अत् को बहुल करके रुट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710008,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && VetterVibhashaSutra.at(context, "02.0004") != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.RA, Svara.A), sutra), "7.1.8 adds रुट् in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.8 declined.", applied = false))
}
