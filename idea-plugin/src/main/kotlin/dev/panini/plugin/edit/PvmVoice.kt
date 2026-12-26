package dev.panini.plugin.edit

import com.intellij.openapi.util.TextRange
import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.KriyaFrame
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.binding.StatedRole
import dev.panini.plugin.PvmGrammarAnalyses
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.semanticKey
import dev.panini.vyakaranam.ast.spans

/** The frame whose verb is [verb], and what each of its words is to it. */
internal class SentenceRoles(document: ProgramDocument, private val verb: TingantaPada) {
    val frame: KriyaFrame? = PvmGrammarAnalyses.of(document).flatMap { it.frames }
        .firstOrNull { frame -> frame.kriya?.isFinite == true && frame.kriya?.analysis?.pada?.range == verb.range }

    fun of(word: Pada): Karaka? = frame?.relations?.firstOrNull { relation ->
        relation.participant.pada.spans().any { it.start <= word.range!!.startOffset && it.endExclusive >= word.range!!.endOffset }
    }?.let { (it.resolution as? FrameKarakaResolution.Resolved)?.karaka }
}

/**
 * Turns an active sentence into a passive one and back. The verb expresses the object in the one (3.4.69 लः कर्मणि) and the agent in
 * the other, so that one stands in the nominative and the verb agrees with it, and an agent that is not expressed is in the
 * instrumental (2.3.18). What each word is to the action must come out the same; where it does not, there is no such sentence here.
 * A means that would be taken for the agent, or leave the agent unknown, is said to be one: यन्त्रेण करणेन (1.4.42).
 */
internal object PvmVoice {
    fun isPassive(verb: TingantaPada) = verb.isKarmani

    /** The verb of the clause at [offset]: the caret's own, or the next one after it. */
    fun verbAt(document: ProgramDocument, offset: Int): TingantaPada? = document.wordsAround(offset)
        .filterIsInstance<TingantaPada>().filter { it.priorAction == null }.firstOrNull { it.range!!.endOffset >= offset }

    fun change(text: String, document: ProgramDocument, offset: Int, procedures: Set<String> = emptySet()): List<Edit> = try {
        change(text, document, offset, procedures, sayMeans = false)
    } catch (refusal: CannotEdit) {
        try { change(text, document, offset, procedures, sayMeans = true) } catch (_: CannotEdit) { throw refusal }
    }

    private fun change(text: String, document: ProgramDocument, offset: Int, procedures: Set<String>, sayMeans: Boolean): List<Edit> {
        val verb = verbAt(document, offset) ?: throw CannotEdit("There is no finite verb here.")
        val clause = clause(document, verb)
        val roles = SentenceRoles(document, verb)
        if (roles.frame == null) throw CannotEdit("The grammar does not settle what each word is to this verb.")
        val toPassive = !verb.isKarmani
        // The name of the procedure a कृ calls is the means of the action in either voice.
        fun called(word: Pada) = word is SubantaPada && word.pratipadika.semanticKey() in procedures && word.sup.supports(Vibhakti.TRTIYA)
        fun words(karaka: Karaka, vibhakti: Vibhakti) = clause.filterIsInstance<SubantaPada>()
            .filter { !called(it) && roles.of(it) == karaka && it.sup.supports(vibhakti) }
        val agents = words(Karaka.KARTR, if (toPassive) Vibhakti.PRATHAMA else Vibhakti.TRTIYA)
        val objects = words(Karaka.KARMAN, if (toPassive) Vibhakti.DVITIYA else Vibhakti.PRATHAMA)
        val before = text.substring(clause.first().range!!.startOffset, verb.range!!.startOffset)
        val joined = before.split(Regex("\\s+")).contains("च")
        if (objects.size > 1 && !joined) throw CannotEdit("This verb has two objects, and which of them the passive expresses depends on the verb (1.4.51).")
        if (agents.isNotEmpty() && document.wordsAround(offset).any { it is TingantaPada && it.priorAction != null && it.range!!.endOffset < verb.range!!.startOffset })
            throw CannotEdit("The agent is shared with an earlier action of this sentence.")

        val from = if (toPassive) Vibhakti.PRATHAMA to Vibhakti.DVITIYA else Vibhakti.TRTIYA to Vibhakti.PRATHAMA
        val to = if (toPassive) Vibhakti.TRTIYA to Vibhakti.PRATHAMA else Vibhakti.PRATHAMA to Vibhakti.DVITIYA
        val edits = agents.map { recase(text, it, from.first, to.first) } + objects.map { recase(text, it, from.second, to.second) }
        val expressed = if (toPassive) objects else agents
        val parts = WordParts(text, verb.range!!).parts.map(Edit::text)
        val pada = if (toPassive) PadaType.ATMANEPADA else activePada(verb)
        val ending = when {
            expressed.isNotEmpty() -> agreement(expressed, if (toPassive) from.second else from.first, pada)
            // Nothing is expressed: the impersonal is third singular (भावे), and a command without an agent is to the one addressed.
            toPassive -> TingAffix.select(Purusha.PRATHAMA, Vacana.EKAVACANA, pada)
            verb.lakara == Lakara.LOT -> TingAffix.select(Purusha.MADHYAMA, Vacana.EKAVACANA, pada)
            verb.lakara == Lakara.LING -> TingAffix.select(Purusha.PRATHAMA, Vacana.EKAVACANA, pada)
            else -> throw CannotEdit("The sentence does not say who acts, and an active verb has to.")
        } ?: throw CannotEdit("No ending fits.")
        val written = PvmWordForms.write(parts.dropLast(2), verb, verb.lakara, ending.upadesha, passive = toPassive)
        if (PvmWordForms.spoken(written) == null) throw CannotEdit("The grammar here does not derive $written.")
        // The active needs no such word, for its agent is in the nominative.
        val said = clause.zipWithNext().filter { (word, next) -> StatedRole.of(word, next) == Karaka.KARANA }.map { it.second }
        val means = clause.filterIsInstance<SubantaPada>().filter { it !in said && !called(it) && roles.of(it) == Karaka.KARANA && it.sup.supports(Vibhakti.TRTIYA) }
            .filter { word -> clause.getOrNull(clause.indexOf(word) + 1) !in said }
        val statements = when {
            !toPassive -> said.map { Edit(TextRange(it.range!!.startOffset, text.indexOfNonSpace(it.range!!.endOffset)), "") }
            sayMeans -> means.map { word ->
                val vacana = word.sup.affixCandidates.first { it.vibhakti == Vibhakti.TRTIYA }.vacana
                Edit(TextRange.from(word.range!!.endOffset, 0), " करण + ${SupAffix.select(Vibhakti.TRTIYA, vacana).initialSurface}")
            }
            else -> emptyList()
        }
        if (sayMeans && statements.isEmpty()) throw CannotEdit("No means to say.")
        val all = edits + statements + Edit(verb.range!!, written)

        // Nothing else may change: each word is to the action what it was.
        val changed = parsed(all.applyTo(text)) ?: throw CannotEdit("The sentence would not be grammatical.")
        val index = document.wordsAround(offset).indexOfFirst { it === verb } + if (toPassive) statements.size else -statements.size
        val changedWords = changed.wordsAround(document.itemSpans.first { offset >= it.start && offset <= it.endExclusive }.start)
        val changedVerb = changedWords.getOrNull(index) as? TingantaPada ?: throw CannotEdit("The sentence would not be grammatical.")
        if (changedVerb.isKarmani != toPassive) throw CannotEdit("In this tense the verb would read the same in both voices.")
        val changedRoles = SentenceRoles(changed, changedVerb)
        fun unsaid(words: List<Pada>) = words.filterIndexed { at, word -> StatedRole.of(words.getOrNull(at - 1), word) != Karaka.KARANA }
        val now = unsaid(clause(changed, changedVerb))
        val was = unsaid(clause)
        if (now.size != was.size) throw CannotEdit("The sentence would not be grammatical.")
        was.zip(now).filterNot { (word, _) -> word is TingantaPada || called(word) }.forEach { (word, other) ->
            val role = roles.of(word)
            val becomes = changedRoles.of(other)
            if (role != becomes) throw CannotEdit(
                "'${word.range!!.substring(text)}' is ${role?.sanskritName ?: "outside the action"} now and would be ${becomes?.sanskritName ?: "outside the action"}.")
        }
        return all
    }

    private fun String.indexOfNonSpace(from: Int) = (from until length).firstOrNull { !this[it].isWhitespace() } ?: length

    /** The words that belong to [verb]: those after the verb, finite or prior, that stands before it. */
    private fun clause(document: ProgramDocument, verb: TingantaPada): List<Pada> {
        val words = document.wordsAround(verb.range!!.startOffset)
        val end = words.indexOfFirst { it.range == verb.range }
        return words.subList(words.subList(0, end).indexOfLast { it is TingantaPada || priorAction(it) } + 1, end + 1)
    }

    private fun priorAction(word: Pada) = word is dev.panini.vyakaranam.ast.AvyayaPada && word.derivation != null

    private fun recase(text: String, word: SubantaPada, from: Vibhakti, to: Vibhakti): Edit {
        val vacana = word.sup.affixCandidates.first { it.vibhakti == from }.vacana
        return WordParts(text, word.range!!).parts.last().copy(text = SupAffix.select(to, vacana).initialSurface)
    }

    /** The ending that agrees with [words]. Things joined by च count together; number words agree as the nearest does (द्वे त्रीणि च योज्यन्ताम्). */
    private fun agreement(words: List<SubantaPada>, vibhakti: Vibhakti, pada: PadaType): TingAffix? {
        val stems = words.map { it.pratipadika.semanticKey() }
        val person = when { "अस्मद्" in stems -> Purusha.UTTAMA; "युष्मद्" in stems -> Purusha.MADHYAMA; else -> Purusha.PRATHAMA }
        val numbers = words.map { word -> word.sup.affixCandidates.first { it.vibhakti == vibhakti }.vacana }
        val number = when {
            stems.any { PrimitiveSankhya.fromAnnotatedPratipadika(it) != null } || numbers.size == 1 -> numbers.last()
            numbers.size == 2 && numbers.all { it == Vacana.EKAVACANA } -> Vacana.DVIVACANA
            else -> Vacana.BAHUVACANA
        }
        return TingAffix.select(person, number, pada)
    }

    private fun activePada(verb: TingantaPada): PadaType =
        if (verb.dhatu.sanadiPratyayas.isEmpty() && PvmUktiSadhaka().dhatuOf(verb)?.pada == PadaType.ATMANEPADA) PadaType.ATMANEPADA else PadaType.PARASMAIPADA
}
