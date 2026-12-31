package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.1.94: सीमन्त, the parting of the hair; any other limit is सीमान्त. */
object SimantahKesheshuVartika : SamasaVidhiSutra(
    "vartika:6.1.94:simantah-kesheshu", "सीमन्तः केशेषु",
    "केशों की माँग के अर्थ में सीमन् + अन्त में पररूप होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = SamasaSemanticRelation.BODY_PART in context.semanticRelations && context.purvaPada.upadesha == "सीमन्" && context.uttaraPada.upadesha == "अन्त"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "सीम्"))
}
