package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.68: इच एकाचोऽम्प्रत्ययवच्च. */
object IcaEkacoAmPratyayavacCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.68",
    text = "इच एकाचोऽम्प्रत्ययवच्च",
    hindiExplanation = "खित् उत्तरपद से पहले इकन्त एकाच् पूर्वपद को अम् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630068,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaMorphologicalFeature.KHIT_DERIVED in context.uttaraPada.morphologicalFeatures &&
        SamasaMorphologicalFeature.MONOSYLLABIC in context.purvaPada.morphologicalFeatures &&
        context.purvaPada.varnas.lastOrNull() in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)
    override fun apply(context: SamasaRuleContext) = withMum(context, "6.3.68")
}
