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

/** 6.1.75: दीर्घात्. तुक् before छ after a long vowel (म्लेच्छति); pada-final ones are 6.1.76's. */
object DirghatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.75",
    text = "दीर्घात्",
    hindiExplanation = "दीर्घ स्वर के बाद छकार परे होने पर तुक् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610075,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.longVowelTukSites(padaFinal = false).isNotEmpty()
    override fun apply(context: DerivationState) = DerivationChange(
        context.insertTuk(context.longVowelTukSites(padaFinal = false).first(), sutra),
        "6.1.75 inserts तुक् after a long vowel before छ्.")
}
