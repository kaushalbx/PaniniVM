package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.17 घकालतनेषु कालनाम्नः: पूर्वाह्णेकाले or पूर्वाह्णकाले. पूर्वाह्णेतन of 4.3.24 and पूर्वाह्णेतराम् of 5.3.57 are made from the locative. */
object GhakalataneshuKalanamnahSutra : SamasaAlukSutra("6.3.17", "घकालतनेषु कालनाम्नः",
    "तर, तम, काल और तन परे कालवाची की सप्तमी का विकल्प से अलुक् होता है।", Vibhakti.SAPTAMI, vibhasha = true) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = second.upadesha == "काल" && first.isHaladanta() && first.upadesha in setOf("पूर्वाह्ण", "अपराह्ण", "मध्याह्न", "सायाह्न", "प्राह्ण")
}
