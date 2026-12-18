package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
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

/** 5.4.141 वयसि दन्तस्य दतृ: दन्त after a numeral or सु becomes दतृ when age is meant. द्विदन्, सुदन्. */
object VayasiDantasyaDatruSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.141",
    text = "वयसि दन्तस्य दतृ",
    hindiExplanation = "वयस् (आयु) अर्थ में संख्या और सु के बाद दन्त को दतृ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540141,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 50,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "दन्त" &&
        SamasaSemanticRelation.AGE_STAGE in context.semanticRelations &&
        (Samjna.SANKHYA in context.purvaPada.samjnas || context.purvaPada.upadesha == "सु")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.DA, Svara.A, Vyanjana.TA, Svara.R))
}
