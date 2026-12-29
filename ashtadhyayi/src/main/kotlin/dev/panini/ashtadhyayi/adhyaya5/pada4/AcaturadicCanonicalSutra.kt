package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/**
 * 5.4.77
 * अचतुरविचतुरसुचतुरस्त्रीपुंसधेन्वनडुहर्क्सामवाङ्मनसाक्षिभ्रुवदारगवोर्वष्ठीवपदष्ठीवनक्तंदिवरत्रिंदिवाहर्दिवसरजसनिःश्रेयसपुरुषायुषद्व्यायुषत्र्यायुषर्ग्यजुषजातोक्षमहोक्षवृद्धोक्षोपशुनगोष्ठश्वाः:
 * the listed words are given ready-made with अच्; only the चतुर् and दिव pairs below are modelled. अचतुरः,
 * नक्तंदिवम्.
 */
object AcaturadicCanonicalSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.77",
    text = "अचतुरविचतुरसुचतुरस्त्रीपुंसधेन्वनडुहर्क्सामवाङ्मनसाक्षिभ्रुवदारगवोर्वष्ठीवपदष्ठीवनक्तंदिवरत्रिंदिवाहर्दिवसरजसनिःश्रेयसपुरुषायुषद्व्यायुषत्र्यायुषर्ग्यजुषजातोक्षमहोक्षवृद्धोक्षोपशुनगोष्ठश्वाः",
    hindiExplanation = "अचतुर, विचतुर, सुचतुर आदि शब्द अच् समासान्त के साथ निपातित हैं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540077,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 60,
), SamasaSutra, UniversalSamasaTransformation {
    private val pairs = setOf("अ" to "चतुर्", "वि" to "चतुर्", "सु" to "चतुर्",
        "नक्तम्" to "दिव", "रात्रिम्" to "दिव", "अहर्" to "दिव", "वाच्" to "मनस्", "स्त्री" to "पुंस्", "धेनु" to "अनडुह्", "ऋच्" to "सामन्")

    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 &&
        (context.purvaPada.upadesha to context.uttaraPada.upadesha) in pairs

    override fun apply(context: SamasaRuleContext): SamasaRuleResult.Formed = when (context.uttaraPada.upadesha) {
        "चतुर्", "मनस्", "पुंस्", "अनडुह्" -> formedWithSuffix(context, listOf(Svara.A))
        // ऋक्सामे: the अन् drops (6.4.144).
        "सामन्" -> formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(2) + Svara.A)
        else -> formedWithMembers(context, if (context.purvaPada.upadesha in setOf("नक्तम्", "रात्रिम्"))
            mapOf(0 to (context.purvaPada.varnas.dropLast(1) + Ayogavaha.ANUSVARA)) else emptyMap())
    }
}
