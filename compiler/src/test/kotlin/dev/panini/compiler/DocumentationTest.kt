package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmScript
import java.io.File
import kotlin.test.Test
import kotlin.test.assertTrue

/**
 * The documentation is held to the language: reference examples parse, tutorial and how-to programs run, every error
 * code is explained, and every link and section reference leads somewhere.
 */
class DocumentationTest {
    private val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "docs/reference").isDirectory }
    private val docs = File(root, "docs")

    private fun pages(folder: String): List<File> =
        File(docs, folder).walkTopDown().filter { it.extension == "md" }.sortedBy { it.path }.toList()

    /** The `pvm` blocks of [page], each with the line it starts on; a block that elides with … or ... is left out. */
    private fun blocks(page: File): List<Pair<Int, String>> {
        val lines = page.readLines()
        val found = mutableListOf<Pair<Int, String>>()
        var start = -1
        lines.forEachIndexed { index, line ->
            when {
                start < 0 && line.trim() == "```pvm" -> start = index + 1
                start >= 0 && line.trim() == "```" -> {
                    val text = lines.subList(start, index).joinToString("\n")
                    if ("…" !in text && "..." !in text) found += (start + 1) to text
                    start = -1
                }
            }
        }
        return found
    }

    @Test fun `every reference example parses`() {
        val failures = pages("reference").flatMap { page -> blocks(page).mapNotNull { (line, text) ->
            runCatching { PvmScript.parse(text) }.exceptionOrNull()?.let { "${page.name}:$line: ${it.message?.lines()?.firstOrNull()}" }
        } }
        assertTrue(failures.isEmpty(), "Examples that do not parse:\n" + failures.joinToString("\n"))
    }

    /** The `text` block that directly follows the `pvm` block starting at [line], which shows what it prints. */
    private fun shownOutput(page: File, line: Int): List<String>? {
        val lines = page.readLines()
        val end = (line - 1 until lines.size).firstOrNull { lines[it].trim() == "```" } ?: return null
        val next = (end + 1 until lines.size).firstOrNull { lines[it].isNotBlank() } ?: return null
        if (lines[next].trim() != "```text") return null
        val close = (next + 1 until lines.size).first { lines[it].trim() == "```" }
        return lines.subList(next + 1, close)
    }

    @Test fun `every tutorial and how-to program runs and prints what the page shows`() {
        val failures = (pages("learn") + pages("how-to")).flatMap { page -> blocks(page).mapNotNull { (line, text) ->
            val results = runCatching { PaniniVM().evalScript(text) }.getOrElse { return@mapNotNull "${page.name}:$line: ${it.message}" }
            results.firstOrNull { it !is ExecutionResult.Success }?.let { return@mapNotNull "${page.name}:$line: $it" }
            val printed = results.filterIsInstance<ExecutionResult.Success>()
                .filter { it.value.isNotBlank() && it.outputKind != dev.panini.execution.OutputKind.INTERNAL }.map { it.value }
            shownOutput(page, line)?.takeIf { it != printed }?.let { "${page.name}:$line: shows $it, prints $printed" }
        } }
        assertTrue(failures.isEmpty(), "Programs that do not run:\n" + failures.joinToString("\n"))
    }

    /** Upper-case strings in the sources that are not error codes: value kinds, numeral words, prefixes. */
    private val notCodes = setOf("ADHIKA", "CHATUH", "KRITVAS", "SAKRIT", "SANKHYA", "SHABDA", "SUCHI", "RECORD", "PVM_INPUT",
        "LIST_DECLARATION", "RETIRED_", "UNKNOWN", "VALIDATION")

    @Test fun `every error code is in the error reference`() {
        val reference = File(docs, "reference/error-codes.md").readText()
        val sources = listOf("execution", "compiler", "parser", "actions", "core").flatMap { module ->
            File(root, "$module/src/main/kotlin").walkTopDown().filter { it.extension == "kt" }.toList() }
        val quoted = sources.flatMap { Regex("\"([A-Z][A-Z_]{4,})\"").findAll(it.readText()).map { m -> m.groupValues[1] }.toList() }
        val parserCodes = dev.panini.vyakaranam.parser.PaniniSemanticDiagnosticCode.entries.map { it.name }
        val families = Regex("`([A-Z_]+_)…`").findAll(reference).map { it.groupValues[1] }.toList()
        val missing = (quoted + parserCodes).toSortedSet()
            .filter { it !in notCodes && it !in reference && families.none { family -> it.startsWith(family) } }
        assertTrue(missing.isEmpty(), "Codes missing from docs/reference/error-codes.md: $missing")
        val unexplained = (quoted + parserCodes).toSortedSet().filter { it !in notCodes && dev.panini.execution.ErrorGuide.entry(it) == null }
        assertTrue(unexplained.isEmpty(), "Codes cli --explain cannot find: $unexplained")
    }

    @Test fun `every section reference names a section`() {
        val sections = pages("reference/language").flatMap { page ->
            Regex("^#{2,4} (\\d+(?:\\.\\d+)*)[ .]", RegexOption.MULTILINE).findAll(page.readText()).map { it.groupValues[1] }.toList()
        }.toSet()
        val broken = pages("").flatMap { page -> Regex("§§?(\\d+(?:\\.\\d+)*)").findAll(page.readText())
            .map { it.groupValues[1] }.filter { it !in sections }.map { "${page.relativeTo(docs)}: §$it" }.toList() }
            .filterNot { it.startsWith("internals") }.distinct()
        assertTrue(broken.isEmpty(), "Section references with no section: $broken")
    }

    @Test fun `every link leads to a file`() {
        val pages = pages("") + listOf("README.md", "ARCHITECTURE.md", "CONTRIBUTING.md", "cli/README.md").map { File(root, it) }
        val broken = pages.flatMap { page -> Regex("\\]\\(([^)\\s#]+)(#[^)\\s]*)?\\)").findAll(page.readText())
            .map { it.groupValues[1] }.filterNot { it.startsWith("http") || it.startsWith("mailto:") }
            .filterNot { File(page.parentFile, java.net.URLDecoder.decode(it, "UTF-8")).exists() }
            .map { "${page.relativeTo(root)} -> $it" }.toList() }
        assertTrue(broken.isEmpty(), "Links to nothing:\n" + broken.joinToString("\n"))
    }
}
