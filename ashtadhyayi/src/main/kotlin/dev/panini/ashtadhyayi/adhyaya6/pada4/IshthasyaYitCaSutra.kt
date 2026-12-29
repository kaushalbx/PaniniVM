package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.159 इष्ठस्य यिट् च: भूयिष्ठ. */
object IshthasyaYitCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.159", text = "इष्ठस्य यिट् च",
    hindiExplanation = "बहु के बाद इष्ठन् को यिट् आगम और बहु को भू होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640159,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, blocks = setOf("6.4.158", "6.4.155", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.bhaJunction()?.takeIf { it.affix.upadesha == "इष्ठन्" && it.stem.surface == "बहु" }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        // The इ of इष्ठ goes by 6.4.158, and यिट् stands in its place.
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "भू".toVarnas(), emptyMap(), sutra)
            .replaceTermVarnaRange(at.affix.id, 0, 1, "यि".toVarnas(), mapOf(1 to 0), sutra), "6.4.159 gives इष्ठ the augment यिट् after भू.")
    }
}
