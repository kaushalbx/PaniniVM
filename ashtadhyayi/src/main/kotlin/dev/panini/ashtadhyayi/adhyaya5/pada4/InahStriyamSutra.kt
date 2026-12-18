package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.SamasantaAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.152 इनः स्त्रियाम्: a feminine bahuvrīhi ending in इन् takes कप्. बहुदण्डिका शाला. */
object InahStriyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.152",
    text = "इनः स्त्रियाम्",
    hindiExplanation = "स्त्रीलिङ्ग में इन्-अन्त बहुव्रीहि से कप् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540152,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.outputLinga == Linga.STRI &&
        context.uttaraPada.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA)

    override fun apply(context: SamasaRuleContext) = formedWithAffix(context, SamasantaAffix.KAP)
}
