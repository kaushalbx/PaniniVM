package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.8 परस्य च: परस्मैपदम्, परस्मैभाषा. */
object ParasyaCaSutra : SamasaVidhiSutra("6.3.8", "परस्य च",
    "व्याकरण की संज्ञा में पर की चतुर्थी का अलुक् होता है।", setOf(SamasaType.TATPURUSA, SamasaType.ALUK_TATPURUSA), priority = 40) {
    /** Before पद and भाषा the word is the grammarians'. */
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("पर", "परस्मै") && context.uttaraPada.upadesha in setOf("पद", "भाषा") &&
        (context.samasaType == SamasaType.ALUK_TATPURUSA || SamasaSemanticRelation.GRAMMARIANS_TERM in context.semanticRelations)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, mapOf(0 to "परस्मै"))
}
