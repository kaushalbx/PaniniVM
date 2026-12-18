package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Linga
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
 * 5.4.109 नपुंसकादन्यतरस्याम्: an avyayībhāva whose last member is a neuter in अन् optionally takes टच्. उपचर्मम्
 * / उपचर्म.
 */
object NapumsakadAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.109",
    text = "नपुंसकादन्यतरस्याम्",
    hindiExplanation = "अन्-अन्त नपुंसक उत्तरपद वाले अव्ययीभाव से टच् विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540109,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.AVYAYIBHAVA,
    samasaPriority = 20,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.linga == Linga.NAPUMSAKA &&
        context.uttaraPada.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA)

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
