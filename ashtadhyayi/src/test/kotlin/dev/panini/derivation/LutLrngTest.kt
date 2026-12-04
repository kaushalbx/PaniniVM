package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** लुट् (तास्, 2.4.85 डा रौ रसः) and लृङ् (स्य with अट्) for an aniṭ and a seṭ root. Forms follow the Siddhāntakaumudī. */
class LutLrngTest {
    private val engine = TingantaEngine()

    private fun first3(root: String, lakara: Lakara) = listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA)
        .joinToString(" ") { engine.derive(TingantaDerivationRequest(root, it, Purusha.PRATHAMA, lakara, pada = PadaType.PARASMAIPADA)).final.surface }

    @Test fun `lut`() {
        assertEquals("दाता दातारौ दातारः", first3("दा", Lakara.LUT))
        assertEquals("भविता भवितारौ भवितारः", first3("भू", Lakara.LUT))
    }

    @Test fun `lrng`() {
        assertEquals("अदास्यत् अदास्यताम् अदास्यन्", first3("दा", Lakara.LRNG))
        assertEquals("अभविष्यत् अभविष्यताम् अभविष्यन्", first3("भू", Lakara.LRNG))
    }
}
