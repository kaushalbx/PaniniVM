package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class SyntaxErrorCodeTest {
    @Test fun `a sentence that cannot be read fails with a code and does not throw`() {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().eval("एक + अम् मुद्र् +"))
        assertEquals("SYNTAX_ERROR", failure.diagnostic?.code)
    }
}
