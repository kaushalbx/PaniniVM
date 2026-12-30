package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya2.pada1.SubAmantriteParangavatSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/** A word of a sentence with the accent it has by itself, and what the speaker says it is. */
data class SentenceWord(val accented: AccentedWord, val said: VakyaWord) {
    init { require(accented.surface == said.surface) { "${accented.surface} and ${said.surface} are not the same word." } }
}

/**
 * The accent of words in one sentence, and the short forms of युष्मद् and अस्मद् (8.1.17–8.1.74): a verb after another word loses its accent
 * (8.1.28) unless one of 8.1.29–8.1.66 keeps it, and so on. The words come before sandhi. What kind of word each is, and what is meant, the speaker
 * states. Two sentences are given separately, since the rules hold within one (समानवाक्ये, vārttika on 8.1.19).
 */
class SentenceAccent {
    /** Every way the rules allow the sentence to be said; the first takes each optional rule. */
    fun all(words: List<SentenceWord>, senses: Set<VakyaSense> = emptySet()): List<List<AccentedForm>> {
        val joined = words.indices.firstOrNull { SubAmantriteParangavatSutra.joins(words.map(SentenceWord::said), it) }
        if (joined != null) return parangavat(words, joined, senses)
        val said = words.map { it.said }
        val (gatis, others) = words.indices.partition { said[it].kind == VakyaWordKind.GATI }
        var readings = listOf(emptyMap<Int, AccentedForm>())
        // A gati asks whether the verb after it has kept its udātta (8.1.71), so it comes after the verb.
        for (at in others + gatis.reversed()) readings = readings.flatMap { reading ->
            val udattavat = reading[at + 1]?.word?.accents.orEmpty().any { it != AccentType.ANUDATTA }
            judge(words[at].accented, VakyaStep(said, at, senses, udattavat = udattavat)).map { reading + (at to it) }
        }
        return readings.map { reading -> words.indices.map(reading::getValue) }.distinctBy { forms -> forms.map { it.word } }
    }

    /** 2.1.2: the word at [at] and the vocative after it are one vocative, accented on the first vowel of the two (6.1.198) or, after another word, on none (8.1.19). */
    private fun parangavat(words: List<SentenceWord>, at: Int, senses: Set<VakyaSense>): List<List<AccentedForm>> {
        fun placed(word: AccentedWord, udatta: Int?) = AccentedWord(word.surface, List(word.accents.size) { if (it == udatta) AccentType.UDATTA else AccentType.ANUDATTA }, word.visargaSource)
        val (own, vocative) = words[at].accented to words[at + 1].accented
        val whole = placed(own, 0).let { SentenceWord(it, words[at].said.copy(kind = VakyaWordKind.AMANTRITA, parangavat = false)) }
        return all(words.take(at) + whole + words.drop(at + 2), senses).map { forms -> forms.take(at + 1) + AccentedForm(placed(vocative, null), forms[at].applications) + forms.drop(at + 1) }
    }

    fun first(words: List<SentenceWord>, senses: Set<VakyaSense> = emptySet()): List<AccentedForm> = all(words, senses).first()

    private data class Branch(val state: DerivationState, val done: List<DerivationApplication>)

    private fun judge(word: AccentedWord, step: VakyaStep): List<AccentedForm> {
        val said = step.words[step.at]
        val order = when {
            said.kind == VakyaWordKind.TINANTA -> verbs
            said.kind == VakyaWordKind.AMANTRITA -> vocatives
            said.kind == VakyaWordKind.GATI -> gatis
            said.stem in setOf("युष्मद्", "अस्मद्") -> pronouns
            else -> nouns
        }
        val start = DerivationState(listOf(DerivationTerm("pada", word.surface, TermKind.PRATIPADIKA)), stage = DerivationStage.FINAL,
            svaraAssignments = word.accents.mapIndexed { at, accent -> SvaraAssignment(at, accent, SvaraAssignmentSource.Lexical("word")) },
            context = DerivationalContext(vakyaStep = step))
        var branches = listOf(Branch(start, emptyList()))
        if (order !== gatis && order !== nouns) for (at in 0 until step.at) if (step.words[at].kind == VakyaWordKind.AMANTRITA)
            branches = branches.flatMap { walk(it.asking(at), amantrita) }.map { it.asking(null) }
        return branches.flatMap { walk(it, order) }.map { (state, done) ->
            val surface = state.terms.single().surface
            val accents = if (state.svaraAssignments.isEmpty()) List(surface.toVarnas().count { it is Svara }) { AccentType.ANUDATTA } else word.accents
            AccentedForm(AccentedWord(surface, accents, word.visargaSource.takeIf { surface == word.surface }), done)
        }
    }

    private fun Branch.asking(at: Int?) = copy(state = state.copy(context = state.context.copy(vakyaStep = requireNotNull(state.context.vakyaStep).copy(amantrita = at))))

    /** The first rule that holds settles the word; where it is optional, the word may also go on to the next. */
    private fun walk(branch: Branch, rules: List<DerivationSutra>): List<Branch> {
        val at = rules.indexOfFirst { it.matches(branch.state) }
        if (at < 0) return listOf(branch)
        val rule = rules[at]
        return rule.applyAll(branch.state).flatMap { change ->
            if (!change.applied) walk(branch, rules.drop(at + 1))
            else listOf(Branch(change.state.recordAppliedSutra(rule.sutra, false), branch.done + DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope,
                rule.renderTrace(), branch.state, change.state, change.explanation)))
        }
    }

    private companion object {
        fun rules(vararg numbers: Any) = numbers.flatMap { if (it is IntRange) it.toList() else listOf(it as Int) }.map { Ashtadhyayi.requireExecutable("8.1.$it") }
        // An apavāda stands before what it sets aside, and the rules that always keep the accent before those that may.
        val verbs by lazy { rules(68, 69, 37, 38, 54, 53, 35, 29..34, 36, 39, 40, 43, 44, 46..49, 51, 52, 56..62, 66, 41, 42, 45, 50, 63..65, 28) }
        val vocatives by lazy { rules(55, 19) }
        val gatis by lazy { rules(68..71) }
        val pronouns by lazy { rules(24..26, 20..23) }
        val nouns by lazy { rules(27) }
        val amantrita by lazy { rules(73, 74, 72) }
    }
}
