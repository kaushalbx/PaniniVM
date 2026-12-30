package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.sankhya.SankhyaResolver

/** 2.1.20 नदीभिश्च: सप्तगङ्गम्, द्वियमुनम्, पञ्चनदम्. */
object NadibhishCaSutra : SamasaVidhiSutra("2.1.20", "नदीभिश्च",
    "संख्या का नदीवाची शब्दों के साथ समाहार में अव्ययीभाव समास होता है।", setOf(SamasaType.AVYAYIBHAVA)) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.RIVERS in context.semanticRelations && SankhyaResolver.isSankhya(context.purvaPada.upadesha, context.purvaPada.samjnas)
}
