package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga
import dev.panini.core.SamasaType

/** 2.4.28 हेमन्तशिशिरावहोरात्रे च छन्दसि: हेमन्तशिशिरौ, अहोरात्रे in the Veda. */
object HemantashishiravSutra : SamasaVidhiSutra("2.4.28", "हेमन्तशिशिरावहोरात्रे च छन्दसि",
    "वेद में हेमन्तशिशिरौ और अहोरात्रे का लिङ्ग पूर्वपद का होता है।", setOf(SamasaType.DVANDVA), priority = 10) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.VEDIC_REGISTER in context.semanticRelations && context.padas.joinToString(" ") { it.upadesha } in setOf("हेमन्त शिशिर", "अहन् रात्रि")

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = if (context.purvaPada.upadesha == "अहन्") Linga.NAPUMSAKA else Linga.PUMS)
}
