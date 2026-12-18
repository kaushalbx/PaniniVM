package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.31 हलश्चेजुपधात् — likewise after a consonant-initial root with an इच् penultimate: प्रकोपणम्/प्रकोपनम्. */
object HalashCejupadhatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.31",
    text = "हलश्चेजुपधात्",
    hindiExplanation = "हलादि इजुपध धातु से परे कृत् के न् को विकल्प से ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840031,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override val appliesByDefault = false
    override fun matches(context: DerivationState) =
        AtkupvangnumvyavayePiSutra.eligible(context) && AtkupvangnumvyavayePiSutra.krtVibhasha(context) == number
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState) = listOf(AtkupvangnumvyavayePiSutra.retroflex(state, number),
        DerivationChange(state, "8.4.31 declined.", applied = false))
}
