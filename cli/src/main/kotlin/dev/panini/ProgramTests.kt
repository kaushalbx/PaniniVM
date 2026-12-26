package dev.panini

import dev.panini.execution.ProgramChecks
import java.io.File

/**
 * `--test`: runs each program and reports its भवेत् checks (§9.5). A program passes when it runs to its end and every check in it
 * holds. One that does not hold does not stop the others, so each is named with its line. What the program prints is not shown.
 */
internal object ProgramTests {
    const val FAILED_MARK = "✗"

    fun run(args: List<String>): List<String> {
        val root = File(args.getOrNull(0) ?: error("Usage: --test path/to/file.pvm|directory"))
        val files = if (root.isDirectory) root.walkTopDown().filter { it.isFile && it.extension == "pvm" }.sortedBy { it.path }.toList()
            else listOf(root)
        val lines = files.flatMap(::test)
        val failed = lines.count { it.startsWith(FAILED_MARK) }
        return lines + "${files.size - failed} of ${files.size} program(s) passed."
    }

    private fun test(file: File): List<String> {
        val report = ProgramChecks.run(file)
        val held = report.checks.count { it.outcome == ProgramChecks.Outcome.HELD }
        if (report.passed) return listOf("✓ ${file.path}: $held check(s) held")
        return listOf("$FAILED_MARK ${file.path}: ${report.firstFailure.orEmpty().lineSequence().first()}") +
            report.checks.mapNotNull { check -> when (check.outcome) {
                ProgramChecks.Outcome.HELD -> null
                ProgramChecks.Outcome.FAILED -> "    Line ${check.line}: ${check.message.orEmpty().lineSequence().first()}"
                ProgramChecks.Outcome.NOT_REACHED -> "    Line ${check.line}: not reached"
            } }
    }
}
