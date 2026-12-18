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

/**
 * 5.4.145 अग्रान्तशुद्धशुभ्रवृषवराहेभ्यश्च: दन्त after a word ending in अग्र, or शुद्ध, शुभ्र, वृष, वराह,
 * optionally becomes दतृ. शुद्धदन् / शुद्धदन्तः.
 */
object AgrantasuddhasubhravrsavarahebhyasCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.145",
    text = "अग्रान्तशुद्धशुभ्रवृषवराहेभ्यश्च",
    hindiExplanation = "अग्र-अन्त शब्द, शुद्ध, शुभ्र, वृष, वराह के बाद दन्त को दतृ विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540145,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        (context.purvaPada.varnas.takeLast(4) == listOf(Svara.A, Vyanjana.GA, Vyanjana.RA, Svara.A) || context.purvaPada.upadesha in setOf("शुद्ध", "शुभ्र", "वृष", "वराह")) &&
        context.uttaraPada.upadesha == "दन्त"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.DA, Svara.A, Vyanjana.TA))
}
