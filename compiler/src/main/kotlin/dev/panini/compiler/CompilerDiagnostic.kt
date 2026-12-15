package dev.panini.compiler

internal enum class CompilerUnsupportedKind {
    INVOCATION,
    CONDITIONAL,
    REPETITION,
    LOOP,
    PIPELINE,
    PROCEDURE,
    IR_VALIDATION,
    /** The source itself is ungrammatical or ill-formed: a typed semantic diagnostic, not a missing feature. */
    INVALID_SOURCE,
    UNKNOWN,
}

internal class CompilerUnsupportedException(
    val kind: CompilerUnsupportedKind,
    val source: String,
    detail: String,
    val diagnostic: dev.panini.execution.ExecutionDiagnostic? = null,
    /** No operation of the dhātu fits the sentence: a failure the interpreter meets only when it runs the sentence. */
    val unresolvedAction: Boolean = false,
) : IllegalArgumentException("[$kind] $detail Source: ${source.trim()}")

internal object CompilerFailureClassifier {
    fun classify(error: Throwable): CompilerUnsupportedKind = when (error) {
        is CompilerUnsupportedException -> error.kind
        else -> when {
            error.message.orEmpty().startsWith("IR ") -> CompilerUnsupportedKind.IR_VALIDATION
            else -> CompilerUnsupportedKind.UNKNOWN
        }
    }
}
