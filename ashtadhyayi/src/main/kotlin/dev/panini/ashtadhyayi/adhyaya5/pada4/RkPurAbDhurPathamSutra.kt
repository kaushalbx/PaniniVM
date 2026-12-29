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
 * Sūtra 5.4.74: ऋक्पूरप्धूःपथामानक्षे.
 * Prescribes Samāsānta a-pratyaya for compounds ending in ṛc, pur, ap, dhur, pathin.
 */
object RkPurAbDhurPathamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.74",
    text = "ऋक्पूरप्धूःपथामानक्षे",
    hindiExplanation = "ऋक्, पूर्, अप्, धूर् तथा पथिन् उत्तरपद वाले समासों से नित्य 'अ' (समासान्त) प्रत्यय होता है (उदा. अर्द्धर्चम्, विष्णुपुरम्)।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540074,
    role = SutraRole.Niyama,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val last = context.padas.last().upadesha
        return last == "ऋच्" || last == "पुर्" || last == "अप्" || last == "धुर्" || last == "पथिन्"
    }

    /** The इन् of पथिन् drops before the affix (6.4.144): त्रिपथ. */
    override fun apply(context: SamasaRuleContext) = if (context.padas.last().upadesha == "पथिन्")
        formedWithFinalMember(context, context.padas.last().varnas.dropLast(2) + dev.panini.shiksha.Svara.A)
    else formedWithSuffix(context, listOf(dev.panini.shiksha.Svara.A))
}
