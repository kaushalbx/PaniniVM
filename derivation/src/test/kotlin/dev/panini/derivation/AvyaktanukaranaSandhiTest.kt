package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class AvyaktanukaranaSandhiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = samjnas.toSet())

    @Test fun `the at of an imitation and the i of iti become i (6_1_98)`() {
        for ((left, expected) in listOf("पटत्" to "पटिति", "घटत्" to "घटिति")) {
            val results = engine.joinAll(pada("left", left, Samjna.AVYAKTANUKARANA), pada("right", "इति"))
            assertEquals(setOf(expected), results.map(engine::render).toSet())
            assertTrue(results.all { r -> r.applications.any { it.sutra == "6.1.98" } })
        }
    }

    @Test fun `an amredita imitation takes pararupa only of its final t, optionally (6_1_99)`() {
        val results = engine.joinAll(pada("left", "पटत्पटत्", Samjna.AVYAKTANUKARANA), pada("right", "इति"))
        assertEquals(setOf("पटत्पटेति", "पटत्पटदिति"), results.map(engine::render).toSet())
        assertTrue(results.none { r -> r.applications.any { it.sutra == "6.1.98" } })
    }

    @Test fun `without the anukarana samjna or without iti the rule does not act`() {
        assertTrue(engine.joinAll(pada("left", "पटत्"), pada("right", "इति")).none { r -> r.applications.any { it.sutra == "6.1.98" } })
        assertTrue(engine.joinAll(pada("left", "पटत्", Samjna.AVYAKTANUKARANA), pada("right", "इव"))
            .none { r -> r.applications.any { it.sutra == "6.1.98" } })
    }
}
