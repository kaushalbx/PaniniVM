package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: अनभ्याशमित्य. */
object ItyeNabhyashasyaVartika : SamasaVidhiSutra(
    "vartika:6.3.70:itye-nabhyashasya", "इत्येऽनभ्याशस्य मुम् वक्तव्यः",
    "इत्य परे अनभ्याश को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अनभ्याश" && context.uttaraPada.upadesha == "इत्य"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
