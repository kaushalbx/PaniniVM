package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.118 अञ्नासिकायाः संज्ञायां नसं चास्थूलात्: in a name नासिका takes अच् and becomes नस, but not after स्थूल.
 * द्रुणसः.
 *
 * Vārttika: `KhurakharabhyamNasVartika`.
 */
object AnNasikayahSamjnayamNasamCasthulatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.118",
    text = "अञ्नासिकायाः संज्ञायां नसं चास्थूलात्",
    hindiExplanation = "संज्ञा में नासिका को नस आदेश और अच् समासान्त होता है, स्थूल के बाद नहीं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540118,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "नासिका" &&
        context.purvaPada.upadesha != "स्थूल" &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.NA, Svara.A, Vyanjana.SA, Svara.A))
}
