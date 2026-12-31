package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

class WordSourceTest {
    @Test fun `a word names the text it is read by and the word of the other`() {
        val line = " + सुँ वन + अम् गमॢँ + लट् + तिप् ।"
        fun told(word: String) = WordSource.at(word + line, 0)
        assertEquals("by the Aṣṭādhyāyī; for तात (उणादि 3.90) write तनुँ + उणादि(क्त)", told("तनुँ + क्त"))
        assertEquals("तात by the Uṇādipāṭha, 3.90", told("तनुँ + उणादि(क्त)"))
        assertEquals("वायु by the Uṇādipāṭha, 1.1", told("वा + उण्"))
        assertEquals("by the Aṣṭādhyāyī", told("पठँ + क्त"))
        assertEquals(null, told("राम"))
    }
}
