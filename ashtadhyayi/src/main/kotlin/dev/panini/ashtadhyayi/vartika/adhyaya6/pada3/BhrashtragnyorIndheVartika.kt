package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: भ्राष्ट्रमिन्ध, अग्निमिन्ध. */
object BhrashtragnyorIndheVartika : SamasaVidhiSutra(
    "vartika:6.3.70:bhrashtragnyor-indhe", "भ्राष्ट्राग्न्योरिन्धे मुम् वक्तव्यः",
    "इन्ध परे भ्राष्ट्र और अग्नि को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("भ्राष्ट्र", "अग्नि") && context.uttaraPada.upadesha == "इन्ध"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
