package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toVarnas
import kotlin.test.*

/** ṇatva 8.4.29–8.4.39: the kṛt न after an upasarga, and the prohibitions, each recorded by its own sūtra. */
class NatvaSutrasTest {
    private fun krt(id: String, samjna: Samjna, upasarga: String) =
        KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu = id, samjna = samjna, upasarga = upasarga))

    private fun surfaces(results: List<DerivationResult>) = results.map { it.final.surface }.toSet()

    @Test fun `krt na after an upasarga (8_4_29, 8_4_32)`() {
        val prayana = krt("02.0044", Samjna.LYUT, "प्र")
        assertTrue(surfaces(prayana).all { it.endsWith("याण") }, surfaces(prayana).toString())
        assertTrue(prayana.all { r -> r.applications.any { it.sutra == "8.4.29" } })
        val prenkhana = krt("01.0149", Samjna.LYUT, "प्र")
        assertTrue(surfaces(prenkhana).all { it.endsWith("ङ्खण") }, surfaces(prenkhana).toString())
        assertTrue(prenkhana.all { r -> r.applications.any { it.sutra == "8.4.32" } })
    }

    @Test fun `prohibitions (8_4_34, 8_4_36)`() {
        val prabhavana = krt("01.0001", Samjna.LYUT, "प्र")
        assertTrue(surfaces(prabhavana).all { it.endsWith("वन") }, surfaces(prabhavana).toString())
        assertTrue(prabhavana.all { r -> r.applications.any { it.sutra == "8.4.34" } })
        val pranashta = krt("04.0091", Samjna.KTA, "प्र")
        assertTrue(surfaces(pranashta).all { "नष्ट" in it }, surfaces(pranashta).toString())
    }

    @Test fun `pada-final n and kshubhnadi (8_4_37, 8_4_39)`() {
        val ramaan = SubantaEngine().derive(SubantaDerivationRequest("राम", Vibhakti.DVITIYA, Vacana.BAHUVACANA))
        assertEquals("रामान्", ramaan.final.surface)
        assertTrue(ramaan.applications.any { it.sutra == "8.4.37" })
        val kshubhnati = TingantaEngine().derive(TingantaDerivationRequest("क्षुभँ", gana = DhatuGana.KRYADI))
        assertEquals("क्षुभ्नाति", kshubhnati.final.surface)
        assertTrue(kshubhnati.applications.any { it.sutra == "8.4.39" })
    }

    @Test fun `compounds (8_4_35, 8_4_38)`() {
        val sandhi = SandhiEngine()
        fun pada(id: String, text: String, stem: String? = null) = SandhiEngine.Pada(
            DerivationTerm(id, text, TermKind.PRATIPADIKA, upadesha = text, completedStem = stem?.toVarnas()))
        val sarpis = sandhi.joinAll(listOf(pada("l", "सर्पिस्"), pada("r", "पानम्", "पान")),
            environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA))
        assertTrue(sarpis.all { r -> r.applications.any { it.sutra == "8.4.35" } }, sarpis.map { r -> r.final.surface + r.applications.map { it.sutra } }.toString())
        assertTrue(sarpis.none { "ण" in it.final.surface }, sarpis.map { it.final.surface }.toString())
        val masha = sandhi.joinAll(listOf(pada("a", "माष"), pada("b", "कुम्भ"), pada("c", "वापेन", "वाप")),
            environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA))
        assertTrue(masha.all { r -> r.applications.any { it.sutra == "8.4.38" } }, masha.map { it.final.surface }.toString())
        assertTrue(masha.none { "ण" in it.final.surface }, masha.map { it.final.surface }.toString())
    }
}
