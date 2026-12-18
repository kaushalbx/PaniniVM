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

/** 6.1.76: पदान्ताद्वा. After a pada-final long vowel the तुक् is optional (लक्ष्मीच्छाया / लक्ष्मीछाया). */
object PadantadVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.76",
    text = "पदान्ताद्वा",
    hindiExplanation = "पदान्त दीर्घ स्वर के बाद छकार परे होने पर विकल्प से तुक् आगम होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610076,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.longVowelTukSites(padaFinal = true).isNotEmpty()
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val site = state.longVowelTukSites(padaFinal = true).first()
        return listOf(DerivationChange(state.insertTuk(site, sutra), "6.1.76 inserts तुक् after a pada-final long vowel before छ्."),
            DerivationChange(state, "6.1.76 declined.", applied = false))
    }
}
