package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.116: मृगनेत्राः, पुष्यनेत्राः, nights led by that star; देवदत्तनेतृकाः otherwise. */
object NeturNakshatreVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.116:netur-nakshatre", text = "नेतुर्नक्षत्र उपसंख्यानम्",
    hindiExplanation = "नक्षत्र के नाम के बाद नेतृ से अप् समासान्त होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540116,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in setOf("मृग", "पुष्य", "मघा", "चित्रा", "स्वाति", "रोहिणी", "श्रवण") && context.uttaraPada.upadesha == "नेतृ"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Vyanjana.RA, Svara.A))
}
