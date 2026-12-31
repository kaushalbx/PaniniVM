package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.78: पल्यवर्चसम्, राजवर्चसम्. */
object PalyarajabhyamCaVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.78:palya-rajabhyam-ca", text = "पल्यराजभ्यां चेति वक्तव्यम्",
    hindiExplanation = "पल्य और राजन् के बाद वर्चस् से अच् समासान्त होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540078,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA, samasaPriority = 60,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in setOf("पल्य", "राजन्") && context.uttaraPada.upadesha == "वर्चस्"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas + Svara.A)
}
