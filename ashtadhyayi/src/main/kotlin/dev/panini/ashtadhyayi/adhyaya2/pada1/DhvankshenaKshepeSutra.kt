package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.42 ध्वाङ्क्षेण क्षेपे: तीर्थध्वाङ्क्षः, तीर्थकाकः, one who does not stay. */
object DhvankshenaKshepeSutra : SamasaVidhiSutra("2.1.42", "ध्वाङ्क्षेण क्षेपे",
    "निन्दा में सप्तम्यन्त का कौए के वाची शब्दों के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && context.uttaraPada.upadesha in setOf("ध्वाङ्क्ष", "काक", "वायस") && SamasaSemanticRelation.CENSURE in context.semanticRelations
}
