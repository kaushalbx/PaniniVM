package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** A field read that begins a ततः chain sees the values of the procedure call it runs in. */
class ProcedureFieldReadSequenceTest {
    @Test fun `a popped list's remainder is read and stored inside a procedure`() {
        val source = """
            राशि + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् राशि + ङि नि + क्षिप् + क्त्वा राशि + ङि स्था + णिच् + लोट् + सिप् ।
            सप्तन् + शस् राशि + ङि नि + क्षिप् + क्त्वा राशि + ङि स्था + णिच् + लोट् + सिप् ।
            निर्गम + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            राशि + अम् निस् + हृ + लोट् + सिप् ततः फल + अम् निष्कासन + ङि स्था + णिच् + लोट् + सिप् ।
            निष्कासन + मतुप् + ङस् शेषसूची + अम् ग्रहँ + श्ना + लोट् + सिप् ततः फल + अम् राशि + ङि स्था + णिच् + लोट् + सिप् ॥
            निर्गम + टा डुकृञ् + उ + लोट् + सिप् ।
            राशि + अम् मुद्र् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals("[पञ्चन्]", (results.last() as ExecutionResult.Success).value)
    }
}

/** ऋण compounds render as one word: ऋण + the declined magnitude, joined by sandhi. */
class NegativeNumeralRenderingTest {
    @Test fun `debts render as compounds`() {
        val sadhaka = PvmUktiSadhaka()
        assertEquals("ऋणत्रीणि मुद्रय ।", sadhaka.sadhayaLine("ऋण-त्रि + शस् मुद्र् + णिच् + लोट् + सिप् ।"))
        assertEquals("ऋणैकं मुद्रय ।", sadhaka.sadhayaLine("ऋण-एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"))
    }
}
