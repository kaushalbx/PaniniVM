package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.119: विग्रः, one without a nose. */
object VerGrahVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.119:ver-grah", text = "वेर्ग्रो वक्तव्यः",
    hindiExplanation = "वि के बाद नासिका को ग्र आदेश होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540119,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60, blocks = setOf("5.4.119"),
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha == "वि" && context.uttaraPada.upadesha == "नासिका"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, listOf(Vyanjana.GA, Vyanjana.RA, Svara.A))
}
