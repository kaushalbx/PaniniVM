package dev.panini

import kotlin.test.Test
import kotlin.test.assertEquals

class FormatterTest {
    @Test fun `spacing becomes canonical and comments stay as written`() {
        val messy = "# keep   this  comment\nएक+सुँ   द्वि + औ इति सूची+सुँ असँ+लट्+तिप्।\n\n\n\n    सूची + अम्  गण् + णिच् + लोट् + सिप्    ।   \n"
        assertEquals("# keep   this  comment\nएक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n\n" +
            "    सूची + अम् गण् + णिच् + लोट् + सिप् ।\n", Formatter.format(messy))
    }

    @Test fun `formatting twice changes nothing more`() {
        val once = Formatter.format("फल+अम् मुद्र्+णिच्+लोट्+सिप् ॥")
        assertEquals(once, Formatter.format(once))
    }
}
