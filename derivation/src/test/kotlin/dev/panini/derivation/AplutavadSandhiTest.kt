package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class AplutavadSandhiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = samjnas.toSet())
    private fun forms(left: SandhiEngine.Pada, right: SandhiEngine.Pada) = engine.joinAll(left, right).map(engine::render).toSet()

    @Test fun `a pluta stays apart before a vowel (6_1_125)`() {
        assertEquals(setOf("अग्नी३ अत्र"), forms(pada("left", "अग्नी", Samjna.Phono.PLUTA, Samjna.PRAGRHYA), pada("right", "अत्र")))
    }

    @Test fun `a pluta before upasthita iti is as if not pluta (6_1_129)`() {
        assertEquals(setOf("सुश्लोकेति"), forms(pada("left", "सुश्लोक", Samjna.Phono.PLUTA), pada("right", "इति")))
        assertEquals(setOf("सुमङ्गलेति"), forms(pada("left", "सुमङ्गल", Samjna.Phono.PLUTA), pada("right", "इति")))
    }

    @Test fun `a pragrhya pluta keeps its pluti before iti`() {
        assertEquals(setOf("अग्नी३ इति"), forms(pada("left", "अग्नी", Samjna.Phono.PLUTA, Samjna.PRAGRHYA), pada("right", "इति")))
    }

    @Test fun `pluta ii is optionally as if not pluta (6_1_130)`() {
        assertEquals(setOf("ही३ इदम्", "हीदम्"), forms(pada("left", "ही", Samjna.Phono.PLUTA), pada("right", "इदम्")))
        assertEquals(setOf("ही३ इति", "हीति"), forms(pada("left", "ही", Samjna.Phono.PLUTA), pada("right", "इति")))
    }
}

class AplutavadIshtiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = samjnas.toSet())

    @Test fun `other plutas are optionally as if not pluta too (Kashika ishti on 6_1_130)`() {
        assertEquals(setOf("वशा३ इयम्", "वशेयम्"),
            engine.joinAll(pada("left", "वशा", Samjna.Phono.PLUTA), pada("right", "इयम्")).map(engine::render).toSet())
    }
}

class PlutaEcTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = samjnas.toSet())
    private fun forms(left: SandhiEngine.Pada, right: SandhiEngine.Pada, boundary: SpeechBoundary = SpeechBoundary.CONTINUATION) =
        engine.joinAll(left, right, boundary).withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `a pluta ec splits and its second half becomes a semivowel before a vowel (8_2_107, 8_2_108)`() {
        // Beside it: the iṣṭi on 6.1.130 (अग्नयिन्द्रम्, अग्न इन्द्रम्) and 8.3.19 dropping the new य् (अग्ना३ इन्द्रम्).
        assertTrue("अग्ना३यिन्द्रम्" in forms(pada("l", "अग्ने", Samjna.Phono.PLUTA), pada("r", "इन्द्रम्")))
        assertTrue("पटा३वुदकम्" in forms(pada("l", "पटो", Samjna.Phono.PLUTA), pada("r", "उदकम्")))
    }

    @Test fun `before a consonant the split halves stand (8_2_107)`() {
        assertEquals(setOf("अग्निभूता३इ गच्छ"), forms(pada("l", "अग्निभूते", Samjna.Phono.PLUTA), pada("r", "गच्छ"))
            .map { it.replace("३इग", "३इ ग") }.toSet())
    }

    @Test fun `a pragrhya pluta ec is not split`() {
        assertEquals(setOf("हरे३ इति"), forms(pada("l", "हरे", Samjna.Phono.PLUTA, Samjna.PRAGRHYA), pada("r", "इति")))
    }
}

class PlutaSituationTest {
    private val engine = SandhiEngine()
    private fun forms(env: DerivationalEnvironment, vararg words: String) = engine.joinAll(
        words.mapIndexed { i, w -> SandhiEngine.Pada(DerivationTerm("w$i", w, TermKind.PRATIPADIKA)) }, environments = setOf(env))
        .withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `answering a greeting makes the sentence-final ti pluta (8_2_83)`() {
        forms(DerivationalEnvironment.PRATYABHIVADA, "आयुष्मान्", "एधि", "देवदत्त").let { assertTrue(it.any { f -> f.endsWith("देवदत्त३") }, it.toString()) }
    }

    @Test fun `a pluta e in answering a greeting splits (8_2_83, 8_2_107)`() {
        forms(DerivationalEnvironment.PRATYABHIVADA, "एधि", "अग्निभूते").let { assertTrue(it.any { f -> f.endsWith("ग्निभूता३इ") }, it.toString()) }
    }

    @Test fun `calling from afar makes it pluta without splitting (8_2_84)`() {
        forms(DerivationalEnvironment.DURAD_DHUTA, "आगच्छ", "अग्निभूते").let { assertTrue(it.any { f -> f.endsWith("ग्निभूते३") }, it.toString()) }
    }
}

class MorePlutaSituationTest {
    private val engine = SandhiEngine()
    private fun forms(env: DerivationalEnvironment, vararg words: String) = engine.joinAll(
        words.mapIndexed { i, w -> SandhiEngine.Pada(DerivationTerm("w$i", w, TermKind.PRATIPADIKA)) }, environments = setOf(env))
        .withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `the situations of 8_2_95, 8_2_97, 8_2_99, 8_2_100 make the last word pluta`() {
        assertTrue(forms(DerivationalEnvironment.BHARTSANA, "चौर", "चौर").any { it.endsWith("चौर३") })
        assertTrue(forms(DerivationalEnvironment.VICARYAMANA, "दीक्षितस्य", "गृहे").any { it.endsWith("गृहा३इ") })
        assertTrue(forms(DerivationalEnvironment.PRATISHRAVANA, "ते", "ददामि").any { it.endsWith("ददामि३") })
        assertTrue(forms(DerivationalEnvironment.PRASHNANTA, "ग्रामान्", "अग्निभूते").any { it.endsWith("ग्निभूता३इ") })
    }

    @Test fun `questioning to refute makes the last word pluta (8_2_94)`() {
        forms(DerivationalEnvironment.NIGRHYANUYOGA, "श्राद्धम्", "आत्थ").let { assertTrue(it.any { f -> f.endsWith("मात्थ३") } && it.any { f -> f.endsWith("मात्थ") }, it.toString()) }
    }

    @Test fun `in a call from afar hai or he is pluta instead of the last word (8_2_85)`() {
        forms(DerivationalEnvironment.DURAD_DHUTA, "है", "देवदत्त").let { assertTrue(it.isNotEmpty() && it.all { f -> "है३" in f && !f.endsWith("३") }, it.toString()) }
        forms(DerivationalEnvironment.DURAD_DHUTA, "देवदत्त", "हे").let { assertTrue(it.isNotEmpty() && it.all { f -> f.endsWith("हे३") && "त्त३" !in f }, it.toString()) }
    }

    @Test fun `without a situation there is no pluta`() {
        assertTrue(engine.joinAll(listOf(SandhiEngine.Pada(DerivationTerm("a", "ते", TermKind.PRATIPADIKA)),
            SandhiEngine.Pada(DerivationTerm("b", "ददामि", TermKind.PRATIPADIKA)))).none { "३" in engine.render(it) })
    }
}

class PutraAdiniTest {
    private fun doubled(vararg env: DerivationalEnvironment): Set<String> {
        val state = DerivationState(terms = listOf(DerivationTerm("w", "पुत्रादिनी", TermKind.PRATIPADIKA)),
            context = DerivationalContext(environments = env.toSet()))
        val sutra = dev.panini.ashtadhyayi.adhyaya8.pada4.AnaciCaSutra
        return if (!sutra.matches(state)) emptySet() else sutra.applyAll(state).filter { it.applied }.map { it.state.surface }.toSet()
    }

    @Test fun `in abuse the t of putra before aadinii is not doubled (8_4_48)`() {
        assertTrue(doubled().any { "त्त" in it }, doubled().toString())
        assertFalse(doubled(DerivationalEnvironment.AKROSHA).any { "त्त" in it }, doubled(DerivationalEnvironment.AKROSHA).toString())
    }
}
