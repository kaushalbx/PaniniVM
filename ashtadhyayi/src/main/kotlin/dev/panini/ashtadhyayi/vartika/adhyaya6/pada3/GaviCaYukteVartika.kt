package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttika on 6.3.46: अष्टागव, the cart drawn by eight bulls. */
object GaviCaYukteVartika : SamasaVidhiSutra(
    "vartika:6.3.46:gavi-ca-yukte", "गवि च युक्ते",
    "जुते हुए के अर्थ में गो परे अष्टन् को आकार होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.DVIGU), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अष्टन्" && context.uttaraPada.upadesha in setOf("गो", "गव") && SamasaSemanticRelation.YOKED in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "अष्टा"))
}
