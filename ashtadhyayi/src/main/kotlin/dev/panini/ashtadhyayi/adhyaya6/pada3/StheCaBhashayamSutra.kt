package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 6.3.20 स्थे च भाषायाम्: समस्थः, पर्वतस्थः; in the Veda आखरेष्ठः. */
object StheCaBhashayamSutra : SamasaVidhiSutra("6.3.20", "स्थे च भाषायाम्",
    "लोक में स्थ परे सप्तमी का अलुक् नहीं होता।", setOf(SamasaType.TATPURUSA, SamasaType.UPAPADA_TATPURUSA), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && context.uttaraPada.upadesha == "स्थ" && SamasaSemanticRelation.VEDIC_REGISTER !in context.semanticRelations
}
