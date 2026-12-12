package dev.panini

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.ShouldStatement
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.parser.PaniniParser
import java.io.File

/**
 * `--test`: runs each program and reports its भवेत् checks (§9.5). A program passes when it runs to its end, so every check in
 * it held; it fails at the first check that does not, or at any other error. What the program prints is not shown.
 */
internal object ProgramTests {
    const val FAILED_MARK = "✗"

    fun run(args: List<String>): List<String> {
        val root = File(args.getOrNull(0) ?: error("Usage: --test path/to/file.pvm|directory"))
        val files = if (root.isDirectory) root.walkTopDown().filter { it.isFile && it.extension == "pvm" }.sortedBy { it.path }.toList()
            else listOf(root)
        val lines = files.map(::test)
        val failed = lines.count { it.startsWith(FAILED_MARK) }
        return lines + "${files.size - failed} of ${files.size} program(s) passed."
    }

    private fun test(file: File): String {
        val checks = checks(file.readText(Charsets.UTF_8))
        val failure = runCatching { PaniniVM().evalFile(file, sessionKey = "test_${file.nameWithoutExtension}_${System.nanoTime()}") }
            .fold({ results -> results.filterIsInstance<ExecutionResult.Failure>().firstOrNull()?.message }, { it.message ?: it.toString() })
        return if (failure == null) "✓ ${file.path}: $checks check(s) held"
            else "$FAILED_MARK ${file.path}: ${failure.lineSequence().first()}"
    }

    /** The sentences that are भवेत् checks, counted from the written text: each ends in a daṇḍa. */
    private fun checks(source: String): Int {
        val parser = PaniniParser()
        return source.lines().filterNot { it.trimStart().startsWith("#") }.joinToString("\n").split('।', '॥').count { sentence ->
            "लिङ्" in sentence && runCatching { (parser.parse("${sentence.trim()} ।").body as? Invocation)?.let(ShouldStatement::condition) }
                .getOrNull() != null
        }
    }
}
