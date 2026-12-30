package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.62 वृन्दारकनागकुञ्जरैः पूज्यमानम्: गोवृन्दारकः, अश्वकुञ्जरः, of praise; with सुषीमो नागः there is none. */
object VrndarakanagakunjaraihSutra : SamasaVidhiSutra("2.1.62", "वृन्दारकनागकुञ्जरैः पूज्यमानम्",
    "पूज्यमानवाची का वृन्दारक, नाग और कुञ्जर के साथ तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA)) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha in setOf("वृन्दारक", "नाग", "कुञ्जर") && SamasaSemanticRelation.PRAISE in context.semanticRelations
}
