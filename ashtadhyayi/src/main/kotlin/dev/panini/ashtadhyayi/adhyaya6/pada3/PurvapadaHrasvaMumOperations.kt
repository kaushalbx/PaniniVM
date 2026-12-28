package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toHrasva

internal fun firstAndRest(c: SamasaRuleContext, first: String) =
    first + c.padas.drop(1).joinToString("") { it.upadesha }

internal val longIk = setOf(Svara.II, Svara.UU, Svara.RR)

internal fun shortIk(pada: SamasaPada): String {
    val final = pada.varnas.lastOrNull()
    return (if (final in longIk) pada.varnas.dropLast(1) + (final as Svara).toHrasva() else pada.varnas).toDevanagari()
}

internal fun longIkFinal(pada: SamasaPada) = pada.varnas.lastOrNull() in longIk

internal fun shortFeminine(pada: SamasaPada): String =
    if (pada.varnas.lastOrNull() == Svara.AA)
        (pada.varnas.dropLast(1) + Svara.A).toDevanagari()
    else shortIk(pada)

/** मुम् stands after the last vowel (1.1.47 मिदचोऽन्त्यात्परः); a consonant then left at the end of the pada is dropped (8.2.23): अरुंतुद, द्विषंतप. */
internal fun withMum(c: SamasaRuleContext, rule: String): SamasaRuleResult.Formed {
    val first = c.purvaPada.varnas.dropLastWhile { it !is Svara } + Vyanjana.MA
    return SamasaRuleResult.Formed((first + c.padas.drop(1).flatMap { it.varnas }).toDevanagari(), "$rule adds the canonical मुम् augment.",
        memberEdits = mapOf(0 to first.toDevanagari()))
}
