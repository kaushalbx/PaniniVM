package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.8 क्षुद्रजन्तवः: दंशमशकम्, यूकालिक्षम्, of many; two are यूकालिक्षे. */
object KshudrajantavahSutra : DvandvaEkavadSutra("2.4.8", "क्षुद्रजन्तवः",
    "छोटे जन्तुओं का द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.SMALL_CREATURES in context.semanticRelations && SamasaSemanticRelation.MANY_OF_EACH in context.semanticRelations
}
