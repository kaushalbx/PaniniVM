package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.45 क्तेनाहोरात्रावयवाः: पूर्वाह्णकृतम्, अपररात्रकृतम्. */
object KtenahoratravayavahSutra : SamasaVidhiSutra("2.1.45", "क्तेनाहोरात्रावयवाः",
    "दिन और रात के भागों के वाची सप्तम्यन्त का क्तान्त के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    private val parts = setOf("पूर्वाह्ण", "अपराह्ण", "मध्याह्न", "सायाह्न", "प्राह्ण", "पूर्वरात्र", "अपररात्र", "मध्यरात्र", "अर्धरात्र")

    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && context.purvaPada.upadesha in parts && context.uttaraPada.krtAffix == KrtAffix.KTA
}
