package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.9 सुप् प्रतिना मात्रार्थे: शाकप्रति, a little of the greens. */
object SupPratinaMatrartheSutra : SamasaVidhiSutra("2.1.9", "सुप् प्रतिना मात्रार्थे",
    "थोड़े के अर्थ वाले प्रति के साथ सुबन्त का अव्ययीभाव समास होता है।", setOf(SamasaType.AVYAYIBHAVA)) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "प्रति" && SamasaSemanticRelation.SMALL_QUANTITY in context.semanticRelations
}
