package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 6.3.38 संज्ञापूरण्योश्च: दत्ताभार्यः, पञ्चमीभार्यः. */
object SamjnapuranyoshCaSutra : SamasaVidhiSutra("6.3.38", "संज्ञापूरण्योश्च",
    "नाम और पूरणी स्त्रीशब्द का पुंवद्भाव नहीं होता।", setOf(SamasaType.KARMADHARAYA, SamasaType.BAHUVRIHI), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.ORDINAL in context.purvaPada.morphologicalFeatures || SamasaSemanticRelation.PROPER_NAME in context.semanticRelations
}
