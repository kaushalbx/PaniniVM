package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana

/** The sūtras that add सुट् before कृ (6.1.137–6.1.139) and कॄ (6.1.140–6.1.142); 8.3.5 and 8.3.70 read this list. */
val sutAgamaSutras = setOf("6.1.137", "6.1.138", "6.1.139", "6.1.140", "6.1.141", "6.1.142")

/** कॄ विक्षेपे (किरति), the root of 6.1.140–6.1.142. */
internal val kirati = setOf("कॄ")

private val karoti = setOf("डुकृञ्")

/**
 * An upasarga in [upasargas] directly before a form of कृ (डुकृञ्) beginning with क्, in the sense [environment], with
 * no सुट् yet. 6.1.135 सुट् कात्पूर्वः: the augment stands before the क्. 6.1.136 (with अट् or the abhyāsa between)
 * is not reached: the form joined is the finished verb, and the augment goes before its first क्.
 */
internal fun sutSite(
    state: DerivationState, upasargas: Set<String>, environment: DerivationalEnvironment, roots: Set<String> = karoti,
): DerivationTerm? {
    if (environment !in state.context.environments || state.appliedSutras.any { it in sutAgamaSutras }) return null
    for (index in 0 until state.terms.lastIndex) {
        val prefix = state.terms[index]
        val verb = state.terms[index + 1]
        if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA } || prefix.upadesha !in upasargas) continue
        if (verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } !in roots) continue
        if (verb.varnas.firstOrNull() == Vyanjana.KA) return verb
    }
    return null
}

internal fun addSut(state: DerivationState, verb: DerivationTerm, sutra: String) =
    DerivationChange(state.insertTermVarnas(verb.id, 0, listOf(Vyanjana.SA), sutra),
        "$sutra adds the augment सुट् before the क् of ${verb.surface} (6.1.135 सुट् कात्पूर्वः).")
