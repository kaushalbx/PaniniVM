package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.44 संज्ञायाम्: अरण्येतिलकाः, वनेकिंशुकाः; the ending stays by 6.3.9. */
object SaptamiSamjnayamSutra : SamasaVidhiSutra("2.1.44", "संज्ञायाम्",
    "संज्ञा में सप्तम्यन्त का सुबन्त के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations
}
