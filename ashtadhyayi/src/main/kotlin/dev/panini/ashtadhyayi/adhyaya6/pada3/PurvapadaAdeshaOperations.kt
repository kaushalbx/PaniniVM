package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara

internal fun joinedWith(c: SamasaRuleContext, first: String) = first + c.padas.drop(1).joinToString("") { it.upadesha }

internal fun substitution(c: SamasaRuleContext, first: String, rule: String): SamasaRuleResult {
    val remainder = c.padas.drop(1).joinToString("") { it.upadesha }
    val stem = if (c.padas.drop(1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull() is Svara) "$first $remainder" else first + remainder
    return SamasaRuleResult.Formed(stem, "$rule supplies the prescribed pūrvapada form.", memberEdits = mapOf(0 to first))
}

internal fun atLeastTwo(c: SamasaRuleContext) = c.padas.size >= 2
