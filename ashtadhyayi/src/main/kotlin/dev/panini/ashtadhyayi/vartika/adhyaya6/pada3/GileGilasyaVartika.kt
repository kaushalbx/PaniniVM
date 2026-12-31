package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: तिमिङ्गिल. */
object GileGilasyaVartika : SamasaVidhiSutra(
    "vartika:6.3.70:gile-gilasya", "गिलेऽगिलस्य मुम् वक्तव्यः",
    "गिल परे गिल से भिन्न पूर्वपद को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "गिल" && context.purvaPada.upadesha != "गिल"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
