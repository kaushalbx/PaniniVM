package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.76 एकादिश्चैकस्य चादुक्: एकान्नविंशतिः, twenty less one. */
object EkadishCaikasyaCadukSutra : SamasaVidhiSutra("6.3.76", "एकादिश्चैकस्य चादुक्",
    "एक से परे नञ् ज्यों का त्यों रहता है और एक को आदुक् आगम होता है।", setOf(SamasaType.TATPURUSA, SamasaType.NAN_TATPURUSA), priority = 60) {
    override fun applies(context: SamasaRuleContext) = context.padas.size == 3 && context.purvaPada.upadesha == "एक" && context.padas[1].upadesha == "नञ्"

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, mapOf(0 to "एकाद्", 1 to "न"))
}
