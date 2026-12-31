package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.119 उपसर्गाच्च: नासिका after an upasarga takes अच् and becomes नस. उन्नसः.
 *
 * Vārttika: `VerGrahVartika`.
 */
object UpasargacCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.119",
    text = "उपसर्गाच्च",
    hindiExplanation = "उपसर्ग के बाद नासिका को नस आदेश और अच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540119,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "नासिका" &&
        Samjna.UPASARGA in context.purvaPada.samjnas

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.NA, Svara.A, Vyanjana.SA, Svara.A))
}
