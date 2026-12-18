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

/** Dhut is a following-pada initial augment; its dh is not a new left padānta. */
object NashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.30",
    text = "नश्च",
    hindiExplanation = "पदान्त नकार के बाद सकार को विकल्प से धुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830030,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = dhutTarget(context, Vyanjana.NA, sutra) != null
    override fun apply(context: DerivationState) =
        introduceDhut(context, requireNotNull(dhutTarget(context, Vyanjana.NA, sutra)), sutra)
}
