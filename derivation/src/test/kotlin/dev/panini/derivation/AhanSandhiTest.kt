package dev.panini.derivation

import kotlin.test.*

class AhanSandhiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, upadesha: String = surface) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = upadesha))

    @Test fun `ahan before a word that is no sup takes r (8_2_69)`() {
        for ((right, expected) in listOf("ददाति" to "अहर्ददाति", "भुङ्क्ते" to "अहर्भुङ्क्ते", "अहः" to "अहरहः", "गणः" to "अहर्गणः")) {
            val results = engine.joinAll(pada("left", "अहन्"), pada("right", right))
            assertTrue(expected in results.map(engine::render).map { it.replace(" ", "") }, "$right: ${results.map(engine::render)}")
            assertTrue(results.none { engine.render(it).contains("न्") }, right)
            assertTrue(results.all { r -> r.applications.any { it.sutra == "8.2.69" } && r.applications.none { it.sutra == "8.2.7" } })
        }
    }

    @Test fun `a form of han spelt ahan is not the word ahan keeps 8_2_7`() {
        val results = engine.joinAll(pada("left", "अहन्", upadesha = "हन्"), pada("right", "ददाति"))
        assertTrue(results.none { r -> r.applications.any { it.sutra in setOf("8.2.68", "8.2.69") } })
    }
}

class AhanDeclensionTest {
    // 8.2.68 before a sup (अहोभ्याम्, अहोभिः); after the luk of सु (7.1.23) no sup follows, so 8.2.69 (अहः).
    @Test fun `ahan declines with ru before a sup and r after luk`() {
        val engine = SubantaEngine()
        for ((form, expected) in listOf(
            Triple(dev.panini.core.Vibhakti.TRTIYA, dev.panini.core.Vacana.DVIVACANA, "8.2.68") to "अहोभ्याम्",
            Triple(dev.panini.core.Vibhakti.TRTIYA, dev.panini.core.Vacana.BAHUVACANA, "8.2.68") to "अहोभिः",
            Triple(dev.panini.core.Vibhakti.PRATHAMA, dev.panini.core.Vacana.EKAVACANA, "8.2.69") to "अहः")) {
            val (vibhakti, vacana, sutra) = form
            val result = engine.derive(SubantaDerivationRequest("अहन्", vibhakti, vacana, linga = dev.panini.core.Linga.NAPUMSAKA))
            assertEquals(expected, result.final.surface)
            assertTrue(result.applications.any { it.sutra == sutra } && result.applications.none { it.sutra == "8.2.7" })
        }
    }
}
