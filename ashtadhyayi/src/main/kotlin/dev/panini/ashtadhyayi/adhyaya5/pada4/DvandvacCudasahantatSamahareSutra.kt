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
 * 5.4.106 द्वन्द्वाच्चुदषहान्तात् समाहारे: a collective dvandva ending in a palatal, द्, ष् or ह् takes टच्.
 * वाक्त्वचम्.
 */
object DvandvacCudasahantatSamahareSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.106",
    text = "द्वन्द्वाच्चुदषहान्तात् समाहारे",
    hindiExplanation = "चवर्ग, द्, ष्, ह् में अन्त होने वाले समाहार-द्वन्द्व से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540106,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVANDVA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaSemanticRelation.COLLECTIVE in context.semanticRelations &&
        context.uttaraPada.varnas.lastOrNull() in setOf(Vyanjana.CA, Vyanjana.CHA, Vyanjana.JA, Vyanjana.JHA, Vyanjana.NYA, Vyanjana.DA, Vyanjana.SSA, Vyanjana.HA)

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, listOf(Svara.A))
}
