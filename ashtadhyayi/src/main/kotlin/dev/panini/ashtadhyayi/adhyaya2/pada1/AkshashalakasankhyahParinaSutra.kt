package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.10 अक्षशलाकासंख्याः परिणा: अक्षपरि, द्विपरि, of a throw gone wrong; the numerals go up to four. */
object AkshashalakasankhyahParinaSutra : SamasaVidhiSutra("2.1.10", "अक्षशलाकासंख्याः परिणा",
    "अक्ष, शलाका और संख्या का परि के साथ अव्ययीभाव समास होता है (जुए में)।", setOf(SamasaType.AVYAYIBHAVA)) {
    private val firsts = setOf("अक्ष", "शलाका", "एक", "द्वि", "त्रि", "चतुर्")

    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "परि" && context.purvaPada.upadesha in firsts
}
