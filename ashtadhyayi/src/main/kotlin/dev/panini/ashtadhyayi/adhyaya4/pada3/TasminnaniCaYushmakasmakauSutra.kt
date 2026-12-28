package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.3.2 तस्मिन्नणि च युष्माकास्माकौ: यौष्माकीण, आस्माकीन, यौष्माक, आस्माक; not before छ (युष्मदीय). */
object TasminnaniCaYushmakasmakauSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.3.2", text = "तस्मिन्नणि च युष्माकास्माकौ",
    hindiExplanation = "खञ् और अण् परे युष्मद्, अस्मद् को युष्माक, अस्माक आदेश होते हैं।",
    type = SutraType.NITYA, chapter = 4, pada = 3, optional = false, kramaValue = 430002,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("7.2.117"),
), DerivationSutra {
    private val adesha = mapOf("युष्मद्" to "युष्माक", "अस्मद्" to "अस्माक")

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("खञ्", "अण्") && it.stem.surface in adesha }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, adesha.getValue(at.stem.surface).toVarnas(), emptyMap(), sutra), "4.3.2 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
