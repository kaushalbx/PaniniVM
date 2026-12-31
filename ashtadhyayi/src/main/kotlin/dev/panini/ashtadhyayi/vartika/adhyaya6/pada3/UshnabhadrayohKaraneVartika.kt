package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: उष्णंकरण, भद्रंकरण. */
object UshnabhadrayohKaraneVartika : SamasaVidhiSutra(
    "vartika:6.3.70:ushnabhadrayoh-karane", "उष्णभद्रयोः करणे मुम् वक्तव्यः",
    "करण परे उष्ण और भद्र को मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("उष्ण", "भद्र") && context.uttaraPada.upadesha == "करण"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
