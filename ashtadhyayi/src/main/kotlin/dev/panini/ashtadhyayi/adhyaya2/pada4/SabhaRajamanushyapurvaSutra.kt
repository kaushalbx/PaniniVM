package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*

/** 2.4.23 सभा राजामनुष्यपूर्वा: ईश्वरसभम्, पिशाचसभम्; but राजसभा, for only the synonyms of राजन् are meant. */
object SabhaRajamanushyapurvaSutra : TatpurushaNapumsakaSutra("2.4.23", "सभा राजामनुष्यपूर्वा",
    "राजा के पर्याय या राक्षस आदि पहले हों तो सभा-अन्त तत्पुरुष नपुंसक होता है।") {
    private val firsts = setOf("इन", "ईश्वर", "नृप", "नृपति", "भूप", "पार्थिव", "रक्षस्", "राक्षस", "पिशाच")

    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "सभा" && context.purvaPada.upadesha in firsts
}
