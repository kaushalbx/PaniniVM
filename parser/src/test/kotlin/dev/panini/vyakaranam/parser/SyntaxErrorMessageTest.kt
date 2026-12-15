package dev.panini.vyakaranam.parser

import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class SyntaxErrorMessageTest {
    private val parser = PaniniParser()
    private fun first(source: String) = parser.validate(source).first()

    @Test fun `an unknown character is named`() {
        assertContains(first("एक + अम् @ मुद्र् + णिच् + लोट् + सिप् ।").message, "अज्ञातं चिह्नम् '@'")
    }

    @Test fun `an unfinished sentence is called incomplete`() {
        assertEquals("वाक्यम् अपूर्णम् अस्ति। (The sentence is incomplete)", first("एक + अम् मुद्र् +").message)
    }

    @Test fun `a misplaced word is quoted as it was written`() {
        val error = first("एक + अम् + + मुद्र् + णिच् + लोट् + सिप् ।")
        assertEquals("+", error.offendingText)
        assertContains(error.message, "'+' अत्र न युज्यते")
    }
}
