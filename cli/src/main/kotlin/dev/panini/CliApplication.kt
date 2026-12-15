package dev.panini

import dev.panini.cli.PaniniCli
import dev.panini.execution.ExecutionResult
import java.io.File
import java.io.PrintStream

/** Selects the CLI execution mode without owning JVM process lifecycle concerns. */
internal class CliApplication(
    private val output: PrintStream = System.out,
    private val replRunner: () -> Unit = { Repl.run(out = output) },
    private val scriptRunner: (File) -> List<ExecutionResult> = {
        PaniniCli(outputStream = output).executeScriptFile(it)
    },
    private val commandRunner: (Array<String>) -> List<String> = ::runCli,
) {
    fun run(args: Array<String>): Int = when {
        args.isEmpty() -> {
            replRunner()
            SUCCESS
        }
        args.first() in scriptCommands -> executeScript(args)
        args.first() == "--trace" -> trace(args)
        args.first() == "--lsp" -> { PvmLanguageServer.run(); SUCCESS }
        args.first() == "--repl" -> { replRunner(); SUCCESS }
        args.first() == "--format" -> Formatter.run(args.drop(1)).let { (lines, clean) -> lines.forEach(output::println); if (clean) SUCCESS else FAILURE }
        args.first() == "--explain" -> args.getOrNull(1)?.uppercase()?.let(dev.panini.execution.ErrorGuide::explain)
            ?.let { output.println(it); SUCCESS }
            ?: run { output.println("Usage: --explain CODE, with a code from docs/reference/error-codes.md"); FAILURE }
        args.first() == "--test" -> commandRunner(args).also { it.forEach(output::println) }
            .let { lines -> if (lines.any { it.startsWith(ProgramTests.FAILED_MARK) }) FAILURE else SUCCESS }
        else -> {
            commandRunner(args).forEach(output::println)
            SUCCESS
        }
    }

    private fun executeScript(args: Array<String>): Int {
        val filePath = args.getOrNull(1) ?: error("Usage: --eval path/to/file.pvm")
        val results = scriptRunner(File(filePath))
        return if (results.any { it is ExecutionResult.Failure }) FAILURE else SUCCESS
    }

    /**
     * `--trace file.pvm`: runs the program and shows every step as it happens: the operation each sentence chose, its
     * value, and the engine's own account of how it got there.
     */
    private fun trace(args: Array<String>): Int {
        val file = File(args.getOrNull(1) ?: error("Usage: --trace path/to/file.pvm"))
        var step = 0
        val results = dev.panini.execution.PaniniVM().evalFile(file, onResult = { result ->
            step++
            when (result) {
                is ExecutionResult.Success -> {
                    output.println("[$step] ${result.operation} → ${result.value.ifBlank { "—" }}")
                    result.trace.forEach { output.println("      $it") }
                }
                is ExecutionResult.Failure -> output.println("[$step] त्रुटिः (${result.diagnostic?.code ?: result.error}): ${result.message}")
                else -> output.println("[$step] ${result::class.simpleName}")
            }
        })
        return if (results.any { it is ExecutionResult.Failure }) FAILURE else SUCCESS
    }

    private companion object {
        const val SUCCESS = 0
        const val FAILURE = 1
        val scriptCommands = setOf("--eval", "--pvm", "--exec")
    }
}
