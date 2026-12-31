package dev.panini.execution

import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.*

/** 3.1.27 in sentences: असूयति, and its passive, which has the यक् of 3.1.67 as well. */
class KandvadiVerbsTest {
    private fun said(source: String) = PvmUktiSadhaka().certify("$source ।").joinToString(" ") { it.surface }

    @Test fun `the root is said with its own yak`() {
        assertEquals("दुर्जनः सज्जनाय असूयति", said("दुर्जन + सुँ सज्जन + ङे असु + यक् + लट् + तिप्"))
        assertEquals("मृगः शृङ्गम् कण्डूयते", said("मृग + सुँ शृङ्ग + अम् कण्डूञ् + यक् + लट् + त"))
        assertEquals("गुणी महीयते", said("गुणिन् + सुँ महीङ् + यक् + लट् + त"))
    }

    @Test fun `participles and verbal nouns of such a root`() {
        assertEquals("असूयन् जनः", said("असु + यक् + शतृ + सुँ जन + सुँ असँ + लट् + तिप्").removeSuffix(" अस्ति"))
        assertEquals("कण्डूयित्वा", said("कण्डूञ् + यक् + क्त्वा गमॢँ + लट् + तिप्").substringBefore(" "))
    }

    @Test fun `the passive takes the other yak`() {
        assertEquals("गात्रम् कण्डूय्यते", said("गात्र + सुँ कण्डूञ् + यक् + यक् + लट् + त"))
        val passive = PaniniParser().parse("शृङ्ग + सुँ कण्डूञ् + यक् + यक् + लट् + त ।")
        assertTrue(((passive.body as dev.panini.vyakaranam.ast.Invocation).vakya as dev.panini.vyakaranam.ast.AkhyataVakya).tinganta.isKarmani)
        // After any other root the one यक् is that of the passive, as before.
        assertEquals("ग्रामः गम्यते", said("ग्राम + सुँ गमॢँ + यक् + लट् + त"))
    }
}
