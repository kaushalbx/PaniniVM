package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.117 अन्तर्बहिर्भ्यां च लोम्नः: लोमन् after अन्तर् or बहिस् takes अप्. अन्तर्लोमः, बहिर्लोमः. */
object AntarbahirbhyamCaLomnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.117",
    text = "अन्तर्बहिर्भ्यां च लोम्नः",
    hindiExplanation = "अन्तर् और बहिस् के बाद लोमन् से अप् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540117,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("अन्तर्", "बहिस्", "बहिर्") &&
        context.uttaraPada.upadesha == "लोमन्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
