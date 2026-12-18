package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.141 हिंसायां प्रतेश्च: after उप or प्रति, कॄ takes सुट् when it means hurting: उपस्कीर्णम्, प्रतिस्कीर्णम्.
 */
object HimsayamPratesCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.141",
    text = "हिंसायां प्रतेश्च",
    hindiExplanation = "हिंसा के अर्थ में उप और प्रति से परे कॄ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610141,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("उप", "प्रति")
    private val sense = DerivationalEnvironment.HIMSA
    override fun matches(context: DerivationState) = sutSite(context, upasargas, sense, kirati) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, sense, kirati)), sutra)
}
