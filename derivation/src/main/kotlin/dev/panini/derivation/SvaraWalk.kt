package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi

/**
 * Takes a word through its [SvaraStep]s. At each step one accent sūtra applies, the narrower before the wider, and the accent
 * it places stands in place of the earlier one (सतिशिष्टस्वरबलीयस्त्वम्). 6.1.158 then makes the other vowels anudātta.
 */
internal object SvaraWalk {
    /** Apavādas stand before their utsargas; where two could apply, the order here is the order of strength. */
    private val order = listOf(
        "8.1.28", "8.1.19", "6.1.198",
        "6.2.172", "6.2.1", "6.2.2", "6.2.49", "6.2.50", "6.2.144", "6.2.139", "6.1.223",
        "6.1.180", "6.1.179", "6.1.168", "6.1.177", "6.1.161",
        "6.1.192", "6.1.189", "6.1.190", "6.1.186",
        "6.1.159", "6.1.213", "6.1.217", "6.1.196", "6.1.193", "6.1.163", "6.1.185", "6.1.197", "6.1.162",
        "3.1.4", "3.1.3",
    )
    private val rules: List<DerivationSutra> by lazy { order.map(Ashtadhyayi::requireExecutable) }
    private val ekavarja: DerivationSutra by lazy { Ashtadhyayi.requireExecutable("6.1.158") }

    internal data class Accented(val state: DerivationState, val applications: List<DerivationApplication>)

    /** Every accent the rules allow; the first is the one given by default. */
    fun all(start: DerivationState, steps: List<SvaraStep>): List<Accented> {
        var branches = listOf(Accented(start, emptyList()))
        for (step in steps) branches = branches.flatMap { branch -> take(branch, step) }
        return branches.map(::finish).distinctBy { it.state.svaraAssignments.sortedBy(SvaraAssignment::vowelIndex) }
    }

    private fun take(branch: Accented, step: SvaraStep): List<Accented> {
        step.prescribedBy?.let { return listOf(branch.copy(state = branch.state.placeSvara(step.first, it))) }
        val state = branch.state.copy(context = branch.state.context.copy(svaraStep = step))
        val rule = rules.first { it.matches(state) }
        val changes = if (rule.hasAlternatives) rule.applyAll(state) else listOf(rule.apply(state))
        return changes.map { record(branch, rule, state, it) }
    }

    private fun finish(branch: Accented): Accented {
        val state = branch.state.copy(context = branch.state.context.copy(svaraStep = null))
        if (state.svaraAssignments.isEmpty()) return branch.copy(state = state)
        return if (ekavarja.matches(state)) record(branch, ekavarja, state, ekavarja.apply(state)) else branch.copy(state = state)
    }

    private fun record(branch: Accented, rule: DerivationSutra, before: DerivationState, change: DerivationChange): Accented {
        val clean = change.state.copy(context = change.state.context.copy(svaraStep = null))
        return Accented(clean.recordAppliedSutra(rule.sutra, false), branch.applications + DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope,
            rule.renderTrace(), before.copy(context = before.context.copy(svaraStep = null)), clean, change.explanation))
    }
}
