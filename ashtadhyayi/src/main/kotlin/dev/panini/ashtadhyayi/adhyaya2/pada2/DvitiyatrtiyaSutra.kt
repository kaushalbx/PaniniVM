package dev.panini.ashtadhyayi.adhyaya2.pada2

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.2.3 द्वितीयतृतीयचतुर्थतुर्याण्यन्यतरस्याम्: द्वितीयभिक्षा; or भिक्षाद्वितीयम् with the genitive first (2.2.8). */
object DvitiyatrtiyaSutra : SamasaVidhiSutra("2.2.3", "द्वितीयतृतीयचतुर्थतुर्याण्यन्यतरस्याम्",
    "द्वितीय, तृतीय, चतुर्थ और तुर्य का अवयवी के साथ विकल्प से तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA), vibhasha = true) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.PRATHAMA && context.uttaraPada.vibhakti == Vibhakti.SASTHI && context.purvaPada.upadesha in setOf("द्वितीय", "तृतीय", "चतुर्थ", "तुर्य", "तुरीय")
}
