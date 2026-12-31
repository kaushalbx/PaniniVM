package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.adhyaya5.pada4.formedWithFinalMember
import dev.panini.core.SamasaType
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** Vārttika on 5.4.118: खुरणाः, खरणाः. */
object KhurakharabhyamNasVartika : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "vartika:5.4.118:khura-kharabhyam-nas", text = "खुरखराभ्यां नस् वक्तव्यः",
    hindiExplanation = "संज्ञा में खुर और खर के बाद नासिका को नस् आदेश होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 4, optional = false, kramaValue = 540118,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 60, blocks = setOf("5.4.118"),
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha in setOf("खुर", "खर") && context.uttaraPada.upadesha == "नासिका" && SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, listOf(Vyanjana.NA, Svara.A, Vyanjana.SA))
}
