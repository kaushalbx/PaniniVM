package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/**
 * A whole word said twice (8.1.1–8.1.15): पचतिपचति, ग्रामोग्रामः, एकैकम्, पटुपटुः. The speaker says which word it is, with its stem in the masculine, and
 * what is meant. The two are joined by sandhi, and their accents with them. An address said twice
 * in a threat ends in a pluta vowel (8.2.95), and in envy, approval, anger or blame the first of the two may (8.2.103).
 */
class DvirvacanaEngine(private val sandhi: SandhiEngine = SandhiEngine()) {
    private val accented = AccentedSandhi(sandhi)

    /** Every form the rules allow, the doubled one first; none when no rule doubles the word in that sense. */
    fun all(word: AccentedWord, step: DvirvacanaStep): List<AccentedForm> {
        val start = DerivationState(listOf(DerivationTerm("pada", word.surface, TermKind.PRATIPADIKA, upadesha = word.surface)),
            context = DerivationalContext(dvirvacana = step))
        var branches = listOf(start to emptyList<DerivationApplication>())
        for (rule in rules) branches = branches.flatMap { (state, done) ->
            if (!rule.matches(state)) listOf(state to done) else rule.applyAll(state).map { change ->
                if (!change.applied) state.copy(context = state.context.copy(dvirvacana = null)) to done
                else change.state.recordAppliedSutra(rule.sutra, false) to done + DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope,
                    rule.renderTrace(), state, change.state, change.explanation)
            }
        }
        if (branches.all { (state, done) -> state.terms.size == 1 && done.none { it.sutra in readyMade } }) return emptyList()
        return branches.flatMap { (state, done) -> finish(word, state, done, step) }
    }

    private fun finish(word: AccentedWord, state: DerivationState, done: List<DerivationApplication>, step: DvirvacanaStep): List<AccentedForm> {
        val said = done.map { it.sutra }
        if (state.terms.size == 1) return state.terms.single().surface.let { surface ->
            listOf(AccentedForm(if (said.any { it in readyMade }) AccentedWord.of(surface, vowels(surface) - 1) else word, done))
        }
        val (purva, para) = state.terms.map { it.surface }
        val antodatta = "8.1.11" in said
        val left = when {
            antodatta -> AccentedWord.of(purva, null)
            purva == word.surface -> word
            else -> AccentedWord(purva, word.accents.take(vowels(purva)), dev.panini.derivation.VisargaSource.S.takeIf { purva.endsWith("ः") })
        }
        val right = AccentedWord.of(para, if (antodatta) vowels(para) - 1 else null, word.visargaSource)
        return plutas(state, step).flatMap { (pluta, rule) ->
            // 8.2.82: the pluta vowel is the udātta one; in 8.2.103 it is svarita.
            fun plutaWord(plain: AccentedWord) = AccentedWord(plain.surface, List(plain.accents.size) { i ->
                if (i < plain.accents.lastIndex) AccentType.ANUDATTA else if (rule?.sutra == "8.2.103") AccentType.SVARITA else AccentType.UDATTA })
            accented.join(if (pluta == "left") plutaWord(left) else left, if (pluta == "right") plutaWord(right) else right, pluta = pluta).map { joined ->
                AccentedForm(AccentedWord(sandhi.render(joined), AccentedSandhi.accents(joined)), done + listOfNotNull(rule) + joined.applications)
            }
        }
    }

    /** Which of the two is pluta, and by which rule. */
    private fun plutas(state: DerivationState, step: DvirvacanaStep): List<Pair<String?, DerivationApplication?>> {
        val environment = plutaSenses[step.sense]?.takeIf { step.kind == VakyaWordKind.AMANTRITA } ?: return listOf(null to null)
        val address = state.copy(context = state.context.copy(environments = setOf(environment)))
        val rule = Ashtadhyayi.requireExecutable(if (step.sense == DvirvacanaSense.BHARTSANA) "8.2.95" else "8.2.103")
        if (!rule.matches(address)) return listOf(null to null)
        val given = rule.applyAll(address).filter { it.applied }.map { change ->
            val marked = change.state.samjnas.first { it.samjna == Samjna.Phono.PLUTA }.targetId
            (if (marked == state.terms.first().id) "left" else "right") to DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope, rule.renderTrace(),
                address, change.state, change.explanation)
        }
        return if (rule.sutra == "8.2.95") given else given + (null to null)
    }

    private fun vowels(text: String) = text.toVarnas().count { it is Svara }

    private companion object {
        val plutaSenses = mapOf(DvirvacanaSense.BHARTSANA to DerivationalEnvironment.BHARTSANA, DvirvacanaSense.ASUYA to DerivationalEnvironment.ASUYA,
            DvirvacanaSense.SAMMATI to DerivationalEnvironment.SAMMATI, DvirvacanaSense.KOPA to DerivationalEnvironment.KOPA, DvirvacanaSense.KUTSANA to DerivationalEnvironment.KUTSANA)
        val readyMade = setOf("8.1.14", "8.1.15")
        val rules by lazy { listOf(1, 4, 5, 6, 7, 8, 10, 12, 13, 14, 15, 2, 9, 11, 3).map { Ashtadhyayi.requireExecutable("8.1.$it") } }
    }
}
