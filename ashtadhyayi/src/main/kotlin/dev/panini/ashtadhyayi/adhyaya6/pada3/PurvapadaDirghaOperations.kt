package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.withFinalDirgha

internal fun compoundContext(c: SamasaRuleContext) = c.padas.size >= 2

internal fun laterMembers(c: SamasaRuleContext) = c.padas.drop(1).joinToString("") { it.upadesha }

internal fun changedFirst(c: SamasaRuleContext, first: String, rule: String): SamasaRuleResult {
    val remainder = laterMembers(c)
    val stem = if (c.padas.drop(1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull() is Svara) "$first $remainder" else first + remainder
    return SamasaRuleResult.Formed(stem, "$rule performs the prescribed compound-member substitution.", memberEdits = mapOf(0 to first))
}

internal fun lengthenFinal(pada: SamasaPada) = pada.varnas.withFinalDirgha().toDevanagari()

internal fun hasVowelFinal(pada: SamasaPada) = pada.varnas.lastOrNull() is Svara

internal fun hasIkFinal(pada: SamasaPada) =
    pada.varnas.lastOrNull() in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL)
