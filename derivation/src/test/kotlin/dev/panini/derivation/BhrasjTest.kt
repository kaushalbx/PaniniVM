package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** भ्रस्ज् (06.0004): 6.1.16 samprasāraṇa, 8.2.36 ष् and the optional रम् of 6.4.47. */
class BhrasjTest {
    private fun tin(l: Lakara, v: Vacana = Vacana.EKAVACANA, p: PadaType = PadaType.PARASMAIPADA) =
        TingantaEngine().deriveAll(TingantaDerivationRequest("भ्रस्ज्", vacana = v, lakara = l, pada = p)).map { it.final.surface }.toSet()
    private fun krt(s: Samjna) =
        KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu = "भ्रस्ज्", samjna = s)).map { it.final.surface }.toSet()

    @Test fun `samprasarana before kit and ngit`() {
        assertEquals(setOf("भृज्जति"), tin(Lakara.LAT))
        assertEquals(setOf("भृज्जते"), tin(Lakara.LAT, p = PadaType.ATMANEPADA))
        assertEquals(setOf("भृष्ट"), krt(Samjna.KTA))
        assertEquals(setOf("भृष्ट्वा"), krt(Samjna.KTVA))
    }

    @Test fun `ram is optional before an ardhadhatuka (6_4_47)`() {
        assertEquals(setOf("भ्रष्टा", "भर्ष्टा"), tin(Lakara.LUT))
        assertEquals(setOf("भ्रक्ष्यति", "भर्क्ष्यति"), tin(Lakara.LRT))
        assertEquals(setOf("भ्रष्टुम्", "भर्ष्टुम्"), krt(Samjna.TUMUN))
        assertEquals(setOf("भ्रज्जन", "भर्जन"), krt(Samjna.LYUT))
    }

    @Test fun `a lit ending after the cluster is not kit (1_2_5)`() {
        assertEquals(setOf("बभ्रज्जतुः", "बभर्जतुः"), tin(Lakara.LIT, Vacana.DVIVACANA))
    }
}
