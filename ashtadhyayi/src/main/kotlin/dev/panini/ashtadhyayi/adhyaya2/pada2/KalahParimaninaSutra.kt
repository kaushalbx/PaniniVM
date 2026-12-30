package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.2.5 कालाः परिमाणिना: मासजातः, born a month ago; द्व्यहजातः. */
object KalahParimaninaSutra : SamasaVidhiSutra("2.2.5", "कालाः परिमाणिना",
    "कालवाची शब्दों का उससे नापी जाने वाली वस्तु के वाची के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.PRATHAMA && context.uttaraPada.vibhakti == Vibhakti.SASTHI && SamasaSemanticRelation.MEASURE_DIMENSION in context.semanticRelations
}
