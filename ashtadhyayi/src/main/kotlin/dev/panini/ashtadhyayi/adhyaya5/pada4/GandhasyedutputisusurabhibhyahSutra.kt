package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.135 गन्धस्येदुत्पूतिसुसुरभिभ्यः: the final of गन्ध becomes इ after उद्, पूति, सु or सुरभि. सुगन्धिः,
 * सुरभिगन्धिः.
 */
object GandhasyedutputisusurabhibhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.135",
    text = "गन्धस्येदुत्पूतिसुसुरभिभ्यः",
    hindiExplanation = "उद्, पूति, सु, सुरभि के बाद गन्ध को इ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540135,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("उत्", "पूति", "सु", "सुरभि") &&
        context.uttaraPada.upadesha == "गन्ध"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.I)
}
