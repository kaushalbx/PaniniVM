package dev.panini

import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ReplTest {
    private fun session(vararg lines: String): List<String> {
        val bytes = ByteArrayOutputStream()
        Repl.run((lines.joinToString("\n") + "\n:quit\n").byteInputStream(Charsets.UTF_8).bufferedReader(Charsets.UTF_8),
            PrintStream(bytes, true, "UTF-8"))
        return bytes.toString(Charsets.UTF_8).split("पवम्> ", "   …> ").map { it.trim() }.filter { it.isNotEmpty() }.drop(1)
    }

    @Test fun `each entry shows its own result and keeps the names before it`() {
        assertEquals(listOf("= [एक, द्वि, त्रि]", "= त्रीणि", "त्रीणि"), session(
            "एक + सुँ द्वि + औ त्रि + जस् इति सूची + सुँ असँ + लट् + तिप् ।",
            "सूची + अम् गण् + णिच् + लोट् + सिप् ।",
            "फल + अम् मुद्र् + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `a procedure waits for its end and a failed entry is forgotten`() {
        val shown = session(
            "द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।",
            "प्रथम + टाप् + अम् सङ्ख्या + अम् द्वि + औट् च गुण + णिच् + लोट् + सिप् ॥",
            "पञ्चन् + अम् द्विगुण + टा डुकृञ् + उ + लोट् + सिप् ।",
            "पञ्चन् + शस् द्विगुण + टा डुकृञ् + उ + लोट् + सिप् ।")
        assertTrue(shown.first().startsWith("Error:"), shown.toString())
        assertEquals("= दश", shown.last())
    }

    @Test fun `a sentence ends at the danda and a block at its close`() {
        assertTrue(Repl.complete("सूची + अम् गण् + णिच् + लोट् + सिप् ।"))
        assertFalse(Repl.complete("द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।"))
        assertTrue(Repl.complete("द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nफल ॥"))
    }
}
