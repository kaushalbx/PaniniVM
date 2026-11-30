package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** हन् and the nasal-final roots: 6.4.36, 6.4.37, 6.4.98, 6.4.101, 7.3.54, 7.3.55. */
class HantiAndAnunasikaRootsTest {
    private val engine = TingantaEngine()

    private fun paradigm(root: String, gana: DhatuGana, lakara: Lakara, pada: PadaType = PadaType.PARASMAIPADA) =
        Purusha.entries.map { p -> Vacana.entries.map { v ->
            engine.derive(TingantaDerivationRequest(dhatu = root, gana = gana, vacana = v, purusha = p, lakara = lakara, pada = pada)).final.surface
        } }

    @Test
    fun `han present takes anunasika lopa before halaadi nit and upadha lopa before ajaadi`() {
        assertEquals(listOf(listOf("हन्ति", "हतः", "घ्नन्ति"), listOf("हंसि", "हथः", "हथ"), listOf("हन्मि", "हन्वः", "हन्मः")),
            paradigm("हन्", DhatuGana.ADADI, Lakara.LAT))
    }

    @Test
    fun `han imperative gives jahi and ghnantu`() {
        assertEquals(listOf(listOf("हन्तु", "हताम्", "घ्नन्तु"), listOf("जहि", "हतम्", "हत"), listOf("हनानि", "हनाव", "हनाम")),
            paradigm("हन्", DhatuGana.ADADI, Lakara.LOT))
    }

    @Test
    fun `han imperfect gives aghnan`() {
        assertEquals(listOf("अहन्", "अहताम्", "अघ्नन्"), paradigm("हन्", DhatuGana.ADADI, Lakara.LANG).first())
    }

    @Test
    fun `han perfect takes gha after the abhyasa by 7_3_55`() {
        val forms = paradigm("हन्", DhatuGana.ADADI, Lakara.LIT)
        assertEquals(listOf("जघान", "जघ्नतुः", "जघ्नुः"), forms[0])
        assertEquals(listOf("जघन्थ", "जघ्नथुः", "जघ्न"), forms[1])
        assertEquals(listOf("जघन", "जघ्निव", "जघ्निम"), forms[2])
        val dual = engine.derive(TingantaDerivationRequest(dhatu = "हन्", gana = DhatuGana.ADADI, vacana = Vacana.DVIVACANA,
            purusha = Purusha.PRATHAMA, lakara = Lakara.LIT, pada = PadaType.PARASMAIPADA)).applications.map { it.sutra }
        assertTrue(dual.containsAll(listOf("6.4.98", "7.3.55")), dual.toString())
    }

    @Test
    fun `gam khan and jan drop the upadha before an ajaadi kit perfect ending`() {
        assertEquals(listOf("जगाम", "जग्मतुः", "जग्मुः"), paradigm("गम्", DhatuGana.BHVADI, Lakara.LIT).first())
        assertEquals(listOf("चखान", "चख्नतुः", "चख्नुः"), paradigm("खन्", DhatuGana.BHVADI, Lakara.LIT).first())
        assertEquals(listOf("जज्ञे", "जज्ञाते", "जज्ञिरे"), paradigm("जन्", DhatuGana.DIVADI, Lakara.LIT, PadaType.ATMANEPADA).first())
    }

    @Test
    fun `a vikarana or nic between root and ending keeps the root whole`() {
        assertEquals(listOf("गच्छति", "गच्छतः", "गच्छन्ति"), paradigm("गम्", DhatuGana.BHVADI, Lakara.LAT).first())
        assertEquals("गमिष्यन्ति", paradigm("गम्", DhatuGana.BHVADI, Lakara.LRT)[0][2])
    }

    @Test
    fun `second person imperative follows 6_4_101 rather than the gana`() {
        listOf(
            Triple("अद्", DhatuGana.ADADI, "अद्धि"), Triple("विद्", DhatuGana.ADADI, "विद्धि"), Triple("दुह्", DhatuGana.ADADI, "दुग्धि"),
            Triple("या", DhatuGana.ADADI, "याहि"), Triple("इ", DhatuGana.ADADI, "इहि"),
            Triple("हु", DhatuGana.JUHOTYADI, "जुहुधि"), Triple("दा", DhatuGana.JUHOTYADI, "देहि"), Triple("भी", DhatuGana.JUHOTYADI, "बिभीहि"),
            Triple("शक्", DhatuGana.SVADI, "शक्नुहि"), Triple("सु", DhatuGana.SVADI, "सुनु"), Triple("भू", DhatuGana.BHVADI, "भव"),
            Triple("क्री", DhatuGana.KRYADI, "क्रीणीहि"), Triple("कृ", DhatuGana.TANADI, "कुरु"),
        ).forEach { (root, gana, expected) ->
            assertEquals(expected, engine.derive(TingantaDerivationRequest(dhatu = root, gana = gana, vacana = Vacana.EKAVACANA,
                purusha = Purusha.MADHYAMA, lakara = Lakara.LOT, pada = PadaType.PARASMAIPADA)).final.surface, root)
        }
    }

    @Test
    fun `nasal-final anudattopadesha roots lose the nasal before kta and ktin`() {
        val krdanta = KrdantaEngine()
        mapOf("गम्" to listOf("गत", "गति"), "हन्" to listOf("हत", "हति"), "मन्" to listOf("मत", "मति"),
            "रम्" to listOf("रत", "रति"), "नम्" to listOf("नत", "नति")).forEach { (root, expected) ->
            assertEquals(expected, listOf(Samjna.KTA, Samjna.KTIN).map { krdanta.derive(KrdantaDerivationRequest(root, it)).final.surface }, root)
        }
        assertEquals("घात", krdanta.derive(KrdantaDerivationRequest("हन्", Samjna.GHAN)).final.surface)
    }

    private val krdanta = KrdantaEngine()
    private fun krt(root: String, samjna: Samjna) = krdanta.derive(KrdantaDerivationRequest(root, samjna)).final.surface

    @Test
    fun `jan san and khan take aa before a jhalaadi kit affix by 6_4_42`() {
        assertEquals(listOf("जात", "जातवत्", "जाति"), listOf(Samjna.KTA, Samjna.KTAVATU, Samjna.KTIN).map { krt("जन्", it) })
        assertEquals(listOf("खात", "खाति"), listOf(Samjna.KTA, Samjna.KTIN).map { krt("खन्", it) })
        assertEquals(listOf("सात", "साति"), listOf(Samjna.KTA, Samjna.KTIN).map { krt("षणुँ", it) })
        assertTrue("6.4.42" in krdanta.derive(KrdantaDerivationRequest("जन्", Samjna.KTA)).applications.map { it.sutra })
    }

    @Test
    fun `an iidit root takes no it before a nishtha by 7_2_14`() {
        assertEquals("दीप्त", krt("दीपीँ", Samjna.KTA))
        assertEquals("दीपित्वा", krt("दीपीँ", Samjna.KTVA))
    }

    @Test
    fun `a set ktva is not kit by 1_2_18 unless 1_2_7-8 make it so`() {
        assertEquals("जनित्वा", krt("जन्", Samjna.KTVA))
        assertEquals("खनित्वा", krt("खन्", Samjna.KTVA))
        assertEquals("रुदित्वा", krt("रुद्", Samjna.KTVA))
    }
}
