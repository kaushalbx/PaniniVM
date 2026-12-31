package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.75: द्विभूमः प्रासादः, त्रिभूमः. */
object SankhyapurvayaBhumehVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.75:sankhya-bhumi", text = "भूमेरपि संख्यापूर्वाया अच् प्रत्यय इष्यते",
    hindiExplanation = "संख्या के बाद भूमि से अच् समासान्त होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540075,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60,
), SamasaSutra {
    private val numbers = setOf("द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्")

    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in numbers && context.uttaraPada.upadesha == "भूमि"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
