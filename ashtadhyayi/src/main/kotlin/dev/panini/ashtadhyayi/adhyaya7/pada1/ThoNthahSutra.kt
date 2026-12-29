package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.87: न्थ् for the थ् of पथिन् and मथिन् before a सर्वनामस्थान: पन्थाः, मन्थानौ.
 */
object ThoNthahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.87",
    text = "थो न्थः",
    hindiExplanation = "सर्वनामस्थान परे पथिन् और मथिन् के थ् को न्थ् आदेश होता है: पन्थाः, मन्थानौ।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710087,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.68"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha in pathyadi && at(stem) >= 1 && stem.varnas[at(stem) - 1] != Vyanjana.NA && context.isStrongSup(sup)
    }

    private fun at(stem: DerivationTerm) = stem.varnas.lastIndexOf(Vyanjana.THA)

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.replaceTermVarna(stem.id, at(stem), listOf(Vyanjana.NA, Vyanjana.THA), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.87 puts न्थ् for the थ् of ${stem.upadesha}.")
    }
}
