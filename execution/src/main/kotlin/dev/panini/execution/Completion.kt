package dev.panini.execution

/** How one piece of a program ended. Every executor decides what runs next from this alone. */
internal enum class Completion {
    /** It ran to its end, so what follows it runs. */
    NORMAL,
    /** तिष्ठ: the nearest loop ends. */
    LEFT_LOOP,
    /** फलम् … अस्ति: the procedure ends with its result. */
    RETURNED,
    /** विरम: the script ends. */
    HALTED,
    /** It could not be done; an enclosing अन्यथा may take over. */
    FAILED,
    /** It waits for the host's permission. */
    SUSPENDED,
}

internal val ExecutionResult.completion: Completion
    get() = when (this) {
        is ExecutionResult.Success -> when (controlSignal) {
            null -> Completion.NORMAL
            ExecutionControlSignal.BREAK_LOOP -> Completion.LEFT_LOOP
            ExecutionControlSignal.RETURN_PROCEDURE -> Completion.RETURNED
            ExecutionControlSignal.HALT_SCRIPT -> Completion.HALTED
        }
        is ExecutionResult.Failure, is ExecutionResult.Ambiguous, is ExecutionResult.NeedsInput -> Completion.FAILED
        is ExecutionResult.NeedsApproval, is ExecutionResult.NeedsAcceptance -> Completion.SUSPENDED
    }

/** The first result that did not end normally decides for the whole list. */
internal val List<ExecutionResult>.completion: Completion
    get() = firstOrNull { it.completion != Completion.NORMAL }?.completion ?: Completion.NORMAL

/** Whether what follows must not run. */
internal val List<ExecutionResult>.endsEarly: Boolean get() = completion != Completion.NORMAL

/** What a result that could not be done says of it. */
internal fun ExecutionResult.faultMessage(): String = when (this) {
    is ExecutionResult.Failure -> message
    is ExecutionResult.Ambiguous -> message
    is ExecutionResult.NeedsInput -> message
    else -> ""
}
