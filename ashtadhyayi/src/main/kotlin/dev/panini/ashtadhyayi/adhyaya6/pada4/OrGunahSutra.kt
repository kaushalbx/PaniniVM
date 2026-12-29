package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.146 ओर्गुणः: a भ stem in उ takes guṇa before a taddhita: औपगव, शङ्कव्य, पार्थव. */
object OrGunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.146", text = "ओर्गुणः",
    hindiExplanation = "उवर्णान्त भसंज्ञक को तद्धित परे गुण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640146,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.stem.varnas.lastOrNull() in setOf(Svara.U, Svara.UU) &&
        // 6.4.158: the भू put for बहु stays, भूयस्, भूयिष्ठ.
        !(it.stem.surface == "भू" && it.affix.upadesha in ishthemeyas) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(at.stem.id, at.stem.varnas.lastIndex, listOf(Svara.O), sutra), "6.4.146 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
