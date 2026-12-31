package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.56: पन्निष्क beside पादनिष्क. */
object NishkeCaVartika : SamasaVidhiSutra(
    "vartika:6.3.56:nishke-ca", "निष्के चेति वक्तव्यम्",
    "निष्क परे पाद को विकल्प से पद् होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), vibhasha = true, priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "पाद" && context.uttaraPada.upadesha == "निष्क"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "पद्"))
}
