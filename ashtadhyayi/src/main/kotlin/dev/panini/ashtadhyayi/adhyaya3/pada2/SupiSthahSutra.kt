package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.4 सुपि स्थः: समस्थ, विषमस्थ, द्विप. */
object SupiSthahSutra : KrtAffixSutra(
    "3.2.4", "सुपि स्थः",
    "सुबन्त उपपद रहते स्था से, और योगविभाग से अन्य आकारान्त से भी, क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.sup && it.endsInA

    override fun matches(context: DerivationState) = super.matches(context) || context.context.krtWords == null && context.context.requestedKrt.isEmpty() && taught(context)

    /** A state that names the affix itself, without the words of the speaker. */
    private fun taught(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.terms.any { it.kind == TermKind.PRATYAYA && !dev.panini.derivation.SanadiAffixes.contains(it.upadesha) }) return false
        if (context.samjnas.none { it.samjna == dev.panini.shiksha.Samjna.KA }) return false
        val rootTerm = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        // The upapada is a word before the root; an upasarga is not one.
        val hasUpapada = context.terms.takeWhile { it !== rootTerm }.any { term -> term.kind == TermKind.PRATIPADIKA &&
            context.samjnas.none { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA } }
        return (rootTerm.upadesha == "स्था" || rootTerm.surface == "स्था") && hasUpapada
    }
}
