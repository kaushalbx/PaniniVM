package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.147 ढे लोपोऽकद्र्वाः: before ढ the उ goes: कामण्डलेय, जाम्बेय; but काद्रवेय. */
object DheLopoAkadrvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.147", text = "ढे लोपोऽकद्र्वाः",
    hindiExplanation = "ढ परे उवर्णान्त का लोप होता है, कद्रू को छोड़कर।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640147,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.stem.varnas.lastOrNull() in setOf(Svara.U, Svara.UU) && it.affix.upadesha in setOf("ढक्", "ढञ्", "ढकञ्") && it.stem.upadesha != "कद्रू" }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.lastIndex, 1, sutra), "6.4.147 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
