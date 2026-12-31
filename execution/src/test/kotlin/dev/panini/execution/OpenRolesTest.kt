package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** 2.3.18: the doer and the means of a passive stand in one case, and the speaker says which is meant (1.4.42, 1.4.54). */
class OpenRolesTest {
    private fun open(source: String) = PrakriyaScriptValidator.validate(source).filter { it.code == OpenRoles.CODE }

    @Test fun `a tool in a passive may be the doer or the means`() {
        val source = "नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ ।"
        val found = open(source).single()
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, found.severity)
        assertEquals("नौ + भिस्", found.offendingText)
        assertEquals(listOf("नौ + भिस् करण + भिस्", "नौ + भिस् कर्तृ + भिस्"), found.corrections.map { it.replacement })
        // Either way of saying it closes the sentence.
        found.corrections.forEach { said ->
            assertEquals(emptyList(), PrakriyaScriptValidator.validate(source.replaceRange(said.span.start, said.span.endExclusive, said.replacement)).map { it.code })
        }
    }

    @Test fun `inside a procedure too`() =
        assertEquals(1, open("वहन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् । नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ ॥").size)

    @Test fun `what the words settle is not named`() {
        listOf("राम + टा फल + सुँ खाद् + यक् + लट् + त ।", "राम + टा यन्त्र + टा करण + टा फल + सुँ खाद् + यक् + लट् + त ।", "राम + सुँ नौ + टा वस्त्र + अम् आङ् + नी + लट् + तिप् ।",
            "द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।", "अङ्क + सुँ एक + टा वृधुँ + णिच् + यक् + लोट् + त ।").forEach { assertEquals(emptyList(), open(it), it) }
    }

    @Test fun `no example program has one`() {
        val examples = generateSequence(java.io.File("").absoluteFile) { it.parentFile }.first { java.io.File(it, "examples").isDirectory }.resolve("examples")
        val passive = examples.walk().filter { it.extension == "pvm" }.map { it.readText() }.filter { "यक्" in it }.toList()
        assertTrue(passive.isNotEmpty())
        assertEquals(emptyList(), passive.flatMap(::open))
    }
}
