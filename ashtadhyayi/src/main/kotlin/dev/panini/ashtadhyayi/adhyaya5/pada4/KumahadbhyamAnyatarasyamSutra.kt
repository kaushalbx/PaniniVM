package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.105 कुमहद्भ्यामन्यतरस्याम्: ब्रह्मन् after कु or महत् optionally takes टच्. कुब्रह्मः / कुब्रह्मा. */
object KumahadbhyamAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.105",
    text = "कुमहद्भ्यामन्यतरस्याम्",
    hindiExplanation = "कु और महत् के बाद ब्रह्मन् से टच् समासान्त विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540105,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("कु", "महत्") &&
        context.uttaraPada.upadesha == "ब्रह्मन्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
