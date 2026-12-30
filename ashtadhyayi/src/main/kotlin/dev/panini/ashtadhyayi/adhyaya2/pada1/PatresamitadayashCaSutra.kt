package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.48 पात्रेसमितादयश्च: पात्रेसमिताः, गेहेशूरः, कूपमण्डूकः are ready-made. */
object PatresamitadayashCaSutra : SamasaVidhiSutra("2.1.48", "पात्रेसमितादयश्च",
    "निन्दा में पात्रेसमित आदि तत्पुरुष निपातित हैं।", setOf(SamasaType.TATPURUSA), priority = 30) {
    private val kept = setOf("पात्र समित", "पात्र बहुल", "मातृ पुरुष", "पितृ शूर", "गेह शूर", "गेह नर्दिन्", "गेह क्ष्वेडिन्", "गेह विजितिन्", "गेह व्याड", "गेह मेहिन्", "गेह दाहिन्", "गेह दृप्त", "गेह धृष्ट",
        "गर्भ तृप्त", "गोष्ठ शूर", "गोष्ठ विजितिन्", "गोष्ठ क्ष्वेडिन्", "गोष्ठ पटु", "गोष्ठ पण्डित", "गोष्ठ प्रगल्भ", "कर्ण टिट्टिभ", "कर्ण टिरिटिरा", "कर्ण चुरचुरा")
    private val lost = setOf("उदुम्बर मशक", "उदर क्रिमि", "कूप कच्छप", "कूप चूर्णक", "अवट कच्छप", "कूप मण्डूक", "कुम्भ मण्डूक", "उदपान मण्डूक", "नगर काक", "नगर वायस", "आखनिक बक")

    private fun words(context: SamasaRuleContext) = context.padas.joinToString(" ") { it.upadesha }

    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && words(context).let { it in kept || it in lost }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, keptCase = Vibhakti.SAPTAMI.takeIf { words(context) in kept })
}
