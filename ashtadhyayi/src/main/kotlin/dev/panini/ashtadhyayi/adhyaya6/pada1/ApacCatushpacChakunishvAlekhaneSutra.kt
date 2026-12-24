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
 * 6.1.142 अपाच्चतुष्पाच्छकुनिष्वालेखने: after अप, कॄ takes सुट् when a four-footed animal or a bird scrapes the ground: अपस्किरते वृषभो हृष्टः.
 */
object ApacCatushpacChakunishvAlekhaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.142",
    text = "अपाच्चतुष्पाच्छकुनिष्वालेखने",
    hindiExplanation = "जब कोई चौपाया या पक्षी कुरेदता हो, तब अप से परे कॄ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610142,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = sutSite(context, number) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, number)), sutra)
}
