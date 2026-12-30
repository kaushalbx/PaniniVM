package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.69 वर्णो वर्णेन: कृष्णसारङ्गः, लोहितशबलः. */
object VarnoVarnenaSutra : SamasaVidhiSutra("2.1.69", "वर्णो वर्णेन",
    "रंगवाची का रंगवाची के साथ तत्पुरुष होता है।", setOf(SamasaType.KARMADHARAYA)) {
    private val colours = setOf("कृष्ण", "लोहित", "सारङ्ग", "शबल", "श्वेत", "शुक्ल", "नील", "पीत", "हरित", "रक्त", "कल्माष", "श्याम", "धवल", "कपिल", "बभ्रु", "अरुण", "एत")

    override fun applies(context: SamasaRuleContext) = context.padas.all { it.upadesha in colours }
}
