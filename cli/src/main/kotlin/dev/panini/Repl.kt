package dev.panini

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import java.io.BufferedReader
import java.io.PrintStream

/**
 * `cli --repl`: one sentence at a time. A sentence ends with `।`; a procedure, or a block opened with `अथ`, ends with
 * `॥` or `इति`. Each entry runs after the entries accepted before it, so names and procedures stay. What an entry prints is shown; if it prints nothing, its result follows `=`. Runs are repeatable
 * (there is no clock), so the earlier entries give the same results and only the new entry's are shown. An entry that
 * fails is reported and forgotten. `:quit` ends, `:reset` forgets everything, `:show` prints what has been accepted; the other `:` commands of
 * [dev.panini.cli.ReplCommand] (`:dhatu`, `:num`, `:encode`, `:compile`, `:help`) are passed on.
 */
internal object Repl {
    fun run(input: BufferedReader = System.`in`.bufferedReader(Charsets.UTF_8),
            out: PrintStream = PrintStream(System.out, true, "UTF-8")) {
        // The older single-line prompt's commands (:dhatu, :num, :encode, :compile, :help) still work here.
        val tools by lazy { dev.panini.cli.PaniniCli(outputStream = out) }
        val accepted = mutableListOf<String>()
        var shown = 0
        var produced = 0
        out.println("PVM — one sentence at a time. :quit ends, :reset forgets, :show lists what is kept.")
        val pending = StringBuilder()
        while (true) {
            out.print(if (pending.isEmpty()) "पवम्> " else "   …> ")
            val line = input.readLine() ?: break
            val trimmed = line.trim()
            if (pending.isEmpty()) when (trimmed) {
                ":quit", ":q" -> break
                ":reset" -> { accepted.clear(); shown = 0; produced = 0; out.println("सर्वं विस्मृतम् (forgotten)."); continue }
                ":show" -> { accepted.forEach(out::println); continue }
                "" -> continue
                else -> if (trimmed.startsWith(":")) {
                    if (!tools.processCommand(dev.panini.cli.ReplCommand.parse(trimmed))) break
                    continue
                }
            }
            pending.appendLine(line)
            if (!complete(pending.toString())) continue
            val entry = pending.toString().trimEnd()
            pending.clear()
            val results = PaniniVM().evalScript((accepted + entry).joinToString("\n"), "repl")
            val failure = results.filterIsInstance<ExecutionResult.Failure>().firstOrNull()
            if (failure != null) {
                out.println("Error: ${failure.message}")
                failure.diagnostic?.code?.let { out.println("    ($it: cli --explain $it)") }
                continue
            }
            val visible = results.filter { it is ExecutionResult.Success && it.value.isNotBlank() && it.outputKind != OutputKind.INTERNAL }
            val printed = visible.drop(shown)
            printed.forEach { out.println((it as ExecutionResult.Success).value) }
            // At a prompt the entry's own result is shown when it printed nothing: = and the value.
            if (printed.isEmpty() && results.size > produced) (results.lastOrNull() as? ExecutionResult.Success)?.value?.takeIf { it.isNotBlank() }?.let { out.println("= $it") }
            shown = visible.size
            produced = results.size
            accepted += entry
        }
    }

    /** A sentence is complete at `।`; a procedure or an `अथ` block only at `॥` or a closing `इति`. */
    internal fun complete(text: String): Boolean {
        val body = text.trimEnd()
        val opensBlock = "प्रक्रिया + सुँ" in body || Regex("(^|\\s)अथ(\\s|$)").containsMatchIn(body)
        return if (opensBlock) body.endsWith("॥") || Regex("(^|\\s)इति\\s*[।॥]?$").containsMatchIn(body)
        else body.endsWith("।") || body.endsWith("॥")
    }
}
