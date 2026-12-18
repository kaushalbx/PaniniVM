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

/** 5.4.95 ग्रामकौटाभ्यां च तक्ष्णः: तक्षन् after ग्राम or कौट takes टच्. ग्रामतक्षः, कौटतक्षः. */
object GramakautabhyamCaTaksnahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.95",
    text = "ग्रामकौटाभ्यां च तक्ष्णः",
    hindiExplanation = "ग्राम और कौट के बाद तक्षन् से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540095,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("ग्राम", "कौट") &&
        context.uttaraPada.upadesha == "तक्षन्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
