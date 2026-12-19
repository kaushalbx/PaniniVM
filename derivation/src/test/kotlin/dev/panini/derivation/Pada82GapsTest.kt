package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.*

/** 8.2.20–21 (गॄ's र् to ल्), 8.2.73–75 (a root's स्/द् before a dropped तिप्/सिप्), and ṣatva in a merged सिप्. */
class Pada82GapsTest {
    private fun forms(req: TingantaDerivationRequest) = TingantaEngine().deriveAll(req).map { it.final.surface }.toSet()
        .filterNot { it.endsWith("द्") }.toSet() // 8.4.56 gives the voiced final as a further spelling option

    @Test fun `gra yangi and aci vibhasha (8_2_20, 8_2_21)`() {
        assertEquals(setOf("गिलति", "गिरति"), forms(TingantaDerivationRequest("गॄ", gana = DhatuGana.TUDADI)))
        assertEquals(setOf("जेगिल्यते"), forms(TingantaDerivationRequest("गॄ", sanadiPratyayas = listOf("यङ्"),
            pada = PadaType.ATMANEPADA, gana = DhatuGana.TUDADI)))
    }

    @Test fun `tip and sip after s and d roots (8_2_73 to 8_2_75)`() {
        assertEquals(setOf("अचकात्"), forms(TingantaDerivationRequest("चकासृँ", lakara = Lakara.LANG)))
        assertEquals(setOf("अचकाः", "अचकात्"), forms(TingantaDerivationRequest("चकासृँ", lakara = Lakara.LANG, purusha = Purusha.MADHYAMA)))
        assertEquals(setOf("अभिनः", "अभिनत्"), forms(TingantaDerivationRequest("भिदिँर्", lakara = Lakara.LANG,
            purusha = Purusha.MADHYAMA, pada = PadaType.PARASMAIPADA)))
    }

    @Test fun `shatva of a merged sip (8_3_59)`() {
        assertEquals("ब्रवीषि", TingantaEngine().derive(TingantaDerivationRequest("ब्रूञ्", purusha = Purusha.MADHYAMA,
            pada = PadaType.PARASMAIPADA)).final.surface)
    }

    @Test fun `mo no dhatoh and na bhakurchuram (8_2_64, 8_2_79)`() {
        val sham = dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == "शमुँ" }.id
        assertEquals("प्रशान्", SubantaEngine().derive(SubantaDerivationRequest("प्रशाम्", Vibhakti.PRATHAMA, Vacana.EKAVACANA,
            sourceDhatuId = sham, sourceSuffixUpadeshas = setOf(KrtAffix.KVIP.upadesha))).final.surface)
        val kurmah = TingantaEngine().derive(TingantaDerivationRequest("डुकृञ्", vacana = Vacana.BAHUVACANA,
            purusha = Purusha.UTTAMA, pada = PadaType.PARASMAIPADA))
        assertEquals("कुर्मः", kurmah.final.surface)
        assertTrue(kurmah.applications.any { it.sutra == "8.2.79" })
    }
}
