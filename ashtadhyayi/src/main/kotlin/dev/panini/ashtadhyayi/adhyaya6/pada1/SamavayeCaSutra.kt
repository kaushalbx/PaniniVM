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

/** 6.1.138 समवाये च: also when कृ means a gathering. */
object SamavayeCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.138",
    text = "समवाये च",
    hindiExplanation = "समवाय अर्थ में भी सम्, परि, उप से परे कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610138,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("सम्", "परि", "उप")
    override fun matches(context: DerivationState) = sutSite(context, upasargas, DerivationalEnvironment.SAMAVAYA) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, DerivationalEnvironment.SAMAVAYA)), sutra)
}
