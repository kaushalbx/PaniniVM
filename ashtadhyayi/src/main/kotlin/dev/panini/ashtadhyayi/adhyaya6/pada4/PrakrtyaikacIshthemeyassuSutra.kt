package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.163 प्रकृत्यैकाच्: a stem of one vowel stays before them: प्रेमन्, from प्र + इमन्. */
object PrakrtyaikacIshthemeyassuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.163", text = "प्रकृत्यैकाच्",
    hindiExplanation = "एक अच् वाला भसंज्ञक इष्ठन्, इमनिच्, ईयसुन् परे प्रकृति से रहता है।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 4, optional = false, kramaValue = 640163,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144", "6.4.148", "6.4.155"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas && it.stem.svaraCount() == 1 && !state.forbidden(it, "6.4.148") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.forbid(at, "6.4.148", sutra).forbid(at, "6.4.144", sutra), "6.4.163 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
