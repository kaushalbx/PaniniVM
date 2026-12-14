package dev.panini.execution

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

    private val checks = java.util.concurrent.ConcurrentHashMap.newKeySet<String>()

    /** Whether [source] is a check this lowering wrote; one that holds changes nothing. */
    fun isCheck(source: String): Boolean = source.filterNot(Char::isWhitespace).removeSuffix("।") in checks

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
            checks += check.filterNot(Char::isWhitespace)
            rewritten(sentence.copy(text = "$check ।"), listOf(check))
        }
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
                    is PvmScriptStatement.Sentence -> { add(statement); addAll(checksAfter(statement, seen)) }
                    // A procedure may be called anywhere after the prohibition, so its body is checked against all of them.
                    is PvmScriptStatement.PrakriyaDefinition ->
                        add(statement.copy(body = statement.body.flatMap { listOf(it) + checksAfter(it, active) }))
                    else -> add(statement)
                }
            }
        }
    }
}
