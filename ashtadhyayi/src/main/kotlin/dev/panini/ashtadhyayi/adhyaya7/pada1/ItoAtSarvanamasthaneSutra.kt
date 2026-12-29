package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.86: अ for the इ of पथिन्, मथिन् and ऋभुक्षिन् before a सर्वनामस्थान: पन्थानौ, ऋभुक्षाणः.
 */
object ItoAtSarvanamasthaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.86",
    text = "इतोऽत्सर्वनामस्थाने",
    hindiExplanation = "सर्वनामस्थान परे पथिन्, मथिन् और ऋभुक्षिन् के इकार को अकार आदेश होता है: पन्थानौ।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710086,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.68", "6.4.8", "6.4.13"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha in pathyadi && stem.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA) && context.isStrongSup(sup)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex - 1, listOf(Svara.A), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.86 puts अ for the इ of ${stem.upadesha} before a सर्वनामस्थान.")
    }
}
