package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.36 हन्तेर्जः: हन् is replaced by ज before हि: जहि. */
object HanterJahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.36",
    text = "हन्तेर्जः",
    hindiExplanation = "हि परे हन् धातु के स्थान पर ज आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640036,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (sutra in context.appliedSutras || root.upadesha !in setOf("हनँ", "हन्")) return false
        if (root.varnas != listOf(Vyanjana.HA, Svara.A, Vyanjana.NA)) return false
        return context.effectiveContext.rupa.lakara == Lakara.LOT &&
            context.terms.drop(context.terms.indexOf(root) + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas == hiVarnas
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(
            context.replaceTermVarnaRange(root.id, 0, root.varnas.size, listOf(Vyanjana.JA, Svara.A), emptyMap(), sutra),
            "6.4.36 substitutes ज for हन् before हि.")
    }
}
