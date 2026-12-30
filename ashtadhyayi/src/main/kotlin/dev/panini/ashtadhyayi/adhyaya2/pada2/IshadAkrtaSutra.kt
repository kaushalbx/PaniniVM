package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.2.7 ईषदकृता: ईषत्कडारः, ईषत्पिङ्गलः. */
object IshadAkrtaSutra : SamasaVidhiSutra("2.2.7", "ईषदकृता",
    "ईषत् का कृदन्त से भिन्न गुणवाची के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "ईषत्" && context.uttaraPada.krtAffix == null && SamasaMorphologicalFeature.QUALITY in context.uttaraPada.morphologicalFeatures
}
