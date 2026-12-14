package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmScript
import java.io.File
import kotlin.test.Test
import kotlin.test.assertTrue

/**
 * The documentation is held to the language: reference examples parse, and those that show their output print it;
 * tutorial and how-to programs run and print what they show; every error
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

    /** Whether [text] runs and prints [shown]; null if so, otherwise why not. */
    private fun mismatch(text: String, shown: List<String>?): String? {
        val results = runCatching { PaniniVM().evalScript(text) }.getOrElse { return it.message }
        results.firstOrNull { it !is ExecutionResult.Success }?.let { return it.toString() }
        val printed = results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.value.isNotBlank() && it.outputKind != dev.panini.execution.OutputKind.INTERNAL }.map { it.value }
        return shown?.takeIf { it != printed }?.let { "shows $it, prints $printed" }
    }

    /** The page's `pvm setup` block: declarations its examples assume, run before each of them. */
    private fun setup(page: File): String? {
        val lines = page.readLines()
        val start = lines.indexOfFirst { it.trim() == "```pvm setup" }.takeIf { it >= 0 } ?: return null
        return lines.drop(start + 1).takeWhile { it.trim() != "```" }.joinToString("\n") + "\n"
    }

    @Test fun `every reference example that shows its output prints it`() {
        val failures = pages("reference").flatMap { page -> blocks(page).mapNotNull { (line, text) ->
            val shown = shownOutput(page, line) ?: return@mapNotNull null
            mismatch(setup(page).orEmpty() + text, shown)?.let { "${page.name}:$line: $it" }
        } }
        assertTrue(failures.isEmpty(), "Reference examples that do not print what they show:\n" + failures.joinToString("\n"))
    }

    /** Examples on pages with a setup that need more than it declares, by their first words, with what they need. */
    private val needsMore = mapOf(
        "पङ्क्ति + अम् सम् + डुधाञ्" to "a list of varṇas",
        "पञ्चन् + शस् ह्रास + टा" to "the procedure ह्रास",
        "हे गणित + सुँ" to "the library file गणित and the procedure योजन",
        "त्रि + शस् वृद्धि-द्विगुण + टा" to "the procedures वृद्धि and द्विगुण",
        "उन्नति + सुँ वृद्धि-द्विगुण" to "the procedures वृद्धि and द्विगुण",
        "पञ्चन् + शस् हस्त + शस्" to "the measure declarations above it",
        "हस्त + सुँ षष् + जस् अङ्गुल" to "the measure declarations above it",
        "अङ्क-भाग + ओस्" to "the pair अङ्क-भाग",
        "राशि + अम् मेलन + टा" to "the procedure मेलन",
    )

    @Test fun `every example on a page with a setup runs with it`() {
        val failures = pages("reference").flatMap { page ->
            val setup = setup(page) ?: return@flatMap emptyList()
            blocks(page).mapNotNull { (line, text) ->
                if (needsMore.keys.any { text.trimStart().startsWith(it) }) return@mapNotNull null
                mismatch(setup + text, null)?.let { "${page.name}:$line: $it" }
            }
        }
        assertTrue(failures.isEmpty(), "Examples that do not run with their page's setup:\n" + failures.joinToString("\n"))
    }

    @Test fun `every tutorial and how-to program runs and prints what the page shows`() {
        val failures = (pages("learn") + pages("how-to")).flatMap { page -> blocks(page).mapNotNull { (line, text) ->
            mismatch(text, shownOutput(page, line))?.let { "${page.name}:$line: $it" }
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
