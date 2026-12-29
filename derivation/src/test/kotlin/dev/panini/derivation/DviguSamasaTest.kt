package dev.panini.derivation

import dev.panini.analysis.SamasaPada
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Dedicated test suite for Dvigu compound derivations (Pāṇini 2.1.51 - 2.1.52).
 */
class DviguSamasaTest {

    private val engine = SamasaEngine()

    @Test
    fun `test tribhuvanam derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("त्रि", Vibhakti.PRATHAMA),
                SamasaPada("भुवन", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        assertEquals("त्रिभुवनम्", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "2.1.52" })
    }

    @Test
    fun `a dvigu whose second member ends in a is feminine (vartika on 2_4_17)`() {
        val result = engine.derive(
            listOf(
                SamasaPada("त्रि", Vibhakti.PRATHAMA),
                SamasaPada("लोक", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        assertEquals("त्रिलोकी", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "2.1.52" })
    }

    /** 8.3.41 (Kāśikā: चतुष्कपालम्), 8.3.15 with 8.3.36, and 8.2.39 with 8.4.55 at the end of the numeral. */
    @Test
    fun `the end of a numeral meets the next member by the tripadi`() {
        for ((numeral, second, form) in listOf(Triple("चतुर्", "पथ", "चतुष्पथम्"), Triple("चतुर्", "कोण", "चतुष्कोणम्"),
            Triple("चतुर्", "शाल", "चतुःशालम्"), Triple("षष्", "कपाल", "षट्कपालम्"), Triple("षष्", "रस", "षड्रसम्")))
            assertEquals(form, engine.derive(listOf(SamasaPada(numeral, Vibhakti.PRATHAMA), SamasaPada(second, Vibhakti.PRATHAMA)), SamasaType.DVIGU, Linga.NAPUMSAKA).final.surface)
    }

    /** निर्दुर्बहिराविश्चतुर्प्रादुस् (Kāśikā on 8.3.41). */
    @Test
    fun `the listed words take ṣ before ku and pu`() {
        for ((first, second, form) in listOf(Triple("बहिस्", "कृत", "बहिष्कृत"), Triple("आविस्", "कृत", "आविष्कृत"), Triple("प्रादुस्", "कृत", "प्रादुष्कृत"),
            Triple("बहिस्", "पीत", "बहिष्पीत"), Triple("बहिस्", "गत", "बहिर्गत"), Triple("आविस्", "भूत", "आविर्भूत")))
            assertEquals(form, SandhiEngine().joinSamasaMembers(first, second).final.surface)
    }

    @Test
    fun `test caturyugam derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("चतुर्", Vibhakti.PRATHAMA),
                SamasaPada("युग", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        assertEquals("चतुर्युगम्", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "2.1.52" })
    }

    @Test
    fun `test pancapatram derivation`() {
        val result = engine.derive(
            listOf(
                SamasaPada("पञ्च", Vibhakti.PRATHAMA),
                SamasaPada("पात्र", Vibhakti.PRATHAMA),
            ),
            SamasaType.DVIGU,
        )
        assertEquals("पञ्चपात्रम्", result.final.surface)
        assertTrue(result.applications.any { it.sutra == "2.1.52" })
    }
}
