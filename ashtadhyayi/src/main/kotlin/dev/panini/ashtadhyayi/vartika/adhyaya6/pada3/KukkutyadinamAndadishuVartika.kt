package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.42: कुक्कुटाण्ड, मृगपद, मृगक्षीर, काकशाव. */
object KukkutyadinamAndadishuVartika : SamasaVidhiSutra(
    "vartika:6.3.42:kukkutyadinam-andadishu", "कुक्कुट्यादीनामण्डादिषु पुंवद्भावो वक्तव्यः",
    "अण्ड आदि परे कुक्कुटी आदि को पुंवद्भाव होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.masculineCounterpart != null && context.purvaPada.upadesha in setOf("कुक्कुटी", "मृगी", "काकी") && context.uttaraPada.upadesha in setOf("अण्ड", "पद", "क्षीर", "शाव")

    override fun apply(context: SamasaRuleContext) = masculineStem(context, number)
}
