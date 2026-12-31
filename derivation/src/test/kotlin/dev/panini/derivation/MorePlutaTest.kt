package dev.panini.derivation

import dev.panini.core.Lakara
import kotlin.test.*

class MorePlutaTest {
    private val engine = SandhiEngine()
    private fun word(i: Int, w: String) = if (w.startsWith("!")) SandhiEngine.Pada(DerivationTerm("w$i", w.drop(1), TermKind.PRATIPADIKA),
        rupa = Rupa(lakara = Lakara.LOT)) else SandhiEngine.Pada(DerivationTerm("w$i", w, TermKind.PRATIPADIKA))
    private fun forms(env: Set<DerivationalEnvironment>, vararg words: String) = engine.joinAll(
        words.mapIndexed(::word), environments = env).withoutIndependentOptions().map(engine::render).toSet()
    private fun forms(env: DerivationalEnvironment, vararg words: String) = forms(setOf(env), *words)

    @Test fun `a heavy non-final vowel may be pluta in a call from afar (8_2_86)`() {
        assertEquals(setOf("भोदे३वदत्त", "भोदेवद३त्त", "भोदेवदत्त३"), forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "देवदत्त"))
        assertEquals(setOf("भोय३ज्ञदत्त", "भोयज्ञद३त्त", "भोयज्ञदत्त३"), forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "यज्ञदत्त"))
        assertEquals(setOf("भोकृष्णमि३त्र", "भोकृष्णमित्र३"), forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "कृष्णमित्र"))
    }

    @Test fun `of ai and au the i or u is drawn out (8_2_106)`() {
        assertTrue("भ ऐ३तिकायन" in forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "ऐतिकायन"), forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "ऐतिकायन").toString())
        assertTrue("भ औ३पमन्यव" in forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "औपमन्यव"), forms(DerivationalEnvironment.DURAD_DHUTA, "भो", "औपमन्यव").toString())
    }

    @Test fun `om opening a recitation is pluta (8_2_87)`() {
        assertTrue(forms(DerivationalEnvironment.ABHYADANA, "ओम्", "अग्निम्").all { it.startsWith("ओ३म") })
        assertTrue(forms(emptySet(), "ओम्", "अग्निम्").none { "३" in it })
    }

    @Test fun `ye in ye yajamahe is pluta and not split (8_2_88)`() {
        assertTrue(forms(DerivationalEnvironment.YAJNAKARMA, "ये", "यजामहे").all { it.startsWith("ये३") }, forms(DerivationalEnvironment.YAJNAKARMA, "ये", "यजामहे").toString())
    }

    @Test fun `the pranava replaces the ti (8_2_89)`() {
        assertTrue(forms(DerivationalEnvironment.PRANAVA, "रेतांसि", "जिन्वति").all { it.endsWith("जिन्वतो३म्") })
    }

    @Test fun `the end of a yajya is pluta and split (8_2_90)`() {
        assertTrue(forms(DerivationalEnvironment.YAJYANTA, "विधेम", "अग्नये").any { it.endsWith("ग्नया३इ") })
    }

    @Test fun `the first vowel of bruhi and the rest may be pluta (8_2_91)`() {
        forms(DerivationalEnvironment.YAJNAKARMA, "अग्नये", "अनुब्रूहि").let { assertTrue(it.any { f -> f.endsWith("नुब्रू३हि") } && it.any { f -> f.endsWith("नुब्रूहि") }, it.toString()) }
        forms(DerivationalEnvironment.YAJNAKARMA, "अस्तु", "श्रौषट्").let { assertTrue(it.any { f -> f.endsWith("श्रौ३षड्") }, it.toString()) }
    }

    @Test fun `o shraavaya is pluta twice (8_2_92)`() {
        forms(DerivationalEnvironment.AGNIT_PRESHANA, "ओ", "श्रावय").let { assertTrue(it.all { f -> f.startsWith("ओ३") && "श्रा३वय" in f }, it.toString()) }
    }

    @Test fun `a threat needs the repetition (8_2_95) and anga with a verb (8_2_96)`() {
        assertEquals(setOf("चौरचौर३", "चौर३चौर"), forms(DerivationalEnvironment.BHARTSANA, "चौर", "चौर"))
        assertTrue(forms(DerivationalEnvironment.BHARTSANA, "दस्यो", "दस्यो", "घातयिष्यामि").any { "दस्यो३" in it })
        assertTrue(forms(DerivationalEnvironment.BHARTSANA, "चौर", "गच्छ").none { "३" in it })
        forms(DerivationalEnvironment.BHARTSANA, "अङ्ग", "!कूज", "इदानीम्").let { assertTrue(it.all { f -> "कूज३" in f && !f.endsWith("३") }, it.toString()) }
        assertTrue(forms(DerivationalEnvironment.BHARTSANA, "अङ्ग", "!पच").none { "३" in it })
    }

    @Test fun `a threat with an e is not split`() {
        assertTrue(forms(DerivationalEnvironment.BHARTSANA, "विष्णुभूते", "विष्णुभूते").all { "भूते३" in it && "ता३" !in it })
    }

    @Test fun `in ordinary speech only the first alternative is pluta (8_2_98)`() {
        forms(DerivationalEnvironment.VICARYAMANA, "अहिः", "नु", "रज्जुः", "नु").let { assertTrue(it.all { f -> "नु३" in f && !f.endsWith("३") }, it.toString()) }
        forms(setOf(DerivationalEnvironment.VICARYAMANA, DerivationalEnvironment.CHANDAS), "अहिः", "नु", "रज्जुः", "नु").let { assertTrue(it.all { f -> f.endsWith("नु३") && f.count { c -> c == '३' } == 2 }, it.toString()) }
    }

    @Test fun `cit of comparison makes the end pluta (8_2_101)`() {
        assertTrue(forms(DerivationalEnvironment.UPAMA, "अग्नि", "चित्", "भायात्").all { "भाया३" in it })
        assertTrue(forms(DerivationalEnvironment.UPAMA, "अग्निः", "भायात्").none { "३" in it })
    }

    @Test fun `upari svid aasiit is pluta (8_2_102)`() {
        assertTrue(forms(emptySet(), "उपरि", "स्वित्", "आसीत्").all { "सी३" in it })
    }

    @Test fun `the word before its repetition may be pluta (8_2_103)`() {
        assertEquals(setOf("माणवक३माणवक", "माणवकमाणवक"), forms(DerivationalEnvironment.KOPA, "माणवक", "माणवक"))
    }

    @Test fun `a command verb awaiting its sequel is pluta (8_2_104)`() {
        forms(DerivationalEnvironment.PRAISHA, "कटम्", "!कुरु", "ग्रामम्", "च", "!गच्छ").let { assertTrue(it.all { f -> "कुरु३" in f && !f.endsWith("३") }, it.toString()) }
    }

    @Test fun `every word of a question or report is pluta (8_2_105)`() {
        forms(DerivationalEnvironment.AKHYANA, "अगमः", "पूर्वान्", "ग्रामान्", "भोः").let { assertTrue(it.all { f -> f.count { c -> c == '३' } == 4 }, it.toString()) }
    }
}
