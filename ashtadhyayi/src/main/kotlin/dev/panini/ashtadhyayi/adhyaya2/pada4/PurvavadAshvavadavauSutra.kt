package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga
import dev.panini.core.SamasaType

/** 2.4.27 पूर्ववदश्ववडवौ: अश्ववडवौ. */
object PurvavadAshvavadavauSutra : SamasaVidhiSutra("2.4.27", "पूर्ववदश्ववडवौ",
    "अश्व और वडवा के द्वन्द्व का लिङ्ग पूर्वपद का होता है।", setOf(SamasaType.DVANDVA), priority = 10) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अश्व" && context.uttaraPada.upadesha == "वडवा"

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = Linga.PUMS)
}
