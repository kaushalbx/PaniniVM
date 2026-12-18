package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari

internal fun isSaha(c: SamasaRuleContext) = c.padas.size >= 2 && c.purvaPada.upadesha == "सह"

internal fun saStem(c: SamasaRuleContext, rule: String): SamasaRuleResult {
    val replacement = listOf(Vyanjana.SA, Svara.A)
    // Joining sandhi belongs to the boundary engine, not the saha substitution.
    val stem = (replacement + c.padas.drop(1).flatMap { it.varnas }).toDevanagari()
    return SamasaRuleResult.Formed(stem, "$rule substitutes स for सह.", memberEdits = mapOf(0 to replacement.toDevanagari()))
}
