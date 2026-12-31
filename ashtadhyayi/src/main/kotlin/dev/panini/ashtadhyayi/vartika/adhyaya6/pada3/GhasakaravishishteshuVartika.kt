package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.46: महाघास, the fodder of a great cow; महाकर, महाविशिष्ट. */
object GhasakaravishishteshuVartika : SamasaVidhiSutra(
    "vartika:6.3.46:ghasakaravishishteshu", "महदात्त्वे घासकरविशिष्टेषूपसंख्यानं पुंवद्वचनं च",
    "घास, कर, विशिष्ट परे महती को भी महा होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.linga == Linga.STRI && context.purvaPada.upadesha in setOf("महती", "महत्") && context.uttaraPada.upadesha in setOf("घास", "कर", "विशिष्ट")

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "महा"))
}
