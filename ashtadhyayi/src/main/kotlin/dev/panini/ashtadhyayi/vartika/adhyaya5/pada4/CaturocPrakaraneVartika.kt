package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithSuffix
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.77: त्रिचतुराः, three or four, and उपचतुराः, about four, with अच्; the डच् of 5.4.73 would take away the उर्. */
object CaturocPrakaraneVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.77:tryupabhyam", text = "चतुरोऽच्प्रकरणे त्र्युपाभ्यामुपसंख्यानम्",
    hindiExplanation = "त्रि और उप के बाद चतुर् से अच् समासान्त होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540077,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60, blocks = setOf("5.4.73"),
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size == 2 && context.purvaPada.upadesha in setOf("त्रि", "उप") && context.uttaraPada.upadesha == "चतुर्"

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, listOf(Svara.A))
}
