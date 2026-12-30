package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*

/** 2.4.10 शूद्राणामनिरवसितानाम्: तक्षायस्कारम्, रजकतन्तुवायम्. */
object ShudranamAniravasitanamSutra : DvandvaEkavadSutra("2.4.10", "शूद्राणामनिरवसितानाम्",
    "पात्र से न निकाले गए शूद्रों का द्वन्द्व एकवत् होता है।") {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.CRAFTSMEN in context.semanticRelations
}
