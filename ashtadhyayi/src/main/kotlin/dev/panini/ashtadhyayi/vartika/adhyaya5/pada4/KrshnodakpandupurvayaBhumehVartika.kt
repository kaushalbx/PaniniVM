package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.75: कृष्णभूमः, उदग्भूमः, पाण्डुभूमः. */
object KrshnodakpandupurvayaBhumehVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.75:krshnodak-pandu-bhumi", text = "कृष्णोदक्पाण्डुपूर्वाया भूमेरच्प्रत्ययः स्मृतः",
    hindiExplanation = "कृष्ण, उदक् और पाण्डु के बाद भूमि से अच् समासान्त होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540075,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in setOf("कृष्ण", "उदच्", "उदक्", "पाण्डु") && context.uttaraPada.upadesha == "भूमि"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
