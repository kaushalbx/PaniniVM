package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.78 ब्रह्महस्तिभ्यां वर्चसः: वर्चस् after ब्रह्मन् or हस्तिन् takes अच्. ब्रह्मवर्चसम्, हस्तिवर्चसम्.
 *
 * Vārttika: `PalyarajabhyamCaVartika`.
 */
object BrahmahastibhyamVarcasahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.78",
    text = "ब्रह्महस्तिभ्यां वर्चसः",
    hindiExplanation = "ब्रह्मन् और हस्तिन् के बाद वर्चस् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540078,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("ब्रह्म", "हस्तिन्") &&
        context.uttaraPada.upadesha == "वर्चस्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Svara.A)
}
