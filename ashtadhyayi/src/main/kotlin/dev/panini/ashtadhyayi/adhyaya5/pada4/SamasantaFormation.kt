package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasantaAffix
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra

/** The samāsānta [affix], kept by identity as well as by its sounds. */
internal fun Sutra<SamasaRuleContext, SamasaRuleResult>.formedWithAffix(context: SamasaRuleContext, affix: SamasantaAffix): SamasaRuleResult.Formed =
    formedWithSuffix(context, affix.varnas).copy(samasantaAffix = affix)

/** Explicit suffix selection; no written-prefix inference of grammatical operations. */
internal fun Sutra<SamasaRuleContext, SamasaRuleResult>.formedWithSuffix(context: SamasaRuleContext, suffix: List<Varna>): SamasaRuleResult.Formed =
    SamasaRuleResult.Formed(
        (context.padas.flatMap { it.varnas } + suffix).toDevanagari(),
        "$number selects the prescribed samāsānta suffix.",
        samasantaSuffix = suffix.toDevanagari(),
    )

/** संख्या, named so or one of the first ten. */
internal val dev.panini.analysis.SamasaPada.isSankhya: Boolean get() = dev.panini.shiksha.Samjna.SANKHYA in samjnas ||
    upadesha in setOf("एक", "द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्", "शत", "सहस्र")

/** Exact final-member substitution, retaining the earlier members as separately editable terms. */
internal fun Sutra<SamasaRuleContext, SamasaRuleResult>.formedWithFinalMember(context: SamasaRuleContext, replacement: List<Varna>): SamasaRuleResult.Formed =
    formedWithMembers(context, mapOf(context.padas.lastIndex to replacement))

/** Prescribed multi-member substitutions, without collapsing their grammatical identities. */
internal fun Sutra<SamasaRuleContext, SamasaRuleResult>.formedWithMembers(context: SamasaRuleContext, replacements: Map<Int, List<Varna>>): SamasaRuleResult.Formed {
    require(replacements.keys.all { it in context.padas.indices })
    return SamasaRuleResult.Formed(
        context.padas.flatMapIndexed { index, pada -> replacements[index] ?: pada.varnas }.toDevanagari(),
        "$number substitutes the prescribed compound members.",
        memberEdits = replacements.mapValues { (_, varnas) -> varnas.toDevanagari() },
    )
}
