package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.KARTRSTHA_KARMAN

/** 1.3.37 कर्तृस्थे चाशरीरे कर्मणि: क्रोधं विनयते; गडुं विनयति, a part of the body. */
object KartrstheCasharireKarmaniSutra : PadaSutra("1.3.37", "कर्तृस्थे चाशरीरे कर्मणि",
    "कर्ता में स्थित, शरीर से भिन्न कर्म होने पर नी से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1049", "01.9902") && c.says(KARTRSTHA_KARMAN) }
}
