package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttika on 6.3.137: श्वादन्त, श्वादंष्ट्र, श्वाकर्ण, श्वाकुन्द, श्वावराह, श्वापुच्छ, श्वापद. */
object ShunoDantadishuVartika : SamasaVidhiSutra(
    "vartika:6.3.137:shuno-danta", "शुनो दन्तदंष्ट्राकर्णकुन्दवराहपुच्छपदेषु",
    "दन्त आदि उत्तरपद परे श्वन् को दीर्घ होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.BAHUVRIHI, SamasaType.DVANDVA), priority = 60,
) {
    private val followers = setOf("दन्त", "दंष्ट्रा", "दंष्ट्र", "कर्ण", "कुन्द", "वराह", "पुच्छ", "पद")

    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "श्वन्" && context.uttaraPada.upadesha in followers &&
        // As a name शुनःपुच्छ keeps its case (vārttika on 6.3.21).
        !(context.uttaraPada.upadesha == "पुच्छ" && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations)

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "श्वा"))
}
