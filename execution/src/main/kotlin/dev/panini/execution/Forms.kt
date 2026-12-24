package dev.panini.execution

import dev.panini.vyakaranam.ast.depthFirst
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.parser.PaniniParser

/** The written words of a sentence, each its stem and endings joined by +. */
internal fun writtenWords(text: String): List<String> {
    val words = mutableListOf<String>()
    text.trim().removeSuffix("।").trim().split(Regex("\\s+")).filter(String::isNotEmpty).forEach { token ->
        if (token == "+" || words.lastOrNull()?.endsWith("+") == true) words[words.lastIndex] = words.last() + token else words += token
    }
    return words
}

/**
 * The words of [text] before its first `ततः`, and those after it (null when it has none). A form lowered to steps of
 * its own runs those steps, and the part after `ततः` then takes what the last of them made.
 */
internal fun headAndTail(text: String): Pair<List<String>, List<String>?> {
    val words = writtenWords(text)
    val at = words.indexOf("ततः").takeIf { it > 0 } ?: return words to null
    return words.subList(0, at) to words.subList(at + 1, words.size)
}

/** [steps] with [tail] run after the last of them, joined to it with `ततः`. */
internal fun withTail(steps: List<String>, tail: List<String>?): List<String> =
    if (tail.isNullOrEmpty()) steps else steps.dropLast(1) + "${steps.last()} ततः ${spoken(tail)}"

/** [node] with its words apart. A parsed node's own text has no spaces, so its words cannot be told from it. */
internal fun written(node: dev.panini.vyakaranam.ast.ProgramNode): String = when (node) {
    is dev.panini.vyakaranam.ast.Invocation -> node.vakya.padas.joinToString(" ") { it.sourceText }
    is dev.panini.vyakaranam.ast.Sequence -> node.statements.withIndex().joinToString(" ") { (index, statement) ->
        written(statement) + (node.connectors.getOrNull(index)?.let { " $it" } ?: "") }
    else -> node.sourceText
}

internal fun spoken(words: List<String>): String = words.joinToString(" ") { it.replace("+", " + ") }

private val formsParser = PaniniParser()

/** [sentence] with its body read again from [steps], one sentence each, run in order. */
internal fun rewritten(sentence: PvmScriptStatement.Sentence, steps: List<String>): PvmScriptStatement.Sentence {
    val ukti = sentence.ukti ?: return sentence
    val bodies = steps.map { formsParser.parse("$it ।").body }
    val body = bodies.singleOrNull() ?: dev.panini.vyakaranam.ast.Sequence(sentence.text.trim(), bodies,
        List(bodies.size - 1) { dev.panini.vyakaranam.ast.SequenceConnector.VAKYANTARA.surface })
    return sentence.copy(ukti = ukti.copy(body = body))
}

/** Applies [change] to each sentence, top-level or in a procedure's body. */
internal fun eachSentence(
    statements: List<PvmScriptStatement>,
    change: (PvmScriptStatement.Sentence) -> PvmScriptStatement.Sentence,
): List<PvmScriptStatement> = statements.map { statement ->
    when (statement) {
        is PvmScriptStatement.Sentence -> if (statement.ukti == null) statement else change(statement)
        is PvmScriptStatement.PrakriyaDefinition -> statement.copy(body = statement.body.map { if (it.ukti == null) it else change(it) })
        else -> statement
    }
}

/**
 * Sets, with the ablative 2.3.29 अन्यारादितरर्तेदिक्शब्दाञ्चूत्तरपदाजाहियुक्ते gives words of "other than" and "without":
 *
 * - `राशि + अम् वर्जित + ङसिँ ऋते मुद्र् + णिच् + लोट् + सिप्` (वर्जितात् ऋते राशिं मुद्रय): the members of राशि that are not
 *   in वर्जित. The difference is kept as `राशि-शेष`.
 * - In a यद् clause, `वर्जित + ङसिँ अन्य + जस्` (वर्जितात् अन्ये) or `इतर` says the member is not in वर्जित.
 *
 * Intersection is the यद् clause with membership (`राशि + ङि यद् + जस् वर्जित + ङि असँ + लट् + झि तद् + शस् …`), and union is
 * `सम् + युज्` followed by `वि + शिषॢँ` (§7.4); both were already in the language.
 */
object SetForms {
    private val other = setOf("अन्य", "इतर")

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = eachSentence(statements) { sentence ->
        val words = writtenWords(sentence.text)
        exceptFor(sentence, words) ?: otherThan(sentence, words) ?: sentence
    }

    private fun exceptFor(sentence: PvmScriptStatement.Sentence, words: List<String>): PvmScriptStatement.Sentence? {
        val at = words.indexOf("ऋते").takeIf { it > 0 && words[it - 1].endsWith("+ङसिँ") } ?: return null
        val excluded = words[at - 1].removeSuffix("+ङसिँ")
        val whole = listOfNotNull(words.getOrNull(at - 2)?.let { at - 2 }, words.getOrNull(at + 1)?.let { at + 1 })
            .firstOrNull { index -> words[index].count { it == '+' } == 1 && !words[index].endsWith("+ङसिँ") } ?: return null
        val source = words[whole].substringBefore("+")
        val rest = "$source-शेष"
        val kept = words.mapIndexedNotNull { index, word ->
            when (index) {
                at - 1, at -> null
                whole -> "$rest+${word.substringAfter("+")}"
                else -> word
            }
        }
        return rewritten(sentence, listOf(
            "$source + ङि यद् + जस् $excluded + ङि न असँ + लट् + झि तद् + शस् $rest + ङि स्था + णिच् + लोट् + सिप्",
            spoken(kept)))
    }

    private fun otherThan(sentence: PvmScriptStatement.Sentence, words: List<String>): PvmScriptStatement.Sentence? {
        if (words.none { it.startsWith("यद्+") }) return null
        val at = words.indices.firstOrNull { index ->
            index > 0 && words[index - 1].endsWith("+ङसिँ") && words[index].substringBefore("+") in other
        } ?: return null
        val kept = words.toMutableList()
        kept[at - 1] = words[at - 1].removeSuffix("+ङसिँ") + "+ङि"
        kept[at] = "न"
        return rewritten(sentence, listOf(spoken(kept)))
    }
}

/**
 * Choosing between two (5.3.57 द्विवचनविभज्योपपदे तरबीयसुनौ): `अङ्क-भाग + ओस् अधिक + तरप् + अम् मुद्र् + णिच् + लोट् + सिप्`
 * (अङ्कभागयोः अधिकतरं मुद्रय) does the action with the greater of the two; `न्यून + तरप्` with the lesser. Where they are
 * equal it is the first. ईयसुन्, taught in the same sūtra, does the same: `बहु + ईयसुन्` (भूयस्, 6.4.158) is the greater and
 * `अल्प + ईयसुन्` (कनीयस्, 5.3.64) the lesser. Both are said of two only, so a compound of more members is
 * `COMPARATIVE_OF_TWO`.
 */
object Comparative {
    const val CODE: String = "COMPARATIVE_OF_TWO"
    private val qualities = mapOf("अधिक" to "अधिक", "न्यून" to "न्यून", "बहु" to "अधिक", "अल्प" to "न्यून")
    private val affixes = setOf("तरप्", "ईयसुन्")

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = eachSentence(statements) { sentence ->
        val words = writtenWords(sentence.text)
        val at = words.indices.firstOrNull { index ->
            words[index].substringBefore("+") in qualities && words[index].split("+").getOrNull(1) in affixes
        } ?: return@eachSentence sentence
        val group = words.getOrNull(at - 1)?.takeIf { "-" in it.substringBefore("+") } ?: return@eachSentence sentence
        val members = group.substringBefore("+").split("-")
        if (members.size != 2 || group.substringAfter("+") != "ओस्") throw PvmSemanticException(ExecutionDiagnostic(CODE,
            "तरप् द्वयोः एव। (तरप् chooses between two, and here there are ${members.size}; for more, use तमप्.)",
            offendingText = sentence.text.trim()))
        val (first, second) = members
        val quality = qualities.getValue(words[at].substringBefore("+"))
        val ending = words[at].substringAfterLast("+")
        fun with(member: String) = spoken(words.mapIndexedNotNull { index, word ->
            when (index) { at - 1 -> null; at -> "$member+$ending"; else -> word } })
        sentence.let { rewritten(it, listOf(
            "यदि $second + सुँ $first + ङसिँ $quality + सुँ असँ + लट् + तिप् तर्हि ${with(second)} अन्यथा ${with(first)}")) }
    }
}

/**
 * A prohibition (3.3.175 माङि लुङ्, without the augment by 6.4.74): `मा अङ्क + सुँ शून्य + ङसिँ न्यून + सुँ भू + लुङ् + तिप्`
 * (अङ्कः शून्यात् न्यूनः मा भूत्, "let अङ्क never become less than zero") is checked after every later top-level sentence
 * that names अङ्क. Where it is broken, that check fails with `SHOULD_HOLD` (§9.5), which `अन्यथा` cannot catch, since it
 * stands after the sentence.
 */
object Prohibitions {
    /** A prohibition broken by the sentence before its check. */
    const val CODE: String = "PROHIBITED"

    fun message(source: String): String = "'${source.trim().removePrefix("न").trim()}' इति निषिद्धम्, तथापि जातम्। " +
        "(This was forbidden with मा, and the sentence before has made it so.)"

    private val checks = java.util.concurrent.ConcurrentHashMap<String, ExecutionDiagnostic>()

    private fun plain(source: String) = source.filterNot(Char::isWhitespace).removeSuffix("।")

    /** Marks [source] as a check no program wrote: broken, it fails with [failure]; kept, it changes nothing. */
    internal fun register(source: String, failure: ExecutionDiagnostic) { checks[plain(source)] = failure }

    /** What the check [source] fails with. */
    fun failure(source: String): ExecutionDiagnostic = checks.getValue(plain(source))

    /** Whether [source] is a check this lowering wrote; one that holds changes nothing. */
    fun isCheck(source: String): Boolean = checks.containsKey(plain(source))

    private fun prohibited(statement: PvmScriptStatement): Pair<String, String>? {
        val sentence = statement as? PvmScriptStatement.Sentence ?: return null
        val words = writtenWords(sentence.text)
        if (words.firstOrNull() != "मा" || words.size < 4) return null
        val verb = words.last()
        if (verb != "भू+लुङ्+तिप्" && verb != "असँ+लुङ्+तिप्") return null
        val subject = words[1].takeIf { it.endsWith("+सुँ") }?.removeSuffix("+सुँ") ?: return null
        return subject to spoken(listOf("न") + words.drop(1).dropLast(1) + "भू+लिङ्+तिप्")
    }

    /** The checks to put after [sentence], one for each active prohibition it names. */
    private fun checksAfter(sentence: PvmScriptStatement.Sentence, active: List<Pair<String, String>>): List<PvmScriptStatement.Sentence> {
        if (sentence.ukti == null) return emptyList()
        val words = writtenWords(sentence.text)
        // Printing changes nothing.
        if (words.lastOrNull()?.startsWith("मुद्र्") == true) return emptyList()
        val named = words.mapTo(mutableSetOf()) { it.substringBefore("+") }
        return active.filter { it.first in named }.map { (_, check) ->
            register(check, ExecutionDiagnostic(CODE, message(check)))
            rewritten(sentence.copy(text = "$check ।"), listOf(check))
        }
    }

    /**
     * मा भूत् is "never to come about", so a sentence of several stages is checked after each of them, not only at its end:
     * a value broken and mended within one sentence is seen. A loop's body is checked after its last stage too, since the
     * next round may mend it. The stages from the first that names the subject are checked; before it nothing can break.
     */
    private fun withStageChecks(sentence: PvmScriptStatement.Sentence, active: List<Pair<String, String>>): PvmScriptStatement.Sentence {
        val ukti = sentence.ukti ?: return sentence
        val named = writtenWords(sentence.text).mapTo(mutableSetOf()) { it.substringBefore("+") }
        val rules = active.filter { it.first in named }
        if (rules.isEmpty()) return sentence
        val parsed = rules.map { (subject, check) ->
            register(check, ExecutionDiagnostic(CODE, message(check)))
            subject to formsParser.parse("$check ।").body as dev.panini.vyakaranam.ast.Invocation
        }
        val body = StageChecks(parsed).transform(ukti.body)
        return if (body === ukti.body) sentence else sentence.copy(ukti = ukti.copy(body = body))
    }

    private class StageChecks(private val rules: List<Pair<String, dev.panini.vyakaranam.ast.Invocation>>) :
        dev.panini.vyakaranam.ast.ProgramNodeTransformer() {
        private var inLoop = false

        private fun <T> looped(change: () -> T): T {
            val outer = inLoop
            inLoop = true
            return try { change() } finally { inLoop = outer }
        }

        override fun visitRepeat(node: dev.panini.vyakaranam.ast.Repeat) = looped { super.visitRepeat(node) }
        override fun visitWhileLoop(node: dev.panini.vyakaranam.ast.WhileLoop) = looped { super.visitWhileLoop(node) }
        override fun visitForEach(node: dev.panini.vyakaranam.ast.ForEach) = looped { super.visitForEach(node) }

        override fun visitSequence(node: dev.panini.vyakaranam.ast.Sequence): dev.panini.vyakaranam.ast.ProgramNode {
            val changed = super.visitSequence(node) as dev.panini.vyakaranam.ast.Sequence
            val last = if (inLoop) node.statements.lastIndex else node.statements.lastIndex - 1
            val found = (0..last).mapNotNull { index ->
                rules.filter { (subject, _) -> node.statements.take(index + 1).any { subject in words(it) } }
                    .map { it.second }.takeIf { it.isNotEmpty() }?.let { index to it }
            }.toMap()
            return if (found.isEmpty()) changed else changed.copy(stageChecks = found)
        }

        private fun words(node: dev.panini.vyakaranam.ast.ProgramNode) = node.depthFirst().toList()
            .filterIsInstance<dev.panini.vyakaranam.ast.Invocation>().flatMap { it.vakya.padas }
            .flatMap { if (it is dev.panini.vyakaranam.ast.SamuccitaSubanta) it.members else listOf(it) }
            .map { it.sourceText.filterNot(Char::isWhitespace).substringBefore("+") }
    }

    /** A prohibition holds from where it is written, in the program and in every procedure's body. */
    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> {
        val active = statements.mapNotNull(::prohibited)
        if (active.isEmpty()) return statements
        val seen = mutableListOf<Pair<String, String>>()
        return buildList {
            for (statement in statements) {
                val rule = prohibited(statement)
                if (rule != null) { seen += rule; continue }
                when (statement) {
                    is PvmScriptStatement.Sentence -> { add(withStageChecks(statement, seen)); addAll(checksAfter(statement, seen)) }
                    // A procedure may be called anywhere after the prohibition, so its body is checked against all of them.
                    is PvmScriptStatement.PrakriyaDefinition ->
                        add(statement.copy(body = statement.body.flatMap { listOf(withStageChecks(it, active)) + checksAfter(it, active) }))
                    else -> add(statement)
                }
            }
        }
    }
}

/**
 * A standing rule: `यदा यदा अङ्क + सुँ दशन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तदा तदा …`, "whenever अङ्क is more than ten". Doubling says that
 * all of a thing's occasions are meant (8.1.4 नित्यवीप्सयोः). From where it is written to the end of the program, the rule is judged
 * after every sentence, every stage of a `ततः` chain and every round of a loop that has changed one of the names in its
 * condition. Its own action does not start it again, and फल stays what the sentence before it made.
 */
object Whenever {
    /** यदा यदा anywhere but as a sentence of the program itself. */
    const val CODE: String = "WHENEVER_PLACE"
    private val compared = setOf("सम", "न्यून", "अधिक", "यद्", "तद्", "फल")

    fun changed(before: List<SanskritValue?>, now: List<SanskritValue?>): Boolean = now.indices.any { index ->
        val old = before.getOrNull(index)
        val new = now[index]
        if (old == null || new == null) old != new else !old.semanticallyEquals(new)
    }

    private fun rule(statement: PvmScriptStatement): dev.panini.vyakaranam.ast.Conditional? =
        ((statement as? PvmScriptStatement.Sentence)?.program as? dev.panini.vyakaranam.ast.Conditional)
            ?.takeIf { it.relation == dev.panini.vyakaranam.ast.ConditionalRelation.WHENEVER && it.watch == null }

    private fun names(rule: dev.panini.vyakaranam.ast.Conditional): List<String> {
        val collection = (rule.condition as? dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate)?.collection
        val padas = (listOf(rule.condition) + rule.conjuncts).flatMap { it.depthFirst().toList() }
            .filterIsInstance<dev.panini.vyakaranam.ast.Invocation>().flatMap { it.vakya.padas }
            .flatMap { if (it is dev.panini.vyakaranam.ast.SamuccitaSubanta) it.members else listOf(it) } + listOfNotNull(collection)
        return padas.filterIsInstance<dev.panini.vyakaranam.ast.SubantaPada>().map { it.pratipadika.referenceKey() }
            .filter { it !in compared && ' ' !in it }.distinct()
    }

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> {
        statements.forEach { statement ->
            val bodies = when (statement) {
                is PvmScriptStatement.Sentence -> listOfNotNull(statement.program).flatMap { it.depthFirst().toList() }
                    .filter { it !== rule(statement) }
                is PvmScriptStatement.PrakriyaDefinition -> statement.body.mapNotNull { it.program }.flatMap { it.depthFirst().toList() }
                else -> emptyList()
            }
            bodies.firstOrNull { (it as? dev.panini.vyakaranam.ast.Conditional)?.let { found ->
                found.relation == dev.panini.vyakaranam.ast.ConditionalRelation.WHENEVER && found.watch == null } == true }?.let { found ->
                throw PvmSemanticException(ExecutionDiagnostic(CODE, "यदा यदा इति नियमः स्वतन्त्रं वाक्यम्। (A यदा यदा rule is a sentence of " +
                    "the program itself, not part of another sentence or of a procedure. For one test, write यदा once.)",
                    offendingText = found.sourceText))
            }
        }
        if (statements.none { rule(it) != null }) return statements
        val active = mutableListOf<dev.panini.vyakaranam.ast.Conditional>()
        return buildList {
            for (statement in statements) {
                val rule = rule(statement)
                if (rule != null) {
                    val watch = dev.panini.vyakaranam.ast.StandingWatch("${active.size}", names(rule), declares = false)
                    active += rule.copy(watch = watch)
                    add(standing((statement as PvmScriptStatement.Sentence).text, rule.copy(watch = watch.copy(declares = true))))
                    continue
                }
                val ukti = (statement as? PvmScriptStatement.Sentence)?.ukti
                if (ukti == null || active.isEmpty()) { add(statement); continue }
                val body = Stages(active).transform(ukti.body)
                add(if (body === ukti.body) statement else statement.copy(ukti = ukti.copy(body = body)))
                active.forEach { add(standing(it.sourceText, it)) }
            }
        }
    }

    private fun standing(text: String, rule: dev.panini.vyakaranam.ast.Conditional) =
        PvmScriptStatement.Sentence(text, dev.panini.vyakaranam.ast.Ukti(text, body = rule), false)

    /** Puts the rules after each stage of a chain and each round of a loop. */
    private class Stages(private val rules: List<dev.panini.vyakaranam.ast.Conditional>) :
        dev.panini.vyakaranam.ast.ProgramNodeTransformer() {
        private fun checked(node: dev.panini.vyakaranam.ast.Sequence, last: Int) = node.copy(stageChecks =
            (node.stageChecks.keys + (0..last)).associateWith { index ->
                node.stageChecks[index].orEmpty() + if (index <= last) rules else emptyList() })

        override fun visitSequence(node: dev.panini.vyakaranam.ast.Sequence): dev.panini.vyakaranam.ast.ProgramNode {
            val changed = super.visitSequence(node) as dev.panini.vyakaranam.ast.Sequence
            return if (node.statements.size < 2) changed else checked(changed, node.statements.lastIndex - 1)
        }

        private fun round(body: dev.panini.vyakaranam.ast.ProgramNode): dev.panini.vyakaranam.ast.ProgramNode {
            val sequence = body as? dev.panini.vyakaranam.ast.Sequence ?: dev.panini.vyakaranam.ast.Sequence(body.sourceText, listOf(body))
            val last = sequence.statements.lastIndex
            return sequence.copy(stageChecks = sequence.stageChecks + (last to sequence.stageChecks[last].orEmpty() + rules))
        }

        override fun visitRepeat(node: dev.panini.vyakaranam.ast.Repeat): dev.panini.vyakaranam.ast.ProgramNode =
            (super.visitRepeat(node) as dev.panini.vyakaranam.ast.Repeat).let { it.copy(body = round(it.body)) }
        override fun visitWhileLoop(node: dev.panini.vyakaranam.ast.WhileLoop): dev.panini.vyakaranam.ast.ProgramNode =
            (super.visitWhileLoop(node) as dev.panini.vyakaranam.ast.WhileLoop).let { it.copy(body = round(it.body)) }
        override fun visitForEach(node: dev.panini.vyakaranam.ast.ForEach): dev.panini.vyakaranam.ast.ProgramNode =
            (super.visitForEach(node) as dev.panini.vyakaranam.ast.ForEach).let { it.copy(body = round(it.body)) }
    }
}
