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

/** 5.4.80 श्वसो वसीयःश्रेयसः: वसीयस् and श्रेयस् after श्वस् take अच्. श्वोवसीयसम्, श्वःश्रेयसम्. */
object SvasoVasiyahSreyasahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.80",
    text = "श्वसो वसीयःश्रेयसः",
    hindiExplanation = "श्वस् के बाद वसीयस् और श्रेयस् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540080,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha == "श्वस्" &&
        context.uttaraPada.upadesha in setOf("वसीयस्", "श्रेयस्")

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Svara.A)
}
