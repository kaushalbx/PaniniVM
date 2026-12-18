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
 * 6.1.140 किरतौ लवने: after उप, कॄ (किरति) takes सुट् when it means cutting: उपस्किरं मद्रका लुनन्ति.
 */
object KiratauLavaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.140",
    text = "किरतौ लवने",
    hindiExplanation = "काटने के अर्थ में उप से परे कॄ (किरति) धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610140,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("उप")
    private val sense = DerivationalEnvironment.LAVANA
    override fun matches(context: DerivationState) = sutSite(context, upasargas, sense, kirati) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, sense, kirati)), sutra)
}
