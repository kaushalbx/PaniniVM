package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.99: अन्यस्य कारकम् अन्यत्कारकम्. */
object DugAvisheshenaKarakeVartika : SamasaVidhiSutra(
    "vartika:6.3.99:duk-karake", "दुगागमोऽविशेषेण वक्तव्यः कारकच्छयोः",
    "कारक परे अन्य को सब विभक्तियों में दुक् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अन्य" && context.uttaraPada.upadesha == "कारक"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "अन्यद्"))
}
