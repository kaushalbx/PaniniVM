package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/**
 * 6.3.18 शयवासवासिष्वकालात्: खेशयः or खशयः, ग्रामेवासः or ग्रामवासः; and by the vārttika अप्सुयोनिः.
 *
 * Vārttika: `ApoYoniyanmatushuVartika`.
 */
object ShayavasavasishvAkalatSutra : SamasaAlukSutra("6.3.18", "शयवासवासिष्वकालात्",
    "शय, वास और वासिन् परे कालवाची से भिन्न की सप्तमी का विकल्प से अलुक् होता है।", Vibhakti.SAPTAMI, vibhasha = true) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = second.upadesha in setOf("शय", "वास", "वासिन्") && first.isHaladanta() && SamasaSemanticRelation.TIME_REFERENCE !in context.semanticRelations
}
