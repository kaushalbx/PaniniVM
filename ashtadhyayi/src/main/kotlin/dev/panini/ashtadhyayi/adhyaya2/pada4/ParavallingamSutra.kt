package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/**
 * 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः: कुक्कुटमयूर्यौ, मयूरीकुक्कुटौ.
 *
 * Vārttika: `DvigupraptapannaPratishedhaVartika`.
 */
object ParavallingamSutra : SamasaVidhiSutra("2.4.26", "परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः",
    "द्वन्द्व और तत्पुरुष का लिङ्ग उत्तरपद का लिङ्ग होता है।", setOf(SamasaType.TATPURUSA, SamasaType.DVANDVA, SamasaType.KARMADHARAYA), priority = -10) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.linga != null &&
        // गतिसमासेषु प्रतिषेधः (vārttika): निष्कौशाम्बिः is of the one who has left.
        !dev.panini.ashtadhyayi.adhyaya1.pada2.EkavibhaktiCapurvanipateSutra.names(context)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, linga = context.uttaraPada.linga)
}
