package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.replaceFirst
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.13 ष्यङः सम्प्रसारणं पुत्रपत्योस्तत्पुरुषे: a feminine in ष्यङ् has samprasāraṇa before पुत्र and पति in a tatpuruṣa: कारीषगन्धीपुत्रः. */
object ShyangahSamprasaranamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.1.13", text = "ष्यङः सम्प्रसारणं पुत्रपत्योस्तत्पुरुषे",
    hindiExplanation = "पुत्र और पति उत्तरपद हों तो तत्पुरुष में ष्यङ् को सम्प्रसारण होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610013,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.TATPURUSA && context.uttaraPada.upadesha in setOf("पुत्र", "पति") && context.padas.size == 2 &&
        SamasaMorphologicalFeature.SHYANG in context.purvaPada.morphologicalFeatures && context.purvaPada.varnas.takeLast(2) == listOf(Vyanjana.YA, Svara.AA)

    /** The य् becomes इ and joins the आ after it (6.1.108); 6.3.139 makes it long. */
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, (context.purvaPada.varnas.dropLast(2) + Svara.II).toDevanagari(), "6.1.13")
}
