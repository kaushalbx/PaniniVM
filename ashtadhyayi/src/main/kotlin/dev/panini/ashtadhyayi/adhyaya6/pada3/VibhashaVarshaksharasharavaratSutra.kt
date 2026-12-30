package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.16 विभाषा वर्षक्षरशरवरात्: वर्षेजः or वर्षजः. */
object VibhashaVarshaksharasharavaratSutra : SamasaAlukSutra("6.3.16", "विभाषा वर्षक्षरशरवरात्",
    "ज परे वर्ष, क्षर, शर और वर की सप्तमी का विकल्प से अलुक् होता है।", Vibhakti.SAPTAMI, vibhasha = true) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = second.upadesha == "ज" && first.upadesha in setOf("वर्ष", "क्षर", "शर", "वर")
}
