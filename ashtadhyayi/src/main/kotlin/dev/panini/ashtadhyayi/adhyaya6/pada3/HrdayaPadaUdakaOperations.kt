package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara

internal fun hasFirst(c: SamasaRuleContext, word: String) = c.padas.size >= 2 && c.purvaPada.upadesha == word

internal fun replaceFirst(c: SamasaRuleContext, replacement: String, rule: String): SamasaRuleResult {
    val remainder = c.padas.drop(1).joinToString("") { it.upadesha }
    val stem = if (c.padas.drop(1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull() is Svara) "$replacement $remainder" else replacement + remainder
    return SamasaRuleResult.Formed(stem, "$rule substitutes $replacement for the pūrvapada.", memberEdits = mapOf(0 to replacement))
}
