package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** A procedure that declares two parameters folds a list: it takes the accumulator, then the member. */
class ProcedureFoldTest {
    private val list = "पञ्चन् + जस् एक + सुँ चतुर् + जस् द्वि + औ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    private val sum = "योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "सञ्चित + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥\n"

    private fun shown(source: String): String {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.filterIsInstance<ExecutionResult.Failure>().toString())
        return assertIs<ExecutionResult.Success>(results.last()).value
    }

    @Test fun `fold sums by a two-parameter procedure`() {
        assertEquals("द्वादश", shown(sum + list + "दत्त + अम् योग + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।"))
    }

    @Test fun `the first value is said with आरभ्य, and the dative is warned about`() {
        val from = "दत्त + अम् योग + टा शून्य + ङसिँ आङ् + रभँ + ल्यप् सम् + क्षिपँ + लोट् + सिप् ।"
        assertEquals("द्वादश", shown(sum + list + from))
        assertEquals("द्वादश", shown(sum + list + "शून्य + ङसिँ आङ् + रभँ + ल्यप् दत्त + अम् योग + टा सम् + क्षिपँ + लोट् + सिप् ।"))
        assertEquals("पञ्चदश", shown(sum + list + from.replace("शून्य + ङसिँ", "त्रि + भ्यस्")))
        assertEquals("दत्तं योगेन शून्याद् आरभ्य सङ्क्षिप", PvmUktiSadhaka().sadhayaLine(from).trimEnd('।', ' ', '\n'))
        fun warned(source: String) = PrakriyaScriptValidator.validate(sum + list + source).filter { it.code == OlderFrames.FOLD_START }
        assertEquals(emptyList(), warned(from))
        assertEquals(emptyList(), warned(from.replace("शून्य + ङसिँ", "त्रि + भ्यस्")))
        val older = "दत्त + अम् योग + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।"
        assertEquals("शून्य + ङसिँ आङ् + रभँ + ल्यप्", warned(older).single().replacement)
    }

    @Test fun `the accumulator comes first and the member second`() {
        val latest = "नवीन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सञ्चित + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "फल + सुँ सदस्य + सुँ असँ + लट् + तिप् ॥\n"
        assertEquals("द्वि", shown(latest + list + "दत्त + अम् नवीन + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।"))
    }

    @Test fun `a one-parameter procedure cannot fold`() {
        val unary = "द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥\n"
        val failure = PaniniVM().evalScript(unary + list + "दत्त + अम् द्विगुण + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।")
            .filterIsInstance<ExecutionResult.Failure>().single()
        assertTrue("declares 1 parameter(s) but the action passes 2" in failure.message, failure.message)
    }
}
