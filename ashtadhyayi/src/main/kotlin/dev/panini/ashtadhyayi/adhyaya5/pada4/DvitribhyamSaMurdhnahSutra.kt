package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.115 द्वित्रिभ्यां ष मूर्ध्नः: मूर्धन् after द्वि or त्रि takes ष. द्विमूर्धः, त्रिमूर्धः. */
object DvitribhyamSaMurdhnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.115",
    text = "द्वित्रिभ्यां ष मूर्ध्नः",
    hindiExplanation = "द्वि और त्रि के बाद मूर्धन् से ष समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540115,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("द्वि", "त्रि") &&
        context.uttaraPada.upadesha in setOf("मूर्धन्", "मूर्धन")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.MA, Svara.UU, Vyanjana.RA, Vyanjana.DHA, Svara.A))
}
