package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 3.3.14 लृटः सद्वा, with the Kāśikā's करिष्यन्तम्, करिष्यमाणम् and अर्जयिष्यमाणः, and the feminines of 7.1.80. */
class FutureParticipleTest {
    private fun made(root: String, affix: String, nic: Boolean = false, vararg upasargas: String) =
        KrdantaEngine().deriveSourceStem(root, affix, if (nic) listOf("णिच्") else emptyList(), upasargas.toList(), future = true) as KrdantaSourceStem.Productive

    @Test fun `satr after sya`() {
        for ((root, form) in listOf("08.0010" to "करिष्यत्", "01.0001" to "भविष्यत्", "01.1137" to "गमिष्यत्", "03.0010" to "दास्यत्", "10.0001" to "चोरयिष्यत्", "01.1151" to "पक्ष्यत्",
            "05.0001" to "सोष्यत्", "02.0044" to "यास्यत्", "06.0001" to "तोत्स्यत्", "02.0002" to "हनिष्यत्")) assertEquals(form, made(root, "शतृँ").surface, root)
        assertEquals("कारयिष्यत्", made("08.0010", "शतृँ", nic = true).surface); assertEquals("प्रभविष्यत्", made("01.0001", "शतृँ", false, "प्र").surface)
    }

    @Test fun `sanac after sya`() {
        for ((root, form) in listOf("08.0010" to "करिष्यमाण", "01.0002" to "एधिष्यमाण", "03.0010" to "दास्यमान")) assertEquals(form, made(root, "शानच्").surface, root)
    }

    @Test fun `the present participle is as it was`() {
        assertEquals("कुर्वत्", KrdantaEngine().deriveSourceStem("08.0010", "शतृँ").surface)
    }

    @Test fun `num is optional in the feminine, and there is none of a doubled root`() {
        fun feminine(root: String) = made(root, "शतृँ").let { stem -> StriPratyayaEngine().deriveAll(StriPratyayaRequest(stem.surface, Samjna.NIP, setOf(ItMarker.U), stem.satrMaking, stem.satrRoot)).map { it.final.surface }.toSet() }
        assertEquals(setOf("करिष्यन्ती", "करिष्यती"), feminine("08.0010")); assertEquals(setOf("दास्यन्ती", "दास्यती"), feminine("03.0010"))
    }

    @Test fun `case forms`() {
        val stem = made("08.0010", "शतृँ")
        fun form(vibhakti: Vibhakti, vacana: Vacana, linga: Linga = Linga.PUMS) = SubantaEngine().derive(SubantaDerivationRequest(stem.surface, vibhakti, vacana, linga, sourceSuffixUpadeshas = stem.satrMaking, sourceDhatuId = stem.satrRoot)).final.surface
        assertEquals("करिष्यन्", form(Vibhakti.PRATHAMA, Vacana.EKAVACANA)); assertEquals("करिष्यन्तम्", form(Vibhakti.DVITIYA, Vacana.EKAVACANA))
        assertEquals("करिष्यता", form(Vibhakti.TRTIYA, Vacana.EKAVACANA)); assertEquals("करिष्यन्ति", form(Vibhakti.PRATHAMA, Vacana.BAHUVACANA, Linga.NAPUMSAKA))
    }
}
