package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.61: भ्रकुंस, भ्रकुटि. */
object BhrukumsadinamAkaraVartika : SamasaVidhiSutra(
    "vartika:6.3.61:bhrukumsadinam-akarah", "भ्रुकुंसादीनामकारो भवतीति वक्तव्यम्",
    "कुंस और कुटि परे भ्रू के ऊ को अ होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA, SamasaType.BAHUVRIHI), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "भ्रू" && context.uttaraPada.upadesha in setOf("कुंस", "कुटि")

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "भ्र"))
}
