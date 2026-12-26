package dev.panini.plugin.edit

import com.intellij.openapi.util.TextRange
import dev.panini.plugin.canonicalLocatedPadas
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.parser.PaniniParser

/** One replacement in a program's text. */
internal data class Edit(val range: TextRange, val text: String)

/** The text after these edits, none of which overlap. What is put in before a place that is itself replaced stays before it. */
internal fun List<Edit>.applyTo(text: String): String =
    lastFirst().fold(text) { result, edit -> edit.range.replace(result, edit.text) }

internal fun List<Edit>.lastFirst(): List<Edit> = sortedWith(compareByDescending<Edit> { it.range.startOffset }.thenByDescending { it.range.endOffset })

/** An edit that cannot be made, with the reason a person is told. */
internal class CannotEdit(message: String) : Exception(message)

internal fun parsed(text: String): ProgramDocument? = runCatching { PaniniParser().parseDocument(text) }.getOrNull()

internal val Pada.range: TextRange? get() = (this as? SourceLocatedNode)?.sourceSpan?.let { TextRange(it.start, it.endExclusive) }

/** The parts of a written word, `फल` and `अम्` of `फल + अम्`, each with its place. */
internal class WordParts(text: String, range: TextRange) {
    val parts: List<Edit> = buildList {
        var start = range.startOffset
        for (at in range.startOffset..range.endOffset) if (at == range.endOffset || text[at] == '+') {
            val piece = text.substring(start, at)
            val from = start + piece.indexOfFirst { !it.isWhitespace() }.coerceAtLeast(0)
            add(Edit(TextRange(from, from + piece.trim().length), piece.trim()))
            start = at + 1
        }
    }
}

/** The words of the top-level sentence, or declaration, that holds [offset], in the order written. */
internal fun ProgramDocument.wordsAround(offset: Int): List<Pada> = itemSpans.indexOfFirst { offset >= it.start && offset <= it.endExclusive }
    .let(items::getOrNull)?.canonicalLocatedPadas().orEmpty().filter { it.range != null }.sortedBy { it.range!!.startOffset }

/** The word at [offset], or the one that ends there. */
internal fun ProgramDocument.wordAt(offset: Int): Pada? = wordsAround(offset).let { words ->
    words.firstOrNull { it.range!!.contains(offset) } ?: words.firstOrNull { it.range!!.endOffset == offset }
}

/** The program's text without its comments, each put as spaces so that places stay as they are. */
internal fun withoutComments(text: String): String = Regex("#[^\n]*").replace(text) { " ".repeat(it.value.length) }
