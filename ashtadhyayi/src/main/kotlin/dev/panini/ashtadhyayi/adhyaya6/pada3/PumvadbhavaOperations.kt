package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toHrasva

internal fun pumvadEligible(c: SamasaRuleContext): Boolean {
    val p = c.purvaPada
    val f = p.morphologicalFeatures
    return c.padas.size >= 2 && p.masculineCounterpart != null &&
        SamasaMorphologicalFeature.FEMININE_UUNG !in f && SamasaMorphologicalFeature.ORDINAL !in f &&
        SamasaMorphologicalFeature.PRIYADI !in f && SamasaMorphologicalFeature.K_UPADHA !in f &&
        SamasaMorphologicalFeature.BODY_PART_I_ENDING !in f && SamasaMorphologicalFeature.JATI !in f &&
        !(SamasaMorphologicalFeature.VRDDHI_CAUSING_TADDHITA in f && SamasaMorphologicalFeature.COLOR_OR_MODIFICATION_TADDHITA !in f) &&
        SamasaSemanticRelation.PROPER_NAME !in c.semanticRelations
}

internal fun masculineStem(c: SamasaRuleContext, rule: String) = SamasaRuleResult.Formed(
    requireNotNull(c.purvaPada.masculineCounterpart) + c.padas.drop(1).joinToString("") { it.upadesha },
    "$rule applies puṃvadbhāva using the explicitly supplied masculine counterpart.",
    memberEdits = mapOf(0 to requireNotNull(c.purvaPada.masculineCounterpart)),
)

internal fun shortenFeminine(c: SamasaRuleContext, rule: String): SamasaRuleResult {
    val p = c.purvaPada.varnas
    val final = p.last() as Svara
    val short = p.dropLast(1) + final.toHrasva()
    return SamasaRuleResult.Formed((short + c.padas.drop(1).flatMap { it.varnas }).toDevanagari(), "$rule shortens the feminine final vowel.", memberEdits = mapOf(0 to short.toDevanagari()))
}

internal fun nadiFinal(c: SamasaRuleContext) = c.purvaPada.varnas.lastOrNull() in setOf(Svara.II, Svara.UU)

internal fun vowelCount(c: SamasaRuleContext) = c.purvaPada.varnas.count { it is Svara }

internal val ghaClass = setOf("तर", "तम", "रूप", "कल्प", "चेल", "ब्रुव", "गोत्र", "मत", "हत")
