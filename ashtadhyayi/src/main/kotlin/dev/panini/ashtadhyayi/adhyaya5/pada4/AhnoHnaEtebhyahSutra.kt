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

/**
 * 5.4.88 अह्नोऽह्न एतेभ्यः: अहन् is अह्न after सर्व, a word for a part of the day, संख्यात and an indeclinable. Kāśikā: सर्वाह्णः, पूर्वाह्णः, अपराह्णः, संख्याताह्नः,
 * अत्यह्नः, निरह्नः. After पुण्य and एक it is forbidden (5.4.90), after a number in the sense of a group too (5.4.89).
 */
object AhnoHnaEtebhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.88",
    text = "अह्नोऽह्न एतेभ्यः",
    hindiExplanation = "सर्व, एक आदि शब्दों के पश्चात् अहन् उत्तरपद के स्थान पर 'अह्न' आदेश तथा समासान्त प्रत्यय होता है (उदा. सर्वाह्णः)।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540088,
    role = SutraRole.Niyama,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val last = context.padas.last().upadesha
        val first = context.padas.first().upadesha
        return last == "अहन्" && first in setOf("सर्व", "पूर्व", "अपर", "मध्य", "संख्यात", "अति", "निर्")
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val purva = context.padas.first().upadesha
        val compoundStem = purva + "अह्न"
        return SamasaRuleResult.Formed(
            compoundStem = compoundStem,
            explanation = "5.4.88 replaces ahan with ahna after $purva in '$compoundStem'.",
            memberEdits = mapOf(context.padas.lastIndex to "अह्न"),
        )
    }
}
