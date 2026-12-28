package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.98 प्रत्ययोत्तरपदयोश्च: त्वदीय, मदीय, where one person is meant. A later member of a compound (त्वत्पुत्र) is not reached here. */
object PratyayottarapadayoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.98", text = "प्रत्ययोत्तरपदयोश्च",
    hindiExplanation = "प्रत्यय और उत्तरपद परे एक के वाचक युष्मद्, अस्मद् के मपर्यन्त को त्व, म आदेश होते हैं।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720098,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val adesha = mapOf("युष्मद्" to "त्वद्", "अस्मद्" to "मद्")

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.stem.surface in adesha && it.affix.upadesha !in setOf("खञ्", "अण्") && state.says(DerivationalEnvironment.EKAVACANA_ARTHA) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, adesha.getValue(at.stem.surface).toVarnas(), emptyMap(), sutra), "7.2.98 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
