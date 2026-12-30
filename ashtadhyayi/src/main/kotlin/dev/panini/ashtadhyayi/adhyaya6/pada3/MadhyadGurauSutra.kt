package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 6.3.11 मध्याद् गुरौ: मध्येगुरुः; and by the vārttika अन्तेगुरुः. */
object MadhyadGurauSutra : SamasaAlukSutra("6.3.11", "मध्याद् गुरौ",
    "गुरु परे मध्य की सप्तमी का अलुक् होता है।", Vibhakti.SAPTAMI, types = setOf(SamasaType.TATPURUSA, SamasaType.BAHUVRIHI)) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = first.upadesha in setOf("मध्य", "अन्त") && second.upadesha == "गुरु"
}
