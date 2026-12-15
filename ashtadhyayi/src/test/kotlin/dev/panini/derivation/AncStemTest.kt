package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.*

/**
 * 7.1.70 (अच् half), 8.2.62 क्विन्प्रत्ययस्य कुः and 6.4.139 उद ईत् for stems recorded as formed from अञ्चुँ (01.0215).
 */
class AncStemTest {
    private fun form(stem: String, v: Vibhakti, n: Vacana, anc: Boolean = true) =
        SubantaEngine().derive(SubantaDerivationRequest(stem, v, n, Linga.PUMS,
            sourceDhatuId = if (anc) "01.0215" else null)).final.surface

    @Test fun `strong cases take num and the nominative singular takes ku`() {
        assertEquals("प्राङ्", form("प्राच्", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
        assertEquals("प्राञ्चौ", form("प्राच्", Vibhakti.PRATHAMA, Vacana.DVIVACANA))
        assertEquals("प्राञ्चः", form("प्राच्", Vibhakti.PRATHAMA, Vacana.BAHUVACANA))
        assertEquals("प्रत्यङ्", form("प्रत्यच्", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
        assertEquals("प्रत्यञ्चम्", form("प्रत्यच्", Vibhakti.DVITIYA, Vacana.EKAVACANA))
        assertEquals("उदञ्चौ", form("उदच्", Vibhakti.DVITIYA, Vacana.DVIVACANA))
        assertEquals("प्राचः", form("प्राच्", Vibhakti.DVITIYA, Vacana.BAHUVACANA))
    }

    @Test fun `uda it in the bha cases`() {
        assertEquals("उदीचः", form("उदच्", Vibhakti.DVITIYA, Vacana.BAHUVACANA))
        assertEquals("उदङ्", form("उदच्", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
    }

    private fun bha(stem: String, purva: String, v: Vibhakti, n: Vacana) =
        SubantaEngine().derive(SubantaDerivationRequest(stem, v, n, Linga.PUMS, sourceDhatuId = "01.0215",
            purvapadaUpadesha = purva)).final.surface

    @Test fun `acah and cau in the bha cases`() {
        assertEquals("प्रतीचः", bha("प्रत्यच्", "प्रति", Vibhakti.DVITIYA, Vacana.BAHUVACANA))
        assertEquals("दधीचा", bha("दध्यच्", "दधि", Vibhakti.TRTIYA, Vacana.EKAVACANA))
        assertEquals("मधूचे", bha("मध्वच्", "मधु", Vibhakti.CHATURTHI, Vacana.EKAVACANA))
        assertEquals("प्रत्यञ्चौ", bha("प्रत्यच्", "प्रति", Vibhakti.PRATHAMA, Vacana.DVIVACANA))
    }

    @Test fun `spelling alone gives no num`() {
        assertEquals("त्वचौ", form("त्वच्", Vibhakti.PRATHAMA, Vacana.DVIVACANA, anc = false))
    }
}
