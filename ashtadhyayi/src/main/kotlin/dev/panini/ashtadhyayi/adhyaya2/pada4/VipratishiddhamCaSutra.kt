package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.13 विप्रतिषिद्धं चानधिकरणवाचि: शीतोष्णम् or शीतोष्णे. */
object VipratishiddhamCaSutra : DvandvaEkavadSutra("2.4.13", "विप्रतिषिद्धं चानधिकरणवाचि",
    "द्रव्य न कहने वाले परस्पर विरुद्ध शब्दों का द्वन्द्व विकल्प से एकवत् होता है।", vibhasha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.OPPOSITES in context.semanticRelations
}
