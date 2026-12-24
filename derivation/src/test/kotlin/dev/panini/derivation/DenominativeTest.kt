package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** 3.1.11 कर्तुः क्यङ्: a stem naming what the agent behaves like takes क्यङ्, becomes a root (3.1.32) and is conjugated in the ātmanepada. */
class DenominativeTest {
    private fun forms(stem: String, lakara: Lakara) = TingantaEngine().deriveAll(TingantaDerivationRequest(stem, Vacana.EKAVACANA, Purusha.PRATHAMA, lakara,
        pada = PadaType.ATMANEPADA, sanadiPratyayas = listOf("क्यङ्"))).map { it.final.surface }

    @Test fun `the Kāśikā's श्येनायते and the forms PVM writes`() {
        assertEquals(listOf("श्येनायते"), forms("श्येन", Lakara.LAT))
        assertEquals(listOf("सङ्ख्यायताम्"), forms("सङ्ख्या", Lakara.LOT))
        assertEquals(listOf("शब्दायताम्"), forms("शब्द", Lakara.LOT))
    }

    @Test fun `the trace shows 3_1_11, the lengthening of 7_4_25 and 3_1_32`() {
        val sutras = TingantaEngine().derive(TingantaDerivationRequest("श्येन", lakara = Lakara.LAT, pada = PadaType.ATMANEPADA,
            sanadiPratyayas = listOf("क्यङ्"))).applications.map { it.sutra }
        assertTrue(listOf("3.1.11", "7.4.25", "3.1.32").all { it in sutras }, sutras.toString())
        assertTrue("7.2.118" !in sutras, "क्यङ् is no taddhita, so no vṛddhi: $sutras")
    }
}
