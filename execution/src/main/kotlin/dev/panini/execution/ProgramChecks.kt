package dev.panini.execution

import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.relationSpan
import dev.panini.vyakaranam.parser.PaniniParser
import java.io.File

/** Runs a program for its भवेत् checks (§9.5) and says how each one went: one that does not hold does not stop the others. */
object ProgramChecks {
    enum class Outcome { HELD, FAILED, NOT_REACHED }

    /** One check as written, at [line] (from 1). A check in a loop fails when it fails at any turn. */
    data class Check(val line: Int, val text: String, val outcome: Outcome, val message: String? = null)

    /** [error]: why the program itself did not run to its end, or null. */
    data class Report(val file: File, val checks: List<Check>, val error: String?) {
        val passed: Boolean get() = error == null && checks.none { it.outcome == Outcome.FAILED }
        val firstFailure: String? get() = checks.firstOrNull { it.outcome == Outcome.FAILED }?.message ?: error
    }

    /** The line and text of each check written at the top of [source]; empty where it does not parse. */
    fun written(source: String): List<Pair<Int, String>> = runCatching { PaniniParser().parseDocument(source) }.getOrNull()?.items.orEmpty()
        .mapNotNull { ((it as? Ukti)?.body as? Invocation)?.takeIf { node -> ShouldStatement.condition(node) != null } }
        .mapNotNull { node -> node.relationSpan()?.let { line(source, it.start) to text(node) } }

    /** [reached] hears each sentence that runs. */
    fun run(file: File, vm: PaniniVM = PaniniVM(), reached: (SentenceStop) -> Unit = {}, stopRequested: () -> Boolean = { false }): Report {
        val source = HostDiagnostics.readProgram(file)
        val judged = linkedMapOf<Pair<Int, String>, ProgramCheck>()
        val observer = object : ExecutionObserver {
            override fun beforeSentence(stop: SentenceStop) { if (stopRequested()) throw ProgramStopped(); reached(stop) }

            override fun checked(check: ProgramCheck): Boolean {
                val key = (check.span?.let { line(source, it.start) } ?: 0) to check.text
                if (judged[key]?.holds != false) judged[key] = check
                return true
            }
        }
        val error = runCatching {
            vm.evalFile(file, sessionKey = "test_${file.nameWithoutExtension}_${System.nanoTime()}",
                scope = vm.defaultScope.copy(observer = observer), persistSession = false)
        }.fold({ results -> results.filterIsInstance<ExecutionResult.Failure>().firstOrNull()?.message }, { if (it is ProgramStopped) throw it else it.message ?: it.toString() })
        val known = (written(source) + judged.keys).distinct().sortedBy { it.first }
        return Report(file, known.map { key ->
            val check = judged[key]
            Check(key.first, key.second, when { check == null -> Outcome.NOT_REACHED; check.holds -> Outcome.HELD; else -> Outcome.FAILED }, check?.failure)
        }, error)
    }

    internal fun text(node: Invocation): String = node.vakya.padas.joinToString(" ") { it.sourceText }

    private fun line(source: String, offset: Int): Int = source.take(offset).count { it == '\n' } + 1
}
