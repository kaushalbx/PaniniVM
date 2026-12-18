package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.85 उपसर्गादध्वनः: अध्वन् after an upasarga takes अच्. प्राध्वः. */
object UpasargadAdhvanahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.85",
    text = "उपसर्गादध्वनः",
    hindiExplanation = "उपसर्ग के बाद अध्वन् से अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540085,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.uttaraPada.upadesha == "अध्वन्" &&
        Samjna.UPASARGA in context.purvaPada.samjnas

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        return formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
    }
}
