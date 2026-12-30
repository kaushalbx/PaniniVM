package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.86 बुधयुधनशजनेङ्प्रुद्रुस्रुभ्यो णेः: बोधयति पद्मम्, नाशयति दुःखम्, जनयति सुखम्, अध्यापयति. */
object BudhayudhanashajanenprudrusrubhyoNehSutra : GeneralPadaSutra("1.3.86", "बुधयुधनशजनेङ्प्रुद्रुस्रुभ्यो णेः",
    "ण्यन्त बुध्, युध्, नश्, जन्, इङ्, प्रु, द्रु और स्रु से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.causative("01.0994", "01.1016", "04.0068", "04.0069", "04.0091", "04.0044", "02.0041", "01.1111", "01.1095", "01.1090") }
}
