package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vacana

/** 2.4.1 द्विगुरेकवचनम्: a द्विगु that means a group is one thing: पञ्चपूली, पञ्चगवम्. */
object DvigurEkavacanamSutra : SamasaVidhiSutra("2.4.1", "द्विगुरेकवचनम्",
    "समाहार द्विगु एकवचन होता है।", setOf(SamasaType.DVIGU)) {
    override fun applies(context: SamasaRuleContext) = true

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = formed(context, vacana = Vacana.EKAVACANA)
}
