package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType

/** 2.1.46 तत्र: तत्रभुक्तम्, तत्रकृतम्. */
object TatraSutra : SamasaVidhiSutra("2.1.46", "तत्र",
    "तत्र का क्तान्त के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "तत्र" && context.uttaraPada.krtAffix == KrtAffix.KTA
}
