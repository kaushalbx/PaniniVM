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

/** 6.1.137 सम्पर्युपेभ्यः करोतौ भूषणे: after सम्, परि, उप, कृ meaning to adorn takes सुट्: संस्करोति, परिष्करोति, उपस्करोति. */
object SamparyupebhyahKarotauBhushaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.137",
    text = "सम्पर्युपेभ्यः करोतौ भूषणे",
    hindiExplanation = "सम्, परि, उप से परे भूषण अर्थ में कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610137,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("सम्", "परि", "उप")
    override fun matches(context: DerivationState) = sutSite(context, upasargas, DerivationalEnvironment.BHUSHANA) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, DerivationalEnvironment.BHUSHANA)), sutra)
}
