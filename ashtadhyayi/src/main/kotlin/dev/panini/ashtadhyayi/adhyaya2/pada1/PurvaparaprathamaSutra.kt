package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.58 पूर्वापरप्रथमचरमजघन्यसमानमध्यमध्यमवीराश्च: पूर्वपुरुषः, चरमपुरुषः, वीरपुरुषः. */
object PurvaparaprathamaSutra : SamasaVidhiSutra("2.1.58", "पूर्वापरप्रथमचरमजघन्यसमानमध्यमध्यमवीराश्च",
    "पूर्व, अपर, प्रथम आदि का समानाधिकरण सुबन्त के साथ तत्पुरुष होता है।", setOf(SamasaType.KARMADHARAYA), priority = 5) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("पूर्व", "अपर", "प्रथम", "चरम", "जघन्य", "समान", "मध्य", "मध्यम", "वीर")
}
