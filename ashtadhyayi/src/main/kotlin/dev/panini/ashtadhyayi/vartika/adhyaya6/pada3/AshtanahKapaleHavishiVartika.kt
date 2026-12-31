package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttika on 6.3.46: अष्टाकपाल, the offering on eight potsherds. */
object AshtanahKapaleHavishiVartika : SamasaVidhiSutra(
    "vartika:6.3.46:ashtanah-kapale", "अष्टनः कपाले हविष्युपसंख्यानम्",
    "हवि के विषय में कपाल परे अष्टन् को आकार होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.DVIGU), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अष्टन्" && context.uttaraPada.upadesha == "कपाल" && SamasaSemanticRelation.OBLATION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "अष्टा"))
}
