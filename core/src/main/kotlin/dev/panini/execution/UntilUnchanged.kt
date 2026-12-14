package dev.panini.execution

/** यङ् on कृ (3.1.22): a procedure applied again to its own result until the result stops changing. */
object UntilUnchanged {
    /** Applications after the first before the run is taken as never settling. */
    const val BOUND: Int = 1000
    const val CODE: String = "UNSETTLED"

    fun unsettled(): ExecutionDiagnostic = ExecutionDiagnostic(CODE,
        "फलं $BOUND वारं पुनः कृते अपि न स्थिरम्। (The result still changed after $BOUND applications, so it does not settle.)")
}
