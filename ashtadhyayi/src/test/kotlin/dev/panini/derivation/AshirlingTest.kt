package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Āśīrliṅ (3.3.173): ārdhadhātuka by 3.4.116, so no vikaraṇa; kit यासुट् (3.4.104), सुट् (3.4.107) with 8.2.26
 * and 8.2.29, सीयुट् with इट्, kit by 1.2.11–12, and the aṅga rules 2.4.42, 6.1.15, 6.4.67–68, 7.4.25, 7.4.28–29.
 * Forms follow the Siddhāntakaumudī.
 */
class AshirlingTest {
    private val engine = TingantaEngine()

    private fun paradigm(root: String, pada: PadaType): String =
        listOf(Purusha.PRATHAMA, Purusha.MADHYAMA, Purusha.UTTAMA).flatMap { purusha ->
            listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA).map { vacana -> form(root, pada, vacana, purusha) }
        }.joinToString(" ")

    private fun form(root: String, pada: PadaType = PadaType.PARASMAIPADA, vacana: Vacana = Vacana.EKAVACANA,
        purusha: Purusha = Purusha.PRATHAMA) =
        engine.derive(TingantaDerivationRequest(root, vacana, purusha, Lakara.LING, pada = pada, ashis = true)).final.surface

    private fun sutras(root: String, pada: PadaType = PadaType.PARASMAIPADA) =
        engine.derive(TingantaDerivationRequest(root, lakara = Lakara.LING, pada = pada, ashis = true)).applications.map { it.sutra }

    @Test fun `parasmaipada - kit yasut, sut and the s-lopas`() {
        assertEquals("भूयात् भूयास्ताम् भूयासुः भूयाः भूयास्तम् भूयास्त भूयासम् भूयास्व भूयास्म", paradigm("भू", PadaType.PARASMAIPADA))
        val applied = sutras("भू")
        for (s in listOf("3.3.173", "3.4.116", "3.4.103", "3.4.104", "3.4.107", "8.2.26", "8.2.29")) assertTrue(s in applied, s)
        // Ārdhadhātuka: no śap, no 7.2.79.
        assertFalse("3.1.68" in applied || "7.2.79" in applied || "3.3.161" in applied)
        assertEquals("पठ्यात्", form("पठ्"))
        assertEquals("गम्यात्", form("गम्"))
    }

    @Test fun `vidhiling is unchanged`() {
        assertEquals("भवेत्", engine.derive(TingantaDerivationRequest("भू", lakara = Lakara.LING, pada = PadaType.PARASMAIPADA)).final.surface)
    }

    @Test fun `anga rules before the kit ling`() {
        assertEquals("चीयात्", form("चि"))          // 7.4.25
        assertEquals("स्तूयात्", form("स्तु"))
        assertEquals("श्रूयात्", form("श्रु"))
        assertEquals("क्रियात् क्रियास्ताम् क्रियासुः", paradigm("कृ", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" ")) // 7.4.28
        assertEquals("स्मर्यात्", form("स्मृ"))      // 7.4.29
        assertEquals("अर्यात्", form("ऋ"))
        assertEquals("देयात्", form("दा"))          // 6.4.67
        assertEquals("धेयात्", form("धा"))
        assertEquals("स्थेयात्", form("स्था"))
        assertEquals("पेयात्", form("पा"))
        assertEquals("गेयात्", form("गै"))          // 6.1.45, then 6.4.67
        assertEquals("ग्लेयात्", form("ग्लै"))       // 6.4.68 (optional: ग्लायात्)
        assertTrue(dev.panini.ashtadhyayi.adhyaya6.pada4.VanyasyaSamyogadehSutra.optional)
        assertEquals("वध्यात् वध्यास्ताम् वध्यासुः", paradigm("हन्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" ")) // 2.4.42
        assertTrue("2.4.42" in sutras("हन्") && "6.4.48" in sutras("हन्"))
        assertEquals("इज्यात्", form("यज्"))        // 6.1.15
        assertEquals("उच्यात्", form("वच्"))
        assertEquals("सुप्यात्", form("स्वप्"))
        assertEquals("उद्यात्", form("वद्"))
    }

    @Test fun `the remaining yajadi - 6 1 37, 6 4 2 and 8 3 60`() {
        assertEquals("ऊयात्", form("वे"))           // 6.1.15, 6.1.108, 7.4.25
        assertEquals("वीयात्", form("व्ये"))         // 6.1.37: only the य्
        assertEquals("हूयात्", form("ह्वे"))
        assertEquals("शूयात्", form("श्वि"))
        val vas = engine.derive(TingantaDerivationRequest("वस्", lakara = Lakara.LING, pada = PadaType.PARASMAIPADA,
            gana = DhatuGana.BHVADI, ashis = true))
        assertEquals("उष्यात्", vas.final.surface)    // 8.3.60
        assertTrue("8.3.60" in vas.applications.map { it.sutra })
    }

    @Test fun `atmanepada - siyut, it, kit by 1 2 11 and 1 2 12, satva`() {
        assertEquals("एधिषीष्ट एधिषीयास्ताम् एधिषीरन् एधिषीष्ठाः एधिषीयास्थाम् एधिषीध्वम् एधिषीय एधिषीवहि एधिषीमहि",
            paradigm("एध्", PadaType.ATMANEPADA))
        assertEquals("नेषीष्ट नेषीयास्ताम् नेषीरन्", paradigm("नी", PadaType.ATMANEPADA).split(" ").take(3).joinToString(" "))
        assertEquals("कृषीष्ट", form("कृ", PadaType.ATMANEPADA))
        assertEquals("भित्सीष्ट", form("भिद्", PadaType.ATMANEPADA))
        assertEquals("लप्सीष्ट", form("लभ्", PadaType.ATMANEPADA))
        assertEquals("पविषीष्ट", form("पू", PadaType.ATMANEPADA))
        assertTrue("1.2.12" in sutras("कृ", PadaType.ATMANEPADA))
        assertTrue("1.2.11" in sutras("भिद्", PadaType.ATMANEPADA))
        assertFalse("1.2.11" in sutras("नी", PadaType.ATMANEPADA))
    }
}
