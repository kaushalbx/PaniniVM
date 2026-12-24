package dev.panini.execution

/**
 * The thread a program is interpreted on. One call of a procedure takes many frames of the interpreter, so on the host's ordinary
 * stack a recursion ended near a hundred deep, sooner or later by how warm the JVM was. A program has a stack of its own.
 */
internal object ProgramStack {
    /** Room for over a thousand calls. A runaway recursion still ends, as a failure, in a few seconds; at 64 MB it used up a 1 GB heap. */
    private const val BYTES = 16L shl 20

    private class ProgramThread(task: Runnable) : Thread(null, task, "pvm-program", BYTES) { init { isDaemon = true } }

    /** Runs [block] on a program's stack and waits for it; inside a program it runs where it is. */
    fun <T> run(block: () -> T): T {
        if (Thread.currentThread() is ProgramThread) return block()
        val folder = Documents.current()
        var outcome: Result<T>? = null
        val thread = ProgramThread { outcome = runCatching { Documents.within(folder, block) } }
        thread.start()
        var interrupted = false
        while (true) try { thread.join(); break } catch (_: InterruptedException) { interrupted = true; thread.interrupt() }
        if (interrupted) Thread.currentThread().interrupt()
        return outcome!!.getOrThrow()
    }
}
