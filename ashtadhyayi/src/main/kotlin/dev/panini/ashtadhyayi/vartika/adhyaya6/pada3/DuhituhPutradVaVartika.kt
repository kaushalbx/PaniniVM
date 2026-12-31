package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: सूतपुत्री beside सूतदुहिता. */
object DuhituhPutradVaVartika : SamasaVidhiSutra(
    "vartika:6.3.70:duhituh-putrat", "सूतोग्रराजभोजमेर्वित्येतेभ्य उत्तरस्य दुहितृशब्दस्य पुत्रडादेशो वा वक्तव्यः",
    "सूत, उग्र, राजन्, भोज, मेरु के बाद दुहितृ को विकल्प से पुत्री होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), vibhasha = true, priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("सूत", "उग्र", "राजन्", "भोज", "मेरु") && context.uttaraPada.upadesha == "दुहितृ"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(context.padas.lastIndex to "पुत्री"))
}
