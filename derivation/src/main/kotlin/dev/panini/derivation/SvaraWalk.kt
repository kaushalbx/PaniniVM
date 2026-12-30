package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi

/**
 * Takes a word through its [SvaraStep]s. At each step one accent sūtra applies, the narrower before the wider, and the accent
 * it places stands in place of the earlier one (सतिशिष्टस्वरबलीयस्त्वम्). 6.1.158 then makes the other vowels anudātta.
 */
internal object SvaraWalk {
    /** Apavādas stand before their utsargas; where two could apply, the order here is the order of strength. */
    private val order = listOf(
        "8.1.67", "6.1.198",
        // The words that 6.1 names, the narrower first.
        "6.1.160", "6.1.201", "6.1.202", "6.1.210", "6.1.207", "6.1.204", "6.1.205", "6.1.203", "6.1.206", "6.1.208", "6.1.209", "6.1.214", "6.1.215", "6.1.216", "6.1.219", "6.1.220", "6.1.221",
        "6.1.167", "6.1.178", "6.1.181", "6.1.184", "6.1.191", "6.1.199", "6.1.211", "6.1.212", "6.1.194", "6.1.218",
        // 6.2: the later sūtra first (1.4.2), so that a प्रतिषेध comes before the rule it bars; then the general ones.
        "6.2.53", "6.2.199", "6.2.198", "6.2.197", "6.2.196", "6.2.195", "6.2.194", "6.2.193", "6.2.192", "6.2.191", "6.2.190", "6.2.189", "6.2.188", "6.2.187", "6.2.186", "6.2.185",
        "6.2.184", "6.2.183", "6.2.182", "6.2.181", "6.2.180", "6.2.179", "6.2.178", "6.2.177", "6.2.176", "6.2.175", "6.2.174", "6.2.173", "6.2.171", "6.2.170",
        "6.2.169", "6.2.168", "6.2.167", "6.2.166", "6.2.165", "6.2.164", "6.2.163", "6.2.162", "6.2.161", "6.2.160", "6.2.159", "6.2.158", "6.2.157", "6.2.156",
        "6.2.155", "6.2.154", "6.2.153", "6.2.152", "6.2.151", "6.2.150", "6.2.149", "6.2.148", "6.2.147", "6.2.146", "6.2.145", "6.2.142", "6.2.141", "6.2.140",
        "6.2.138", "6.2.137", "6.2.136", "6.2.135", "6.2.134", "6.2.133", "6.2.132", "6.2.131", "6.2.130", "6.2.129", "6.2.128", "6.2.127", "6.2.126", "6.2.125",
        "6.2.124", "6.2.123", "6.2.122", "6.2.121", "6.2.120", "6.2.119", "6.2.118", "6.2.117", "6.2.116", "6.2.115", "6.2.114", "6.2.113", "6.2.112", "6.2.110",
        "6.2.109", "6.2.108", "6.2.107", "6.2.106", "6.2.105", "6.2.104", "6.2.103", "6.2.102", "6.2.101", "6.2.100", "6.2.99", "6.2.98", "6.2.97", "6.2.96",
        "6.2.95", "6.2.94", "6.2.93", "6.2.91", "6.2.90", "6.2.89", "6.2.88", "6.2.87", "6.2.86", "6.2.85", "6.2.84", "6.2.83", "6.2.82", "6.2.81",
        "6.2.80", "6.2.79", "6.2.78", "6.2.77", "6.2.76", "6.2.75", "6.2.74", "6.2.73", "6.2.72", "6.2.71", "6.2.70", "6.2.69", "6.2.68", "6.2.67", "6.2.66",
        "6.2.65", "6.2.63", "6.2.62", "6.2.61", "6.2.60", "6.2.59", "6.2.58", "6.2.57", "6.2.56", "6.2.55", "6.2.54", "6.2.52", "6.2.48", "6.2.47", "6.2.46",
        "6.2.45", "6.2.44", "6.2.43", "6.2.42", "6.2.41", "6.2.40", "6.2.39", "6.2.38", "6.2.37", "6.2.36", "6.2.35", "6.2.34", "6.2.33", "6.2.32",
        "6.2.31", "6.2.30", "6.2.29", "6.2.28", "6.2.27", "6.2.26", "6.2.25", "6.2.24", "6.2.23", "6.2.22", "6.2.21", "6.2.20", "6.2.19", "6.2.18",
        "6.2.17", "6.2.16", "6.2.15", "6.2.14", "6.2.13", "6.2.12", "6.2.11", "6.2.10", "6.2.9", "6.2.8", "6.2.7", "6.2.6", "6.2.5", "6.2.4",
        "6.2.3",
        "6.2.172", "6.2.1", "6.2.2", "6.2.51", "6.2.49", "6.2.50", "6.2.144", "6.2.139", "6.1.223",
        "6.1.166", "6.1.170", "6.1.222", "6.1.169", "6.1.171", "6.1.172", "6.1.173", "6.1.176",
        "6.1.180", "6.1.179", "6.1.168", "6.1.177", "6.1.161",
        "6.1.187", "6.1.195", "6.1.200", "6.1.188", "6.1.192", "6.1.189", "6.1.190", "6.1.186",
        "6.1.159", "6.1.213", "6.1.217", "6.1.196", "6.1.164", "6.1.165", "6.1.193", "6.1.163", "6.1.185", "6.1.197", "6.1.162",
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
        // An optional rule that is declined leaves the step to the next one that applies: भुव॑नपतिः, else भु॒व॒न॒प॒तिः.
        val taken = mutableListOf<Accented>()
        for (rule in rules.filter { it.matches(state) }) {
            val changes = if (rule.hasAlternatives) rule.applyAll(state) else listOf(rule.apply(state))
            changes.filter { it.applied }.mapTo(taken) { record(branch, rule, state, it) }
            if (changes.all { it.applied }) break
        }
        return taken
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
