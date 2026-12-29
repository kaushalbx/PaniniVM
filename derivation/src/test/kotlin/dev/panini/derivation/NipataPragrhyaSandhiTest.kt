package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class NipataPragrhyaSandhiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna, upadesha: String = surface) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = upadesha), samjnas = samjnas.toSet())

    @Test fun `a nipata of one vowel stays apart before a vowel (1_1_14)`() {
        for ((left, right) in listOf("इ" to "इन्द्रम्", "उ" to "उत्तिष्ठ", "आ" to "एवम्")) {
            val results = engine.joinAll(pada("left", left, Samjna.NIPATA), pada("right", right))
            assertEquals(setOf("$left $right"), results.map(engine::render).toSet())
            assertTrue(results.all { r -> r.applications.any { it.sutra == "1.1.14" } && r.applications.any { it.sutra == "6.1.125" } })
        }
    }

    @Test fun `a nipata ending in o stays apart before a vowel (1_1_15)`() {
        for (left in listOf("अहो", "उताहो")) {
            val results = engine.joinAll(pada("left", left, Samjna.NIPATA), pada("right", "ईशाः"))
            assertEquals(setOf("$left ईशाः"), results.map(engine::render).toSet())
            assertTrue(results.all { r -> r.applications.any { it.sutra == "1.1.15" } })
        }
    }

    @Test fun `a pragrhya dual stays apart before e as before other vowels (6_1_125 blocks 6_1_88)`() {
        val dual = SandhiEngine.Pada(DerivationTerm("left", "माले", TermKind.PRATIPADIKA),
            Rupa(vacana = dev.panini.core.Vacana.DVIVACANA))
        val results = engine.joinAll(dual, pada("right", "एते"))
        assertEquals(setOf("माले एते"), results.map(engine::render).toSet())
        assertTrue(results.none { r -> r.applications.any { it.sutra == "6.1.88" } })
    }

    @Test fun `the o of a sambuddhi before iti is optionally pragrhya (1_1_16)`() {
        val vocative = SandhiEngine.Pada(DerivationTerm("left", "विष्णो", TermKind.PRATIPADIKA),
            Rupa(vacana = dev.panini.core.Vacana.EKAVACANA, isVocative = true))
        val forms = engine.joinAll(vocative, pada("right", "इति")).map(engine::render).toSet()
        assertEquals(setOf("विष्णो इति", "विष्णविति", "विष्ण इति"), forms)
        // Not a vocative: no option.
        val nominative = SandhiEngine.Pada(DerivationTerm("left", "विष्णो", TermKind.PRATIPADIKA), Rupa(vacana = dev.panini.core.Vacana.EKAVACANA))
        assertFalse(engine.joinAll(nominative, pada("right", "इति")).any { r -> r.applications.any { it.sutra == "1.1.16" } })
    }

    @Test fun `y from rutva is dropped without option before the nipata u (8_3_21)`() {
        val results = engine.joinAll(pada("left", "सस्"), pada("right", "उ", Samjna.NIPATA))
        assertEquals(setOf("स उ"), results.map(engine::render).toSet())
        assertTrue(results.all { r -> r.applications.any { it.sutra == "8.3.21" } && r.applications.none { it.sutra == "8.3.19" } })
    }

    @Test fun `the nipata u before iti is pragrhya only optionally (1_1_17)`() {
        val forms = engine.joinAll(pada("left", "उ", Samjna.NIPATA), pada("right", "इति")).map(engine::render).toSet()
        assertEquals(setOf("उ इति", "विति", "ऊँ इति"), forms)
    }

    @Test fun `aang and words without the nipata samjna still join`() {
        val aang = engine.joinAll(pada("left", "आ", Samjna.NIPATA, Samjna.UPASARGA, upadesha = "आङ्"), pada("right", "उदकान्तात्"))
        assertTrue(aang.none { r -> r.applications.any { it.sutra == "1.1.14" } })
        assertTrue(aang.all { engine.render(it).startsWith("ओदकान्ता") }, aang.map(engine::render).toString())
        // Spelling alone is not a nipāta: an इ-final word without the saṃjñā takes yaṇ.
        val plain = engine.join(pada("left", "इ"), pada("right", "अत्र"))
        assertFalse(plain.applications.any { it.sutra == "1.1.14" })
    }
}

class SaptamyarthePragrhyaTest {
    private val engine = SandhiEngine()

    @Test fun `the Vedic ending she stays apart (1_1_13)`() {
        fun word(surface: String, she: Boolean) = SandhiEngine.Pada(DerivationTerm("left", surface, TermKind.PRATIPADIKA,
            sourceSuffixUpadeshas = if (she) setOf("शे") else emptySet()))
        val right = SandhiEngine.Pada(DerivationTerm("right", "इन्द्राबृहस्पती", TermKind.PRATIPADIKA))
        val iti = SandhiEngine.Pada(DerivationTerm("right", "इति", TermKind.PRATIPADIKA))
        assertEquals(setOf("अस्मे इन्द्राबृहस्पती"), engine.joinAll(word("अस्मे", true), right).map(engine::render).toSet())
        for (left in listOf("युष्मे", "अस्मे", "त्वे", "मे")) {
            val results = engine.joinAll(word(left, true), iti)
            assertEquals(setOf("$left इति"), results.map(engine::render).toSet())
            assertTrue(results.all { r -> r.applications.any { it.sutra == "1.1.13" } })
        }
        // मे for मम is no शे: म इति, मयिति.
        val plain = engine.joinAll(word("मे", false), iti)
        assertTrue(plain.none { r -> r.applications.any { it.sutra == "1.1.13" } } && "मे इति" !in plain.map(engine::render))
    }

    @Test fun `an ii-final word in the locative sense stays apart (1_1_19)`() {
        val gauri = SandhiEngine.Pada(DerivationTerm("left", "गौरी", TermKind.PRATIPADIKA),
            Rupa(vibhakti = dev.panini.core.Vibhakti.SAPTAMI, vacana = dev.panini.core.Vacana.EKAVACANA))
        val right = SandhiEngine.Pada(DerivationTerm("right", "अधि", TermKind.PRATIPADIKA, upadesha = "अधि"))
        val results = engine.joinAll(gauri, right)
        assertEquals(setOf("गौरी अधि"), results.map(engine::render).toSet())
        assertTrue(results.all { r -> r.applications.any { it.sutra == "1.1.19" } })
        // Without the locative sense 1.1.19 does not act and the ई takes yaṇ.
        val plain = engine.joinAll(SandhiEngine.Pada(DerivationTerm("left", "गौरी", TermKind.PRATIPADIKA)), right)
        assertTrue("गौर्यधि" in plain.map(engine::render))
        assertTrue(plain.none { r -> r.applications.any { it.sutra == "1.1.19" } })
    }
}
