package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.8 यावदवधारणे: यावदमत्रम्, as many as there are vessels; where यावत् sets no limit there is no compound. */
object YavadAvadharaneSutra : SamasaVidhiSutra("2.1.8", "यावदवधारणे",
    "इयत्ता बताने में यावत् का सुबन्त के साथ अव्ययीभाव समास होता है।", setOf(SamasaType.AVYAYIBHAVA)) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "यावत्" && SamasaSemanticRelation.LIMITATION in context.semanticRelations
}
