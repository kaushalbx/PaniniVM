package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.replaceFirst
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.14 बन्धुनि बहुव्रीहौ: the same before बन्धु in a bahuvrīhi: कारीषगन्धीबन्धुः. */
object BandhuniBahuvrihauSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.1.14", text = "बन्धुनि बहुव्रीहौ",
    hindiExplanation = "बन्धु उत्तरपद हो तो बहुव्रीहि में ष्यङ् को सम्प्रसारण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610014,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.BAHUVRIHI && context.uttaraPada.upadesha == "बन्धु" && context.padas.size == 2 &&
        SamasaMorphologicalFeature.SHYANG in context.purvaPada.morphologicalFeatures && context.purvaPada.varnas.takeLast(2) == listOf(Vyanjana.YA, Svara.AA)

    /** The य् becomes इ and joins the आ after it (6.1.108); 6.3.139 makes it long. */
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, (context.purvaPada.varnas.dropLast(2) + Svara.II).toDevanagari(), "6.1.14")
}
