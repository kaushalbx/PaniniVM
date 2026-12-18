package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.3.66 सदिरप्रतेः — likewise the स् of सद् (षदॢँ), except after प्रति: निषीदति, but प्रतिसीदति. */
object SadirAprateSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.66",
    text = "सदिरप्रतेः",
    hindiExplanation = "प्रति को छोड़कर इण्-अन्त उपसर्ग से परे सद् धातु के सकार को षकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("षदॢँ")
    override fun matches(context: DerivationState) = context.rootInitialSaIndex(roots, excluding = setOf("प्रति")) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(context.rootInitialSaIndex(roots, excluding = setOf("प्रति")))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.66: the स् of सद् becomes ष् after an upasarga other than प्रति.")
    }
}
