package dev.panini.execution

import dev.panini.core.Linga
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.Test
import kotlin.test.assertEquals

/** A perfect participle in क्वसु (3.2.107) written segmented, in every case. */
class KvasuRenderingTest {
    private val renderer = PvmUktiSadhaka()
    private fun render(source: String, linga: Linga = Linga.PUMS) = renderer.sadhayaSubanta(
        PaniniParser().parse("$source ।").grammaticalVakyas().single().padas.filterIsInstance<SubantaPada>().single(), linga)

    @Test fun `kvasu stems decline from their root`() {
        assertEquals("जग्मिवान्", render("गम् + क्वसुँ + सुँ"))
        assertEquals("जग्मिवांसम्", render("गम् + क्वसुँ + अम्"))
        assertEquals("जग्मुषः", render("गम् + क्वसुँ + शस्"))
        assertEquals("जग्मुषा", render("गम् + क्वसुँ + टा"))
        assertEquals("जग्मिवद्भिः", render("गम् + क्वसुँ + भिस्"))
        assertEquals("निन्युषे", render("नी + क्वसुँ + ङे"))
        assertEquals("शुश्रुवुषाम्", render("श्रु + क्वसुँ + आम्"))
        assertEquals("पेचिवत्सु", render("पच् + क्वसुँ + सुप्"))
        assertEquals("जग्मिवत्", render("गम् + क्वसुँ + सुँ", Linga.NAPUMSAKA))
        assertEquals("जग्मुषी", render("गम् + क्वसुँ + सुँ", Linga.STRI))
        assertEquals("जग्मुष्या", render("गम् + क्वसुँ + टा", Linga.STRI))
        assertEquals("कृतवती", render("कृ + क्तवतुँ + सुँ", Linga.STRI))
    }
}
