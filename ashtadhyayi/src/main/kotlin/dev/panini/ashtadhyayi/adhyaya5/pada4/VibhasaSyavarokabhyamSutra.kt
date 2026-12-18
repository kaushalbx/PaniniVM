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

/** 5.4.144 विभाषा श्यावारोकाभ्याम्: दन्त after श्याव or अरोक optionally becomes दतृ. श्यावदन् / श्यावदन्तः. */
object VibhasaSyavarokabhyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.144",
    text = "विभाषा श्यावारोकाभ्याम्",
    hindiExplanation = "श्याव और अरोक के बाद दन्त को दतृ आदेश विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540144,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("श्याव", "अरोक") &&
        context.uttaraPada.upadesha == "दन्त"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.DA, Svara.A, Vyanjana.TA))
}
