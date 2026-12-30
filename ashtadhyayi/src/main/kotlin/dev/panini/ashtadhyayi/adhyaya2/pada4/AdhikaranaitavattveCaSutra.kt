package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vacana

/** 2.4.15 अधिकरणैतावत्त्वे च: दश दन्तोष्ठाः, ten teeth and lips. */
object AdhikaranaitavattveCaSutra : SamasaVidhiSutra("2.4.15", "अधिकरणैतावत्त्वे च",
    "समास के अर्थ की गिनती कही जाए तो द्वन्द्व एकवत् नहीं होता।", setOf(SamasaType.DVANDVA), priority = 40, nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.COUNTED_MEMBERS in context.semanticRelations || SamasaSemanticRelation.NEARLY_COUNTED in context.semanticRelations

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, vacana = Vacana.BAHUVACANA)
}
