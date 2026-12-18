package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.82 प्रतेरुरसः सप्तमीस्थात्: उरस् in the sense of the locative, after प्रति, takes अच्. प्रत्युरसम्. */
object PraterUrasahSaptamisthatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.82",
    text = "प्रतेरुरसः सप्तमीस्थात्",
    hindiExplanation = "प्रति के बाद सप्तमी-अर्थ वाले उरस् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540082,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha == "प्रति" &&
        context.uttaraPada.upadesha == "उरस्" &&
        context.uttaraPada.vibhakti == Vibhakti.SAPTAMI

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Svara.A)
}
