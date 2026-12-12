package dev.panini.derivation

import kotlin.test.*

/** दा and ज्ञा before क्त, क्त्वा: 7.4.46, 7.4.47, 6.3.124, and ज्ञा as an anit root. */
class DaKtaTest {
    private val engine = KrdantaEngine()
    private fun stem(dhatu: String, affix: String, vararg upasargas: String) =
        engine.deriveSourceStem(dhatu, affix, upasargas = upasargas.toList()).surface

    @Test fun `da becomes dat before a ta-initial kit affix (7_4_46)`() {
        assertEquals("दत्त", stem("दा", "क्त"))
        assertEquals("दत्त्वा", stem("दा", "क्त्वा"))
    }

    @Test fun `after a vowel-final upasarga the a of da becomes t (7_4_47)`() {
        assertEquals("प्रत्त", stem("दा", "क्त", "प्र"))
        assertEquals("अवत्त", stem("दा", "क्त", "अव"))
    }

    @Test fun `an ik-final upasarga is lengthened before it (6_3_124)`() {
        assertEquals("नीत्त", stem("दा", "क्त", "नि"))
        assertEquals("सूत्त", stem("दा", "क्त", "सु"))
    }

    @Test fun `do, so, ma and stha take i before a ta-initial kit affix (7_4_40)`() {
        assertEquals("दित", stem("दो", "क्त"))
        assertEquals("सित", stem("षो", "क्त"))
        assertEquals("मित", stem("मा", "क्त"))
        assertEquals("स्थित", stem("स्था", "क्त"))
        assertEquals("स्थित्वा", stem("स्था", "क्त्वा"))
        assertEquals("प्रस्थित", stem("स्था", "क्त", "प्र"))
    }

    @Test fun `dha becomes hi (7_4_42)`() {
        assertEquals("हित", stem("धा", "क्त"))
        assertEquals("हित्वा", stem("धा", "क्त्वा"))
        assertEquals("विहित", stem("धा", "क्त", "वि"))
    }

    @Test fun `jna is anit and keeps its a`() {
        assertEquals("ज्ञात", stem("ज्ञा", "क्त"))
    }

    @Test fun `other a-final roots are untouched`() {
        assertEquals("स्नात", stem("स्ना", "क्त"))
    }
}
