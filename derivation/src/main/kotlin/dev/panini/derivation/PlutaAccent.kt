package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya8.pada2.PlutaSutra
import dev.panini.core.Lakara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari

/** A word of a sentence with the accent it has before 8.2.83; the speaker says whether it is a finite verb, and whether it is pragṛhya. */
data class PlutaWord(val accented: AccentedWord, val tinanta: Boolean = false, val pragrhya: Boolean = false)

/**
 * The prolated vowels of a sentence and their accent (8.2.82–8.2.108): आयुष्मानेधि दे॒व॒द॒त्त३. The pluta is udātta (8.2.82), anudātta at the end of a question, in praise,
 * with चित् of likeness and in उपरिस्विदासीत् (8.2.100–8.2.102), and svarita before a repetition, in a verb that waits for the next, and in every word of a question or report
 * (8.2.103–8.2.105). Of a split ए or ओ the आ takes that accent, and the इ or उ is udātta (8.2.107): अग्निभूता॒३इ. The words come before sandhi.
 */
class PlutaAccent {
    private data class Branch(val state: DerivationState, val done: List<DerivationApplication>, val passed: Set<String> = emptySet())

    /** Every way the rules allow the sentence to be said. */
    fun all(words: List<PlutaWord>, situations: Set<DerivationalEnvironment>): List<List<AccentedForm>> {
        val start = DerivationState(words.mapIndexed { at, word -> DerivationTerm("w$at", word.accented.surface, TermKind.PRATIPADIKA, upadesha = word.accented.surface,
            formedPadaRupa = if (word.tinanta) Rupa(lakara = Lakara.LAT) else null) }, context = DerivationalContext(environments = situations),
            samjnas = words.indices.filter { words[it].pragrhya }.map { SamjnaAssignment("w$it", Samjna.PRAGRHYA) }.toSet())
        var branches = listOf(Branch(start, emptyList()))
        for (rule in rules) branches = branches.flatMap { walk(it, rule) }
        return branches.map { branch -> words.indices.map { said(words[it].accented, branch, "w$it") } }.distinctBy { forms -> forms.map(AccentedForm::word) }
    }

    /** The rule as often as it finds a word; where it is optional the word may also stay as it was, and the last word of a question may go on to 8.2.105. */
    private fun walk(branch: Branch, rule: DerivationSutra): List<Branch> {
        if (rule.sutra in branch.passed || !rule.matches(branch.state)) return listOf(branch)
        val declined = branch.copy(passed = branch.passed + rule.sutra)
        val may = rule.sutra == "8.2.100" && DerivationalEnvironment.PRASHNANTA in branch.state.context.environments || rule.optional
        return rule.applyAll(branch.state).flatMap { change ->
            if (!change.applied) listOf(declined)
            else walk(Branch(change.state, branch.done + DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope, rule.renderTrace(), branch.state, change.state, change.explanation),
                branch.passed + listOfNotNull(rule.sutra.takeIf { it in once })), rule)
        } + if (may) listOf(declined) else emptyList()
    }

    private fun said(word: AccentedWord, branch: Branch, id: String): AccentedForm {
        val term = branch.state.terms.first { it.id == id }
        val vowels = term.varnas.indices.filter { term.varnas[it] is Svara }
        val marks = branch.state.samjnas.filter { it.samjna == Samjna.Phono.PLUTA && it.targetId.substringBefore("@") == id }.map { it.targetId.substringAfter("@", "") }
        if (marks.isEmpty()) return AccentedForm(word, branch.done)
        val split = branch.state.substitutions.any { it.targetId == id && it.sutra == "8.2.107" }
        val pluta = marks.map { mark -> if (mark.startsWith("-")) term.varnas.size + mark.toInt() else vowels[vowels.lastIndex - if (split) 1 else 0] }.toSet()
        val rule = branch.done.last { step -> Ashtadhyayi.requireExecutable(step.sutra) is PlutaSutra && marked(step.after, id) && !marked(step.before, id) }
        val svara = (Ashtadhyayi.requireExecutable(rule.sutra) as PlutaSutra).plutaSvara
        // 6.1.158: beside an udātta or svarita the other vowels are anudātta; an anudātta pluta leaves the word's own accent.
        val accents = vowels.mapIndexed { at, sound -> when {
            sound in pluta -> svara
            split && at == vowels.lastIndex -> AccentType.UDATTA
            svara == AccentType.ANUDATTA && !split -> word.accents.getOrElse(at) { AccentType.ANUDATTA }
            else -> AccentType.ANUDATTA
        } }
        val surface = buildString {
            var from = 0
            for (at in pluta.sorted()) { append(term.varnas.subList(from, at + 1).toDevanagari()).append('३'); from = at + 1 }
            append(term.varnas.subList(from, term.varnas.size).toDevanagari())
        }
        return AccentedForm(AccentedWord(surface, accents, word.visargaSource), branch.done)
    }

    private fun marked(state: DerivationState, id: String) = state.samjnas.any { it.samjna == Samjna.Phono.PLUTA && it.targetId.substringBefore("@") == id }

    private companion object {
        val once = setOf("8.2.86", "8.2.89")
        // What names its words stands before the general rules, and 8.2.100 before 8.2.105, which takes the words that are left.
        val rules by lazy { listOf(85, 84, 83, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 98, 97, 99, 103, 102, 101, 100, 104, 105, 106, 107).map { Ashtadhyayi.requireExecutable("8.2.$it") } }
    }
}
