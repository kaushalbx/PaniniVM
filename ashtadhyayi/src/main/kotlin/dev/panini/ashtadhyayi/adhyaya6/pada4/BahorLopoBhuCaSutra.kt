package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.158 बहोर्लोपो भू च बहोः: भूमन्: बहु becomes भू and the affix loses its first sound. */
object BahorLopoBhuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.158", text = "बहोर्लोपो भू च बहोः",
    hindiExplanation = "बहु के बाद इष्ठन् आदि के आदि का लोप और बहु को भू आदेश होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640158,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.155", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas && it.stem.surface == "बहु" }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "भू".toVarnas(), emptyMap(), sutra).deleteTermVarnas(at.affix.id, 0, 1, sutra), "6.4.158 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
