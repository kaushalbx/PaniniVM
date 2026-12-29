package dev.panini.vyakaranam.parser

import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AffixSpellingHintTest {
    private val parser = PaniniParser()

    @Test fun `an affix without its nasal vowel is named with its upadesha`() {
        for ((source, right) in listOf("वृक्ष + ङसि पत्र + जस् पतॢँ + लट् + झि ।" to "ङसिँ", "पठ् + तुमुन् गम् + लोट् + सिप् ।" to "तुमुँन्",
            "राम + सु पुस्तक + अम् पठँ + लट् + तिप् ।" to "सुँ", "गृह + ङसिँ राम + सुँ निर् + गमॢँ + लट् + तिप् ।" to "निस्")) {
            val errors = parser.validate(source)
            assertTrue(errors.isNotEmpty(), source)
            assertContains(errors.joinToString { it.message }, "write '$right'")
        }
    }

    @Test fun `other errors carry no such hint`() {
        assertFalse(parser.validate("एक + अम् + + मुद्र् + णिच् + लोट् + सिप् ।").any { "write '" in it.message })
    }
}
