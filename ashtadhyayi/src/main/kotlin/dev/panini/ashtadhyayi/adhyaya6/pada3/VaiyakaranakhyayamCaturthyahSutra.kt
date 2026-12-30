package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 6.3.7 वैयाकरणाख्यायां चतुर्थ्याः: आत्मनेपदम्, आत्मनेभाषा. */
object VaiyakaranakhyayamCaturthyahSutra : SamasaVidhiSutra("6.3.7", "वैयाकरणाख्यायां चतुर्थ्याः",
    "व्याकरण की संज्ञा में आत्मन् की चतुर्थी का अलुक् होता है।", setOf(SamasaType.TATPURUSA, SamasaType.ALUK_TATPURUSA), priority = 40) {
    /** Before पद and भाषा the word is the grammarians'. */
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha in setOf("आत्मन्", "आत्मने") && context.uttaraPada.upadesha in setOf("पद", "भाषा") &&
        (context.samasaType == SamasaType.ALUK_TATPURUSA || SamasaSemanticRelation.GRAMMARIANS_TERM in context.semanticRelations)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, keptCase = Vibhakti.CHATURTHI.takeIf { context.purvaPada.upadesha == "आत्मन्" })
}
