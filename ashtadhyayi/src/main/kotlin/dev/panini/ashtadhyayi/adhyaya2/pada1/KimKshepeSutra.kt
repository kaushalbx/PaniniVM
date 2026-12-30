package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.64 किं क्षेपे: किंराजा, who does not protect; no समासान्त by 5.4.70. */
object KimKshepeSutra : SamasaVidhiSutra("2.1.64", "किं क्षेपे",
    "निन्दा में किम् का सुबन्त के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "किम्" && SamasaSemanticRelation.CENSURE in context.semanticRelations
}
