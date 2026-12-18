package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

private val vahana = "वाहन्".toVarnas()

/** 8.4.8 वाहनमाहितात्: वाहन after what is loaded on it: इक्षुवाहणम्, शरवाहणम्. */
object VahanamAhitatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.8",
    text = "वाहनमाहितात्",
    hindiExplanation = "आहित (लदी वस्तु) वाचक पूर्वपद से परे वाहन के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840008,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.AHITA) { _, right -> right.varnas.startsWithSounds(vahana) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "after what it carries")
}
