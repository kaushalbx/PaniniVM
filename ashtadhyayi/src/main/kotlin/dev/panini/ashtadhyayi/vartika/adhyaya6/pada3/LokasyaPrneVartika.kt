package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: लोकंपृण. */
object LokasyaPrneVartika : SamasaVidhiSutra(
    "vartika:6.3.70:lokasya-prne", "लोकस्य पृणे मुम् वक्तव्यः",
    "पृण परे लोक को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "लोक" && context.uttaraPada.upadesha == "पृण"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
