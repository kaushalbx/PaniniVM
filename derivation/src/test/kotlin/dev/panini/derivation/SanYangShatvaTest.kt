package dev.panini.derivation

import dev.panini.core.PadaType
import kotlin.test.*

/** सन् and यङ् on any root (whole-root abhyāsa, 7.4.59 ff.), with इट् (7.2.35, 7.2.12) and ṣatva 8.3.59, 8.3.61, 8.3.112. */
class SanYangShatvaTest {
    private fun form(root: String, affix: String, pada: PadaType) = TingantaEngine().deriveExplicitSanadi(
        TingantaDerivationRequest(root, sanadiPratyayas = listOf(affix), pada = pada))

    @Test fun `san forms`() {
        assertEquals("बुभूषति", form("भू", "सन्", PadaType.PARASMAIPADA).final.surface)
        assertEquals("पिपक्षति", form("पच्", "सन्", PadaType.PARASMAIPADA).final.surface)
        assertEquals("पिपठिषति", form("पठँ", "सन्", PadaType.PARASMAIPADA).final.surface)
        assertEquals("सिसेविषते", form("षेवृँ", "सन्", PadaType.ATMANEPADA).final.surface)
        assertEquals("जिगमिषति", form("गमॢँ", "सन्", PadaType.PARASMAIPADA).final.surface)
        // 1.2.9 makes सन् kit, so 7.1.100 gives इर् and 8.2.77 lengthens it.
        val cikirsati = form("डुकृञ्", "सन्", PadaType.PARASMAIPADA)
        assertEquals("चिकीर्षति", cikirsati.final.surface, cikirsati.applications.map { it.sutra }.toString())
        assertEquals("जिगीषति", form("जि", "सन्", PadaType.PARASMAIPADA).final.surface)
    }

    @Test fun `abhyasa shatva only for stu (8_3_61), and sic in yang (8_3_112)`() {
        assertEquals("तुष्टूषति", form("ष्टुञ्", "सन्", PadaType.PARASMAIPADA).final.surface)
        val sisiksati = form("षिचँ", "सन्", PadaType.PARASMAIPADA)
        assertEquals("सिसिक्षति", sisiksati.final.surface)
        assertTrue(sisiksati.applications.any { it.sutra == "8.3.61" })
        val sesicyate = form("षिचँ", "यङ्", PadaType.ATMANEPADA)
        assertEquals("सेसिच्यते", sesicyate.final.surface)
        assertTrue(sesicyate.applications.any { it.sutra == "8.3.112" })
        assertEquals("बोभूयते", form("भू", "यङ्", PadaType.ATMANEPADA).final.surface)
    }

    private fun all(root: String, affix: String, pada: PadaType) =
        TingantaEngine().deriveAll(TingantaDerivationRequest(root, sanadiPratyayas = listOf(affix), pada = pada)).map { it.final.surface }.toSet()

    @Test fun `san on any consonant-initial root, with guna, 1_2_26 and 1_2_8`() {
        assertEquals(setOf("मुमुदिषते", "मुमोदिषते"), all("मुदँ", "सन्", PadaType.ATMANEPADA))
        assertEquals(setOf("रुरुदिषति"), all("रुदिँर्", "सन्", PadaType.PARASMAIPADA))
        assertEquals(setOf("पुस्फुटिषते", "पुस्फोटिषते"), all("स्फुटँ", "सन्", PadaType.ATMANEPADA))
        assertEquals(setOf("जिघत्सति"), all("अदँ", "सन्", PadaType.PARASMAIPADA)) // 2.4.37, 7.4.49
    }

    @Test fun `yang abhyasa (7_4_83 to 7_4_86)`() {
        val y = PadaType.ATMANEPADA
        assertEquals(setOf("पापच्यते"), all("डुपचँष्", "यङ्", y))
        assertEquals(setOf("पास्पर्ध्यते"), all("स्पर्धँ", "यङ्", y))
        assertEquals(setOf("बाभाम्यते"), all("भामँ", "यङ्", y))
        assertEquals(setOf("पनीपत्यते"), all("पतॢँ", "यङ्", y))
        assertEquals(setOf("जङ्गम्यते", "जंगम्यते"), all("गमॢँ", "यङ्", y))
        assertEquals(setOf("तन्तन्यते", "तंतन्यते"), all("तनुँ", "यङ्", y))
        assertEquals(setOf("दन्दह्यते"), all("दहँ", "यङ्", y))
        assertEquals(setOf("जञ्जभ्यते"), all("जभँ", "यङ्", y))
        assertEquals(setOf("कोकूयते"), all("कुङ्", "यङ्", y))
        assertFailsWith<IllegalArgumentException> { all("इखँ", "यङ्", y) }
    }
}
