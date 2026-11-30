package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/** 6.4.77 with its apavādas, 7.3.89, 8.2.31, 8.2.37, 8.3.13 inside a word, 7.2.15, and the ईट् of ब्रू (7.3.93). */
class AdadiAngaSutrasTest {
    private val engine = TingantaEngine()

    private fun paradigm(root: String, gana: DhatuGana, lakara: Lakara, pada: PadaType = PadaType.PARASMAIPADA) =
        Purusha.entries.map { p -> Vacana.entries.map { v ->
            engine.derive(TingantaDerivationRequest(dhatu = root, gana = gana, vacana = v, purusha = p, lakara = lakara, pada = pada)).final.surface
        } }

    @Test fun `stu takes vrddhi before halaadi pit endings and uvang before ajaadi`() {
        assertEquals(listOf(listOf("स्तौति", "स्तुतः", "स्तुवन्ति"), listOf("स्तौषि", "स्तुथः", "स्तुथ"), listOf("स्तौमि", "स्तुवः", "स्तुमः")),
            paradigm("स्तु", DhatuGana.ADADI, Lakara.LAT))
        assertEquals(listOf("अयौत्", "अयुताम्", "अयुवन्"), paradigm("यु", DhatuGana.ADADI, Lakara.LANG)[0])
    }

    @Test fun `bru keeps its long vowel out of 7_3_89 and takes iit only before pit endings`() {
        assertEquals(listOf("ब्रवीति", "ब्रूतः", "ब्रुवन्ति"), paradigm("ब्रू", DhatuGana.ADADI, Lakara.LAT)[0])
        val lot = paradigm("ब्रू", DhatuGana.ADADI, Lakara.LOT)
        assertEquals("ब्रवीतु", lot[0][0])
        assertEquals("ब्रूहि", lot[1][0])
    }

    @Test fun `uvang after a clustered shnu, yan after hu and a plain shnu, yan by 6_4_82 for bhi`() {
        assertEquals("शक्नुवन्ति", paradigm("शक्", DhatuGana.SVADI, Lakara.LAT)[0][2])
        assertEquals("आप्नुवन्ति", paradigm("आप्", DhatuGana.SVADI, Lakara.LAT)[0][2])
        assertEquals("सुन्वन्ति", paradigm("सु", DhatuGana.SVADI, Lakara.LAT)[0][2])
        assertEquals("जुह्वति", paradigm("हु", DhatuGana.JUHOTYADI, Lakara.LAT)[0][2])
        assertEquals("बिभ्यति", paradigm("भी", DhatuGana.JUHOTYADI, Lakara.LAT)[0][2])
        assertEquals(listOf("निनाय", "निन्यतुः", "निन्युः"), paradigm("नी", DhatuGana.BHVADI, Lakara.LIT)[0])
        assertEquals(listOf("बभूव", "बभूवतुः", "बभूवुः"), paradigm("भू", DhatuGana.BHVADI, Lakara.LIT)[0])
    }

    @Test fun `duh takes bhash before s, dhv and at the pada end`() {
        assertEquals("धोक्षि", paradigm("दुह्", DhatuGana.ADADI, Lakara.LAT)[1][0])
        assertEquals("अधोक्", paradigm("दुह्", DhatuGana.ADADI, Lakara.LANG)[0][0])
        val atmane = paradigm("दुह्", DhatuGana.ADADI, Lakara.LAT, PadaType.ATMANEPADA)
        assertEquals(listOf("धुक्षे", "दुहाथे", "धुग्ध्वे"), atmane[1])
    }

    @Test fun `lih goes through dha, dhatva, shtutva and dha lopa with lengthening`() {
        assertEquals(listOf(listOf("लेढि", "लीढः", "लिहन्ति"), listOf("लेक्षि", "लीढः", "लीढ"), listOf("लेह्मि", "लिह्वः", "लिह्मः")),
            paradigm("लिह्", DhatuGana.ADADI, Lakara.LAT))
        assertEquals("लीढि", paradigm("लिह्", DhatuGana.ADADI, Lakara.LOT)[1][0])
        assertEquals("अलेट्", paradigm("लिह्", DhatuGana.ADADI, Lakara.LANG)[0][0])
    }

    @Test fun `udit roots take no it before the nishtha by 7_2_15`() {
        val krdanta = KrdantaEngine()
        assertEquals("तत", krdanta.derive(KrdantaDerivationRequest("तन्", Samjna.KTA)).final.surface)
        assertEquals("क्षत", krdanta.derive(KrdantaDerivationRequest("क्षण्", Samjna.KTA)).final.surface)
        // 6.4.15 lengthens the upadhā where 6.4.37 does not drop the nasal.
        assertEquals("शान्त", krdanta.derive(KrdantaDerivationRequest("शम्", Samjna.KTA)).final.surface)
    }

    @Test fun `the ghatadi ganasutra entries are not taken for the root itself`() {
        // 01.0930 यमोऽपरिवेषणे is a gaṇasūtra; the root is यमँ उपरमे (aniṭ, 6.4.37).
        assertEquals("यत", KrdantaEngine().derive(KrdantaDerivationRequest("यम्", Samjna.KTA)).final.surface)
        assertEquals("यंस्यति", engine.derive(TingantaDerivationRequest(dhatu = "यम्", gana = DhatuGana.BHVADI, vacana = Vacana.EKAVACANA,
            purusha = Purusha.PRATHAMA, lakara = Lakara.LRT, pada = PadaType.PARASMAIPADA)).final.surface)
    }
}
