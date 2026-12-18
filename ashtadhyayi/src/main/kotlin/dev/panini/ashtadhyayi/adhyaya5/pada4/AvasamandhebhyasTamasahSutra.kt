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

/** 5.4.79 अवसमन्धेभ्यस्तमसः: तमस् after अव, सम् or अन्ध takes अच्. अवतमसम्, सन्तमसम्, अन्धतमसम्. */
object AvasamandhebhyasTamasahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.79",
    text = "अवसमन्धेभ्यस्तमसः",
    hindiExplanation = "अव, सम्, अन्ध के बाद तमस् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540079,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("अव", "सम्", "अन्ध") &&
        context.uttaraPada.upadesha == "तमस्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Svara.A)
}
