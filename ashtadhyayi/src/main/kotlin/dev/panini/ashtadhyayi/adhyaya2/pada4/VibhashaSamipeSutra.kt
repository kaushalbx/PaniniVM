package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.16 विभाषा समीपे: उपदशं दन्तोष्ठम् or उपदशा दन्तोष्ठाः. */
object VibhashaSamipeSutra : DvandvaEkavadSutra("2.4.16", "विभाषा समीपे",
    "गिनती के समीप कहने में द्वन्द्व विकल्प से एकवत् होता है।", vibhasha = true, priority = 41) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.NEARLY_COUNTED in context.semanticRelations
}
