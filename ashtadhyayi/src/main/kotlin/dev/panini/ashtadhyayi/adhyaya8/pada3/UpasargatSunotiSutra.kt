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

/**
 * 8.3.65 उपसर्गात्सुनोतिसुवतिस्यतिस्तौतिस्तोभतिस्थासेनयसेधसिचसञ्जस्वञ्जाम् — after an upasarga ending in इण्,
 * the स् of these roots becomes ष्: अभि + सुनोति → अभिषुणोति, नि + सिञ्चति → निषिञ्चति, अभि + स्तौति → अभिष्टौति
 * (8.4.41). स्था's present तिष्ठति does not begin with स्, so अधितिष्ठति is unchanged. सेनय, the verb that
 * 3.1.25 makes of सेना, is known by its noun: अभिषेणयति, अभ्यषेणयत्.
 */
object UpasargatSunotiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.65",
    text = "उपसर्गात्सुनोतिसुवतिस्यतिस्तौतिस्तोभतिस्थासेनयसेधसिचसञ्जस्वञ्जाम्",
    hindiExplanation = "इण्-अन्त उपसर्ग से परे सु, सू, सो, स्तु, स्तुभ्, स्था, सेध्, सिच्, सञ्ज्, स्वञ्ज् के सकार को षकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830065,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    internal val roots = setOf("षुञ्", "षूङ्", "षू", "षो", "ष्टुञ्", "ष्टुभुँ", "ष्ठा", "षिधुँ", "षिधँ", "षिधूँ", "षिचँ", "षन्जँ", "ष्वन्जँ", "सेना")

    override fun matches(context: DerivationState) = context.rootInitialSaIndex(roots) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(context.rootInitialSaIndex(roots))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.65: the root's स् becomes ष् after an इण्-final upasarga.")
    }
}
