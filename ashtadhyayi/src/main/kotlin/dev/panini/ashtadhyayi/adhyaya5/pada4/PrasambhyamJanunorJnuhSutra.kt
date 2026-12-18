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

/** 5.4.129 प्रसम्भ्यां जानुनोर्ज्ञुः: जानु after प्र or सम् becomes ज्ञु. प्रज्ञुः, संज्ञुः. */
object PrasambhyamJanunorJnuhSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.129",
    text = "प्रसम्भ्यां जानुनोर्ज्ञुः",
    hindiExplanation = "प्र और सम् के बाद जानु को ज्ञु आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540129,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("प्र", "सम्") &&
        context.uttaraPada.upadesha in setOf("जानु", "जानुन्")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.JA, Vyanjana.NYA, Svara.U))
}
