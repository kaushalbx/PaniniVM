package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.2.26 दिङ्नामान्यन्तराले: दक्षिणपूर्वा, the quarter between south and east. */
object DinnamanyAntaraleSutra : SamasaVidhiSutra("2.2.26", "दिङ्नामान्यन्तराले",
    "दिशावाची शब्दों का बीच की दिशा के अर्थ में बहुव्रीहि होता है।", setOf(SamasaType.BAHUVRIHI)) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.BETWEEN_QUARTERS in context.semanticRelations
}
