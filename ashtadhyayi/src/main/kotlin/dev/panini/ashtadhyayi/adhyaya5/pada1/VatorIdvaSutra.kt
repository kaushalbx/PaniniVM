package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.1.23 वतोरिड्वा: the कन् of 5.1.22 may take इट् after a number in वतुँप्: तावतिक beside तावत्क. */
object VatorIdvaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.1.23", text = "वतोरिड्वा",
    hindiExplanation = "वतुबन्त संख्या के बाद कन् को इट् आगम विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 1, optional = true, kramaValue = 510023,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("1.4.17", "8.2.39"),
), DerivationSutra {
    private fun affix(state: DerivationState) = state.newTaddhita()?.takeIf { (stem, affix) -> stem.surface in setOf("यावत्", "तावत्", "एतावत्", "कियत्", "इयत्") &&
        affix.createdBySutra == "5.1.22" && affix.varnas == listOf(Vyanjana.KA, Svara.A) }?.second

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarnaRange(affix.id, 0, 1, listOf(Svara.I, Vyanjana.KA), mapOf(1 to 0), sutra), "5.1.23 gives कन् इट्.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "5.1.23 declined.", applied = false))
}
