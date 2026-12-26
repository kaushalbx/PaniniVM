package dev.panini.execution

import dev.panini.vyakaranam.ast.DocumentSourceSpan

/**
 * Watches a program as it runs ([ExecutionScope.observer]): a debugger holds it before a sentence, a test runner hears each
 * भवेत् check. It is called on the program's own thread, so a call that waits holds the program there.
 */
interface ExecutionObserver {
    /** The sentence at [stop] is about to run. */
    fun beforeSentence(stop: SentenceStop) {}

    /** A यावत् loop is about to judge its condition again, from its second turn on: the first follows [beforeSentence]. */
    fun beforeCondition(stop: SentenceStop) {}

    /** The condition of a यदि or a यावत् was judged. */
    fun conditionJudged(condition: JudgedCondition) {}

    /** A declared procedure is entered; [procedureLeft] follows however it ends. */
    fun procedureEntered(name: String) {}

    fun procedureLeft(name: String) {}

    /** A भवेत् check of the program itself was judged. True lets the program go on past one that does not hold. */
    fun checked(check: ProgramCheck): Boolean = false
}

/** A sentence about to run: its file as the project names it (null for a script run from text), its place there, and what is known. */
class SentenceStop(val sourceFile: String?, val span: DocumentSourceSpan, private val readValues: () -> Map<String, SanskritValue>,
    private val changeValue: (String, SanskritValue) -> Boolean = { _, _ -> false }) {
    private var read: Map<String, SanskritValue>? = null

    /** The names in reach and their values, the latest result as फल. Read while the program is held. */
    val values: Map<String, SanskritValue> @Synchronized get() = read ?: readValues().also { read = it }

    /**
     * Gives [name] the value [value] before the program goes on. False, and nothing changes, for फल and for a name its
     * loop or call gave: an input or a member is what it was given.
     */
    @Synchronized fun change(name: String, value: SanskritValue): Boolean = changeValue(name, value).also { if (it) read = null }
}

/** A condition that was judged, with every clause च or वा joins to it, and whether it held. */
data class JudgedCondition(val sourceFile: String?, val span: DocumentSourceSpan?, val text: String, val held: Boolean)

/** A भवेत् check that was judged: where it is, and why it does not hold, or null where it does. */
data class ProgramCheck(val sourceFile: String?, val span: DocumentSourceSpan?, val text: String, val failure: String?) {
    val holds: Boolean get() = failure == null
}

/** Thrown by an observer to end the program where it stands. No sentence of the program can take it for its own failure. */
class ProgramStopped : Error("The program was stopped.")
