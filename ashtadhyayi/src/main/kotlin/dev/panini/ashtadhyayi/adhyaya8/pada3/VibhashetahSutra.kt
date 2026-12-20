package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 8.3.79: विभाषेटः. */
object VibhashetahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.79", text = "विभाषेटः",
    hindiExplanation = "इण् से परे इट् के बाद लुङ् और लिट् के धकार को विकल्प से ढकार आदेश होता है: लुलुविढ्वे, लुलुविध्वे।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 3, optional = true, kramaValue = 830079,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (lit(context)) return sutra !in context.appliedSutras && (context.allEffectiveTerms + context.droppedTerms).any { it.upadesha == "इट्" } &&
            InahShidhvamLunglitamDhoAngatSutra.inantaBeforeDh(context)
        if (context.effectiveContext.rupa.lakara != Lakara.LUNG) return false
        if (context.allEffectiveTerms.none { it.id == "it-agama" }) return false
        val ending = context.terms.lastOrNull() ?: return false
        return ending.upadesha == "ध्वम्" && ending.varnas.firstOrNull() == Vyanjana.DHA &&
            context.droppedTerms.any { it.upadesha == "सिँच्" }
    }

    private fun lit(context: DerivationState) = context.effectiveContext.rupa.lakara == Lakara.LIT

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state),
        DerivationChange(state, "8.3.79 declined: the ध् stays.", applied = false))

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceTermVarna(ending.id, 0, listOf(Vyanjana.DDHA), sutra),
            "8.3.79 optionally substitutes ढ् for the LUNG ending's ध् after इट्.",
        )
    }
}
