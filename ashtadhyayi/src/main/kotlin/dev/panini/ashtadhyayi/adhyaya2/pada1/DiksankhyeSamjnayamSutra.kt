package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import dev.panini.sankhya.SankhyaResolver

/** 2.1.50 दिक्संख्ये संज्ञायाम्: पूर्वेषुकामशमी, सप्तर्षयः, only as a name. */
object DiksankhyeSamjnayamSutra : SamasaVidhiSutra("2.1.50", "दिक्संख्ये संज्ञायाम्",
    "संज्ञा में दिशावाची और संख्यावाची शब्दों का समानाधिकरण सुबन्त के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA)) {
    private val quarters = setOf("पूर्व", "अपर", "दक्षिण", "उत्तर", "पश्चिम")

    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.PRATHAMA && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations && (context.purvaPada.upadesha in quarters || SankhyaResolver.isSankhya(context.purvaPada.upadesha, context.purvaPada.samjnas))
}
