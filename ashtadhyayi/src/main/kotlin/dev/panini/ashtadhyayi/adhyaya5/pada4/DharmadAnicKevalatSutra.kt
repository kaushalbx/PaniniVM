package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.124 धर्मादनिच् केवलात्: धर्म after a single first member takes अनिच्. कल्याणधर्मा. */
object DharmadAnicKevalatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.124",
    text = "धर्मादनिच् केवलात्",
    hindiExplanation = "एक ही पूर्वपद के बाद धर्म से अनिच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540124,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size == 2 && context.uttaraPada.upadesha == "धर्म"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Vyanjana.NA)
}
