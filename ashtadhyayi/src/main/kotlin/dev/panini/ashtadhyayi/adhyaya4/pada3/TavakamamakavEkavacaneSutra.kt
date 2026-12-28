package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.3.3 तवकममकावेकवचने: तावकीन, मामकीन, तावक, मामक, where one person is meant. */
object TavakamamakavEkavacaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.3.3", text = "तवकममकावेकवचने",
    hindiExplanation = "एक के वाचक युष्मद्, अस्मद् को खञ् और अण् परे तवक, ममक आदेश होते हैं।",
    type = SutraType.NITYA, chapter = 4, pada = 3, optional = false, kramaValue = 430003,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("4.3.2", "7.2.117"),
), DerivationSutra {
    private val adesha = mapOf("युष्मद्" to "तवक", "अस्मद्" to "ममक")

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("खञ्", "अण्") && it.stem.surface in adesha && state.says(DerivationalEnvironment.EKAVACANA_ARTHA) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, adesha.getValue(at.stem.surface).toVarnas(), emptyMap(), sutra), "4.3.3 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
