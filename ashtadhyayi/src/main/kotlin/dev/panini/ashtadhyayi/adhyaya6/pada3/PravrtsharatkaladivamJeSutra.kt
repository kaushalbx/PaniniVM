package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.15 प्रावृट्शरत्कालदिवां जे: प्रावृषिजः, शरदिजः, कालेजः, दिविजः. */
object PravrtsharatkaladivamJeSutra : SamasaAlukSutra("6.3.15", "प्रावृट्शरत्कालदिवां जे",
    "ज परे प्रावृष्, शरद्, काल और दिव् की सप्तमी का अलुक् होता है।", Vibhakti.SAPTAMI) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = second.upadesha == "ज" && first.upadesha in setOf("प्रावृष्", "शरद्", "काल", "दिव्")
}
