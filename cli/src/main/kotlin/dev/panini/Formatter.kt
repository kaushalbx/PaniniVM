package dev.panini

import dev.panini.execution.PvmScript
import java.io.File

/**
 * `cli --format file.pvm|directory [--check]`: canonical spacing (§2.1). `+` has one space on each side, words one
 * space between them, `।` and `॥` a space before them, no space at a line's end, at most one blank line in a row,
 * and one newline at the end. Comments (`#`), line breaks and indentation are kept as written. A file is rewritten
 * only if it reads as the same statements before and after; with `--check` nothing is written and each file that
 * would change is listed.
 */
internal object Formatter {
    /** The lines to print and whether `--check` found nothing to change. */
    fun run(args: List<String>): Pair<List<String>, Boolean> {
        val path = args.firstOrNull { it != "--check" } ?: error("Usage: --format file.pvm|directory [--check]")
        val check = "--check" in args
        val root = File(path)
        val files = if (root.isDirectory) root.walkTopDown().filter { it.isFile && it.extension == "pvm" }.sorted().toList()
            else listOf(root)
        val changed = files.filter { file ->
            val original = file.readText(Charsets.UTF_8)
            val formatted = format(original)
            if (formatted == original) return@filter false
            require(sameStatements(original, formatted)) { "${file.path}: formatting would change the program; left as written." }
            if (!check) file.writeText(formatted, Charsets.UTF_8)
            true
        }
        return when {
            check && changed.isNotEmpty() -> changed.map { "would format: ${it.path}" } to false
            check -> listOf("${files.size} file(s) already formatted.") to true
            else -> (listOf("Formatted ${changed.size} of ${files.size} file(s).") + changed.map { "  ${it.path}" }) to true
        }
    }

    fun format(source: String): String {
        val lines = source.replace("\r\n", "\n").split("\n").map { line ->
            if (line.trimStart().startsWith("#")) return@map line.trimEnd()
            val indent = line.takeWhile { it == ' ' || it == '\t' }
            val body = line.trim()
                .replace(Regex("\\s*\\+\\s*"), " + ")
                .replace(Regex("\\s*(॥|।)"), " $1")
                .replace(Regex("[ \\t]+"), " ")
                .trim()
            if (body.isEmpty()) "" else indent + body
        }
        val collapsed = mutableListOf<String>()
        lines.forEach { if (!(it.isEmpty() && collapsed.lastOrNull()?.isEmpty() == true)) collapsed += it }
        return collapsed.joinToString("\n").trim('\n') + "\n"
    }

    /** Statement by statement, the same text apart from spacing. A file that does not parse is only respaced. */
    private fun sameStatements(before: String, after: String): Boolean {
        fun key(text: String) = PvmScript.parseWritten(text).map { it.text.replace(Regex("\\s+"), "") }
        val original = runCatching { key(before) }.getOrNull() ?: return true
        return runCatching { key(after) }.getOrNull() == original
    }
}
