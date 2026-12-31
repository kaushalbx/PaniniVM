package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: धेनुंभव्या. */
object DhenorBhavyayamVartika : SamasaVidhiSutra(
    "vartika:6.3.70:dhenor-bhavyayam", "धेनोर्भव्यायां मुम् वक्तव्यः",
    "भव्या परे धेनु को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "धेनु" && context.uttaraPada.upadesha == "भव्या"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
