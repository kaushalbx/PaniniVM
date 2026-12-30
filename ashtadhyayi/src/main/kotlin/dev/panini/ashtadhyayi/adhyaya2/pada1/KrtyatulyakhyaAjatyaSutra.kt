package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType

/** 2.1.68 कृत्यतुल्याख्या अजात्या: भोज्योष्णम्, तुल्यश्वेतः, सदृशश्वेतः; with a word for a kind there is none (भोज्य ओदनः). */
object KrtyatulyakhyaAjatyaSutra : SamasaVidhiSutra("2.1.68", "कृत्यतुल्याख्या अजात्या",
    "कृत्यान्त और तुल्यवाची का जाति से भिन्न शब्द के साथ तत्पुरुष होता है।", setOf(SamasaType.KARMADHARAYA)) {
    private val krtyas = setOf(KrtAffix.YAT, KrtAffix.NYAT, KrtAffix.TAVYAT, KrtAffix.ANIYAR)

    override fun applies(context: SamasaRuleContext) = (context.purvaPada.krtAffix in krtyas || context.purvaPada.upadesha in setOf("तुल्य", "सदृश")) && SamasaMorphologicalFeature.JATI !in context.uttaraPada.morphologicalFeatures
}
