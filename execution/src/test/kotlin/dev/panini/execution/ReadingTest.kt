package dev.panini.execution

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.core.Karaka
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** Sentences whose reading turns on what a word means or on a word left unsaid. */
class ReadingTest {
    private fun karaka(sentence: String, word: String): Karaka? = requireNotNull(VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse("$sentence ।"))).frames
        .flatMap { it.relations }.singleOrNull { it.participant.pada.sourceText.filterNot(Char::isWhitespace) == word }?.let { (it.resolution as? FrameKarakaResolution.Resolved)?.karaka }?.takeIf { it != Karaka.ANIRDHARITA }

    @Test fun `a reason is no tool`() {
        assertNull(karaka("पथिक + सुँ लोभ + टा पङ्क + ङि पतॢँ + लङ् + तिप्", "लोभ+टा"))
        assertEquals(Karaka.KARANA, karaka("पथिक + सुँ दण्ड + टा सर्प + अम् हनँ + लङ् + तिप्", "दण्ड+टा"))
        // Something can be won by courage, but not by greed that one falls through.
        assertEquals(Karaka.KARANA, karaka("राजन् + सुँ धैर्य + टा शत्रु + अम् जि + लट् + तिप्", "धैर्य+टा"))
    }

    @Test fun `a quality is not left behind and a village is`() {
        assertNull(karaka("विनय + ङसिँ पात्रता + अम् या + लट् + तिप्", "विनय+ङसिँ"))
        assertEquals(Karaka.APADANA, karaka("ग्राम + ङसिँ नगर + अम् या + लट् + तिप्", "ग्राम+ङसिँ"))
    }

    @Test fun `a limb is the means of a causative and a person is made to act`() {
        assertEquals(Karaka.KARANA, karaka("गज + सुँ शुण्डा + टा वृक्ष + अम् उद् + मूलँ + णिच् + लट् + तिप्", "शुण्डा+टा"))
        assertEquals(Karaka.KARTR, karaka("राजन् + सुँ देवदत्त + टा ओदन + अम् डुपचँष् + णिच् + लट् + तिप्", "देवदत्त+टा"))
    }

    @Test fun `a sentence without a verb has being understood`() {
        assertEquals(Karaka.KARTR, karaka("विद्या + सुँ मित्र + सुँ प्रवास + ङि", "विद्या+सुँ"))
        assertEquals(Karaka.ADHIKARANA, karaka("विद्या + सुँ मित्र + सुँ प्रवास + ङि", "प्रवास+ङि"))
    }

    @Test fun `what ought to be done is a statement where no program can do it`() {
        assertEquals("अतिथिः सर्वदा पूजनीयः", PvmUktiSadhaka().certify("अतिथि + सुँ सर्वदा पूजँ + णिच् + अनीयर् + सुँ ।").joinToString(" ") { it.surface })
        // Placing is work a program does, so it must say where.
        assertFailsWith<Exception> { PaniniParser().parse("फल + सुँ स्था + णिच् + तव्यत् + सुँ ।") }
    }

    @Test fun `the dative before a gerund goes with the giving`() =
        assertEquals(Karaka.SAMPRADANA, karaka("पितृ + सुँ पुत्र + ङे पुस्तक + अम् डुक्रीञ् + क्त्वा डुदाञ् + लट् + तिप्", "पुत्र+ङे"))

    @Test fun `two right readings are both shown with a way to write each`() {
        val problem = assertFailsWith<PvmSemanticException> { karaka("बालक + सुँ पठ् + तुमुँन् वेद + अम् गमॢँ + लट् + तिप्", "वेद+अम्") }.message.orEmpty()
        assertTrue("1: " in problem && "2: " in problem, problem)
        // The first way out is a sentence with one reading: वेदस्य पठनाय गच्छति.
        val written = problem.substringAfter("1: ").substringAfter("write ").substringBefore(". 2: ")
        assertEquals("बालकः वेदस्य पठनाय गच्छति", PvmUktiSadhaka().certify("बालक + सुँ $written ।").joinToString(" ") { it.surface })
        assertFailsWith<PvmSemanticException> { karaka("अस्मद् + सुँ युष्मद् + अम् दृशिँर् + तुमुँन् आङ् + गमॢँ + क्त + सुँ", "अस्मद्+सुँ") }
    }
}
