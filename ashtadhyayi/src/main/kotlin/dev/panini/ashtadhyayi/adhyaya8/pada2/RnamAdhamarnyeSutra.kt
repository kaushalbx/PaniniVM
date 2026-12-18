package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.DerivationalMeaning
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.60 ऋणमाधमर्ण्ये: ऋ gives ऋण (the त becomes न, ण by 8.4.1) when a debt is meant; otherwise ऋत.
 */
object RnamAdhamarnyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.60",
    text = "ऋणमाधमर्ण्ये",
    hindiExplanation = "कर्ज़ के अर्थ में ऋ धातु से निष्ठा का त न होकर ऋण बनता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820060,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.nisthaSite()
        ?.takeIf { site -> site.upadesha == "ऋ" && DerivationalEnvironment.ADHAMARNYA in context.context.environments }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.nisthaNatva(requireNotNull(site(context)), sutra),
        "8.2.60: the niṣṭhā त becomes न.",
    )
}
