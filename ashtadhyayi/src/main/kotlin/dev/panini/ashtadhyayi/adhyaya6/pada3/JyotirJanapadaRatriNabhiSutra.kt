package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.85: ज्योतिर्जनपदरात्रिनाभिनामगोत्ररूपस्थानवर्णवयोवचनबन्धुषु. */
object JyotirJanapadaRatriNabhiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.85",
    text = "ज्योतिर्जनपदरात्रिनाभिनामगोत्ररूपस्थानवर्णवयोवचनबन्धुषु",
    hindiExplanation = "पठित उत्तरपदों से पहले समान के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630085,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    private val words = setOf("ज्योतिस्", "जनपद", "रात्रि", "नाभि", "नामन्", "गोत्र", "रूप", "स्थान", "वर्ण", "वयस्", "वचन", "बन्धु")
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("समान", "समान्") &&
        context.uttaraPada.upadesha in words
    override fun apply(context: SamasaRuleContext) = substitution(context, "स", "6.3.85")
}
