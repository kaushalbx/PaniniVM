package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.13 कुमति च: when the later member has a k-class sound, always ण्: वस्त्रयुगिणौ, खरयुगाणि, वस्त्रयुगेण. */
object KumatiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.13",
    text = "कुमति च",
    hindiExplanation = "कवर्गयुक्त उत्तरपद होने पर प्रातिपदिकान्त, नुम् और विभक्ति के नकार को नित्य णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840013,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = stemEndingNa(state)?.takeIf { (_, _, stem) -> !ekac(stem) && stem.any { it in kavarga } }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = stemEndingNatva(context, requireNotNull(site(context)), sutra, "after a later member with a k-class sound")
}
