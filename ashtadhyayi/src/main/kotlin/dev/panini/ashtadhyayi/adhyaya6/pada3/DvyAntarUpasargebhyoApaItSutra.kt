package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Samjna
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.97: द्व्यन्तरुपसर्गेभ्योऽप ईत्. */
object DvyAntarUpasargebhyoApaItSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.97",
    text = "द्व्यन्तरुपसर्गेभ्योऽप ईत्",
    hindiExplanation = "द्वि, अन्तर् अथवा उपसर्ग के बाद अप् को ई आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.uttaraPada.upadesha == "अप्" &&
        // ईत्वमनवर्णात् (vārttika): प्राप, पराप.
        !(dev.panini.ashtadhyayi.vartika.VartikaSetting.on && context.purvaPada.upadesha in setOf("प्र", "परा", "अप", "अव", "उप", "आङ्")) &&
        (context.purvaPada.upadesha in setOf("द्वि", "अन्तर्") || Samjna.UPASARGA in context.purvaPada.samjnas)
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(context.purvaPada.upadesha + "ई", "6.3.97 substitutes ई for अप्.", memberEdits = mapOf(1 to "ई"))
}
