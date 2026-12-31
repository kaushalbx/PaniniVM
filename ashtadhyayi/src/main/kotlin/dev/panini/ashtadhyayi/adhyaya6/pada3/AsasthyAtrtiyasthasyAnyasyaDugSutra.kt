package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Vibhakti
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 6.3.99: अषष्ठ्यतृतीयास्थस्यान्यस्य दुग्... (compound-member portion).
 *
 * Vārttikas: `DugAvisheshenaKarakeVartika`, `DugCheVartika`.
 */
object AsasthyAtrtiyasthasyAnyasyaDugSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.99",
    text = "अषष्ठ्यतृतीयास्थस्यान्यस्य दुगाशीराशास्थास्थितोत्सुकोतिकारकरागच्छेषु",
    hindiExplanation = "षष्ठी और तृतीया से भिन्न अन्य को पठित उत्तरपदों से पहले दुक् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630099,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    private val words = setOf("आशिस्", "आशा", "आस्था", "आस्थित", "उत्सुक", "ऊति", "कारक", "राग")
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "अन्य" &&
        context.purvaPada.vibhakti !in setOf(Vibhakti.SASTHI, Vibhakti.TRTIYA) &&
        context.uttaraPada.upadesha in words
    override fun apply(context: SamasaRuleContext) = substitution(context, "अन्यद्", "6.3.99")
}
