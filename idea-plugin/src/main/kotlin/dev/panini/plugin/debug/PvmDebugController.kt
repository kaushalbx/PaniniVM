package dev.panini.plugin.debug

import dev.panini.execution.ExecutionObserver
import dev.panini.execution.JudgedCondition
import dev.panini.execution.ProgramStopped
import dev.panini.execution.SanskritValue
import dev.panini.execution.SentenceStop
import java.io.File
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/**
 * Holds a program before a sentence and lets it go on. It knows nothing of the IDE: [paused] is told where the program stands,
 * on the program's own thread, and the program waits there until [resume] or [stop].
 */
internal class PvmDebugController(
    private val entry: File,
    /** Whether the breakpoint on a line holds the program now, with the values there. */
    private val holdsAt: (Line, SentenceStop) -> Boolean = { _, _ -> true },
    private val paused: (Pause) -> Unit,
) : ExecutionObserver {
    enum class Step { RUN, INTO, OVER, OUT }

    /** A line of a file, from 0. */
    data class Line(val file: File, val line: Int)

    /** One call of the program: [name] is null for the program itself. */
    class Frame(val name: String?, val place: Line?, private val stop: SentenceStop?, val condition: JudgedCondition? = null) {
        val values: Map<String, SanskritValue> get() = stop?.values.orEmpty()

        /** Gives a name another value before the program goes on; false where it cannot be given one. */
        fun change(name: String, value: SanskritValue): Boolean = stop?.change(name, value) == true
    }

    /** Where the program stands, the innermost call first. [breakpoint]: it was held by a breakpoint and not by a step. */
    class Pause(val frames: List<Frame>, val breakpoint: Line?)

    /** [condition]: the यदि or यावत् condition judged just before the sentence it stands at. */
    private class Call(val name: String?, var stop: SentenceStop? = null, var condition: JudgedCondition? = null)

    private val breakpoints: MutableSet<Line> = ConcurrentHashMap.newKeySet()
    private val lines = ConcurrentHashMap<File, String>()
    private val calls = ArrayDeque(listOf(Call(null)))
    private val lock = ReentrantLock()
    private val released = lock.newCondition()
    private var held = false
    private var step = Step.RUN
    private var stepDepth = 0
    private var target: Line? = null
    @Volatile private var pauseAsked = false
    @Volatile private var stopped = false

    fun addBreakpoint(line: Line) { breakpoints += line }
    fun removeBreakpoint(line: Line) { breakpoints -= line }

    /** Holds the program at the next sentence it reaches. */
    fun pause() { pauseAsked = true }

    /** Lets a held program go on, as far as [step] says or to [target]. */
    fun resume(step: Step, target: Line? = null) = lock.withLock {
        this.step = step
        this.target = target
        stepDepth = calls.size
        held = false
        released.signalAll()
    }

    fun stop() {
        stopped = true
        lock.withLock { held = false; released.signalAll() }
    }

    override fun procedureEntered(name: String) { calls.addLast(Call(name)) }
    override fun procedureLeft(name: String) { if (calls.size > 1) calls.removeLast() }

    override fun conditionJudged(condition: JudgedCondition) { calls.last().condition = condition }

    override fun beforeSentence(stop: SentenceStop) = arrive(stop, calls.last().stop)

    /** A loop's own line is reached again at every turn. */
    override fun beforeCondition(stop: SentenceStop) = arrive(stop, null)

    private fun arrive(stop: SentenceStop, before: SentenceStop?) {
        if (stopped) throw ProgramStopped()
        val call = calls.last()
        val condition = call.condition
        call.condition = null
        call.stop = stop
        val file = fileOf(stop.sourceFile)
        val from = lineAt(file, stop.span.start)
        val to = lineAt(file, (stop.span.endExclusive - 1).coerceAtLeast(stop.span.start))
        // The second sentence of a line belongs to the stop already made there.
        val sameLine = before != null && before.sourceFile == stop.sourceFile && before.span.start < stop.span.start && lineAt(file, before.span.start) == from
        val hit = if (sameLine) null else (from..to).map { Line(file, it) }.firstOrNull { it in breakpoints }
        val stepped = lock.withLock {
            when (step) {
                Step.RUN -> target?.let { it.file == file && it.line in from..to } == true
                Step.INTO -> true
                Step.OVER -> calls.size <= stepDepth
                Step.OUT -> calls.size < stepDepth
            }
        }
        if (!stepped && !pauseAsked && (hit == null || !holdsAt(hit, stop))) return
        pauseAsked = false
        lock.withLock { held = true }
        paused(Pause(calls.reversed().map { Frame(it.name, it.stop?.let(::place), it.stop, if (it === call) condition else null) }, hit))
        lock.withLock { while (held) released.await() }
        if (stopped) throw ProgramStopped()
    }

    private fun place(stop: SentenceStop): Line = fileOf(stop.sourceFile).let { Line(it, lineAt(it, stop.span.start)) }

    /** A program names its files from the folder of its first file. */
    private fun fileOf(sourceFile: String?): File =
        if (sourceFile == null || sourceFile == entry.name) entry.absoluteFile else File(entry.absoluteFile.parentFile, sourceFile)

    private fun lineAt(file: File, offset: Int): Int = lines.getOrPut(file) { runCatching { file.readText() }.getOrDefault("") }
        .let { text -> text.asSequence().take(offset).count { it == '\n' } }
}
