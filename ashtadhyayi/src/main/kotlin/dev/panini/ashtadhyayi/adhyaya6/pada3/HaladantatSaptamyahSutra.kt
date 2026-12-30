package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.9 हलदन्तात् सप्तम्याः संज्ञायाम्: युधिष्ठिरः, त्वचिसारः, वनेकिंशुकाः; and गविष्ठिरः, for 8.3.95 names it. After another vowel it goes: भूमिपाशाः. */
object HaladantatSaptamyahSutra : SamasaAlukSutra("6.3.9", "हलदन्तात् सप्तम्याः संज्ञायाम्",
    "संज्ञा में हलन्त और अदन्त से परे सप्तमी का अलुक् होता है।", Vibhakti.SAPTAMI) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = SamasaSemanticRelation.PROPER_NAME in context.semanticRelations && SamasaSemanticRelation.EASTERN_DUE !in context.semanticRelations &&
        (first.isHaladanta() || first.upadesha == "गो" && second.upadesha == "स्थिर")

    /** 8.3.95 गवियुधिभ्यां स्थिरः gives the ष्. */
    override fun apply(context: SamasaRuleContext): SamasaRuleResult =
        formed(context, if (context.padas[1].upadesha == "स्थिर" && context.purvaPada.upadesha in setOf("गो", "युध्")) mapOf(1 to "ष्ठिर") else emptyMap(), keptCase = Vibhakti.SAPTAMI)
}
