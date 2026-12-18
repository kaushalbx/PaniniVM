package dev.panini.ashtadhyayi.adhyaya8.pada4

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
 * 8.4.4 वनं पुरगामिश्रकासिध्रकाशारिकाकोटराग्रेभ्यः: in a name, the न् of वन after पुरगा, मिश्रका, सिध्रका, शारिका,
 * कोटरा, अग्रे becomes ण्: पुरगावणम्, मिश्रकावणम्, सिध्रकावणम्, शारिकावणम्, कोटरावणम्, अग्रेवणम्. The long vowels
 * (6.3.117) are given with the member.
 */
object VanamPuragaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.4",
    text = "वनं पुरगामिश्रकासिध्रकाशारिकाकोटराग्रेभ्यः",
    hindiExplanation = "संज्ञा में पुरगा, मिश्रका, सिध्रका, शारिका, कोटरा, अग्रे से परे वन के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840004,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val members = setOf("पुरगा", "मिश्रका", "सिध्रका", "शारिका", "कोटरा", "अग्रे")
    private fun target(state: DerivationState) =
        if (DerivationalEnvironment.SAMJNA !in state.context.environments) null else vanaBoundary(state) { it.upadesha in members }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "in a name")
}
