package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** 5.4.50 च्वि, 5.4.52 साति and 5.3.53 चरट्, with the Kāśikā's examples. */
class CviSatiCaratTest {
    private fun derives(stem: String, samjna: Samjna, expected: String, vararg sutras: String) {
        val result = TaddhitaEngine().derive(stem, samjna)
        assertEquals(expected, result.final.surface, stem)
        sutras.forEach { sutra -> assertTrue(result.applications.any { it.sutra == sutra }, "$stem: $sutra") }
    }

    @Test fun `च्वि makes a final अ or आ ई and lengthens a final इ or उ`() {
        derives("शुक्ल", Samjna.CVI, "शुक्ली", "5.4.50", "7.4.32")
        derives("खट्वा", Samjna.CVI, "खट्वी", "5.4.50", "7.4.32")
        derives("शुचि", Samjna.CVI, "शुची", "5.4.50", "7.4.26")
        derives("पटु", Samjna.CVI, "पटू", "5.4.50", "7.4.26")
    }

    @Test fun `साति says wholly`() {
        derives("अग्नि", Samjna.SATI, "अग्निसात्", "5.4.52")
        derives("उदक", Samjna.SATI, "उदकसात्", "5.4.52")
        derives("भस्मन्", Samjna.SATI, "भस्मसात्", "5.4.52", "8.2.7")
    }

    @Test fun `तयप् says of how many parts a whole is`() {
        derives("त्रि", Samjna.AVAYAVA, "त्रितय", "5.2.42")
        derives("पञ्चन्", Samjna.AVAYAVA, "पञ्चतय", "5.2.42", "8.2.7")
        derives("चतुर्", Samjna.AVAYAVA, "चतुष्टय", "5.2.42", "8.3.101", "8.4.41")
    }

    @Test fun `their feminines take ङीप्`() {
        for ((stem, affix, expected) in listOf(Triple("पञ्चतय", "तयप्", "पञ्चतयी"), Triple("आढ्यचर", "चरट्", "आढ्यचरी"))) {
            val result = StriPratyayaEngine().derive(StriPratyayaRequest(stem, Samjna.NIP, sourceSuffixUpadeshas = setOf(affix)))
            assertEquals(expected, result.final.surface)
            assertTrue(result.applications.any { it.sutra == "4.1.15" })
        }
    }

    @Test fun `चरट् says formerly so`() = derives("आढ्य", Samjna.CARAT, "आढ्यचर", "5.3.53")
}
