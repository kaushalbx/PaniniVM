package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toHrasva

/** The sūtras that keep the feminine as it is: 6.3.37–6.3.41. */
private val nishedhas = listOf(NaKopadhayahSutra, SamjnapuranyoshCaSutra, VrddhinimittasyaCaSutra, SvangacCetoMaminiSutra, JateshCaSutra)

internal fun pumvadEligible(c: SamasaRuleContext): Boolean = c.padas.size >= 2 && c.purvaPada.masculineCounterpart != null &&
    SamasaMorphologicalFeature.FEMININE_UUNG !in c.purvaPada.morphologicalFeatures &&
    c.padas.drop(1).none { SamasaMorphologicalFeature.PRIYADI in it.morphologicalFeatures || SamasaMorphologicalFeature.ORDINAL in it.morphologicalFeatures } &&
    nishedhas.none { it.matches(c) }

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
