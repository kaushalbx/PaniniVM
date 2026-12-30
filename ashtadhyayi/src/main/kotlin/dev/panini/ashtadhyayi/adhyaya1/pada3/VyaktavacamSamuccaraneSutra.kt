package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.SAMUCCARANA

/** 1.3.48 व्यक्तवाचां समुच्चारणे: संप्रवदन्ते ब्राह्मणाः; संप्रवदन्ति कुक्कुटाः, who are not people. */
object VyaktavacamSamuccaraneSutra : PadaSutra("1.3.48", "व्यक्तवाचां समुच्चारणे",
    "मनुष्यों के साथ बोलने में वद् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1164") && c.says(SAMUCCARANA) }
}
