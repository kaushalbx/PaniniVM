package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vacana

/** 2.4.14 न दधिपयआदीनि: दधिपयसी, ब्रह्मप्रजापती, ऋक्सामे stay two. */
object NaDadhipayaadiniSutra : SamasaVidhiSutra("2.4.14", "न दधिपयआदीनि",
    "दधिपयसी आदि द्वन्द्व एकवत् नहीं होते।", setOf(SamasaType.DVANDVA), priority = 40, nishedha = true) {
    private val listed = setOf("दधि पयस्", "सर्पिस् मधु", "मधु सर्पिस्", "ब्रह्मन् प्रजापति", "शिव वैश्रवण", "स्कन्द विशाख", "परिव्राज् कौशिक", "प्रवर्ग्य उपसद्", "शुक्ल कृष्ण", "इध्म बर्हिस्", "दीक्षा तपस्", "श्रद्धा तपस्",
        "मेधा तपस्", "अध्ययन तपस्", "उलूखल मुसल", "आदि अवसान", "श्रद्धा मेधा", "ऋच् सामन्", "वाच् मनस्")

    override fun applies(context: SamasaRuleContext) = context.padas.joinToString(" ") { it.upadesha } in listed

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, if (context.uttaraPada.upadesha == "बर्हिस्") mapOf(0 to "इध्मा") else emptyMap(), vacana = Vacana.DVIVACANA)
}
