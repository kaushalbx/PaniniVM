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
        assertEquals("जिगंसति", form("गमॢँ", "सन्", PadaType.PARASMAIPADA).final.surface)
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
}
