package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.136 अडभ्यासव्यवायेऽपि: the सुट् of 6.1.137–6.1.142 stands before the क् with अट् or the abhyāsa between too:
 * समस्करोत्, समस्कार्षीत्, संचस्कार, परिचस्कार.
 */
object AdabhyasavyavayepiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.136",
    text = "अडभ्यासव्यवायेऽपि",
    hindiExplanation = "अट् और अभ्यास के व्यवधान में भी ककार से पूर्व सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610136,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = sutSiteAcross(context) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSiteAcross(context)), sutra)
}
