package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.2.11 पूरणगुणसुहितार्थसदव्ययतव्यसमानाधिकरणेन: छात्राणां पञ्चमः, फलानां तृप्तः, ब्राह्मणस्य कृत्वा are no compounds. A form in तव्य cannot be told here from one in तव्यत्, which may be compounded, and is let pass. */
object PuranagunaSutra : SamasaVidhiSutra("2.2.11", "पूरणगुणसुहितार्थसदव्ययतव्यसमानाधिकरणेन",
    "पूरण, गुण, तृप्ति-अर्थ वाले, शतृ-शानच्-अन्त, अव्यय और समानाधिकरण के साथ षष्ठी का समास नहीं होता।", setOf(SamasaType.TATPURUSA), nishedha = true) {
    private val sated = setOf("तृप्त", "सुहित", "आशित", "पूर्ण")
    private val sat = setOf(KrtAffix.SHATR, KrtAffix.SHANAC)
    private val avyaya = setOf(KrtAffix.KTVA, KrtAffix.TUMUN)

    override fun applies(context: SamasaRuleContext): Boolean {
        val second = context.uttaraPada
        return context.purvaPada.vibhakti == Vibhakti.SASTHI && (second.vibhakti == Vibhakti.SASTHI || second.upadesha in sated || second.krtAffix in sat || second.krtAffix in avyaya ||
            SamasaMorphologicalFeature.ORDINAL in second.morphologicalFeatures || SamasaMorphologicalFeature.QUALITY in second.morphologicalFeatures)
    }
}
