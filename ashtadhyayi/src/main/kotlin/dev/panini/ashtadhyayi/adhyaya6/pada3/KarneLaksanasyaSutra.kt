package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.115: कर्णे लक्षणस्याविष्टाष्टपञ्चमणिभिन्नच्छिन्नच्छिद्रस्रुवस्वस्तिकस्य. */
object KarneLaksanasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.115",
    text = "कर्णे लक्षणस्याविष्टाष्टपञ्चमणिभिन्नछिन्नछिद्रस्रुवस्वस्तिकस्य",
    hindiExplanation = "लक्षणार्थक पूर्वपद का कर्ण से पहले दीर्घ होता है, पठित अपवादों को छोड़कर।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630115,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    private val excluded = setOf("विष्ट", "अष्टन्", "पञ्चन्", "मणि", "भिन्न", "छिन्न", "छिद्र", "स्रुव", "स्वस्तिक")
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        hasVowelFinal(context.purvaPada) &&
        context.uttaraPada.upadesha == "कर्ण" &&
        SamasaSemanticRelation.OWNERSHIP_MARK in context.semanticRelations &&
        context.purvaPada.upadesha !in excluded
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.115")
}
