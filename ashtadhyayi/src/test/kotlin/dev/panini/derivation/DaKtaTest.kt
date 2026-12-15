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

    @Test fun `pa, ga, dhe and ha take i before a consonant-initial kit krt affix (6_4_66)`() {
        assertEquals("पीत", stem("पा", "क्त"))
        assertEquals("पीत्वा", stem("पा", "क्त्वा"))
        assertEquals("पीति", stem("पा", "क्तिन्"))
        assertEquals("गीत", stem("गै", "क्त"))
        assertEquals("धीत", stem("धेट्", "क्त"))
        assertEquals("हीन", stem("ओँहाक्", "क्त"))
        assertEquals("पीतवत्", stem("पा", "क्तवतुँ"))
    }

    @Test fun `jaha becomes hi before ktva (7_4_43)`() {
        assertEquals("हित्वा", stem("ओँहाक्", "क्त्वा"))
    }

    @Test fun `ktavatu derives the past active participle`() {
        assertEquals("कृतवत्", stem("कृ", "क्तवतुँ"))
        assertEquals("दत्तवत्", stem("दा", "क्तवतुँ"))
        assertEquals("स्थितवत्", stem("स्था", "क्तवतुँ"))
    }

    @Test fun `jna is anit and keeps its a`() {
        assertEquals("ज्ञात", stem("ज्ञा", "क्त"))
    }

    @Test fun `other a-final roots are untouched`() {
        assertEquals("स्नात", stem("स्ना", "क्त"))
    }

    // Roots below are named by Dhātupāṭha id where the surface names several roots.

    @Test fun `ad becomes jagdh (2_4_36)`() {
        assertEquals("जग्ध", stem("02.0001", "क्त"))
        assertEquals("जग्ध्वा", stem("02.0001", "क्त्वा"))
    }

    @Test fun `nah takes dh (8_2_34)`() {
        assertEquals("नद्ध", stem("04.0062", "क्त"))
    }

    @Test fun `shush, pac and kshai take k, v and m (8_2_51 to 53)`() {
        assertEquals("शुष्क", stem("04.0080", "क्त"))
        assertEquals("पक्व", stem("01.1151", "क्त"))
        assertEquals("क्षाम", stem("01.1061", "क्त"))
    }

    @Test fun `vas takes it and sha (7_2_52, 8_3_60)`() {
        assertEquals("उषित", stem("01.1160", "क्त"))
        assertEquals("वसित", stem("02.0013", "क्त"))
    }

    @Test fun `the svadi of divadi are odit (8_2_45)`() {
        assertEquals("दीन", stem("04.0029", "क्त"))
        assertEquals("लीन", stem("04.0034", "क्त"))
        assertEquals("सून", stem("04.0027", "क्त"))
    }

    @Test fun `sh-final udit roots take no it in the nistha (7_2_15)`() {
        assertEquals("त्रप्त", stem("01.0434", "क्त"))
        assertEquals("क्षान्त", stem("01.0510", "क्त"))
    }

    @Test fun `a set ktva is not kit, so the root takes guna (1_2_18)`() {
        assertEquals("श्वयित्वा", stem("01.1165", "क्त्वा"))
        assertEquals("शयित्वा", stem("02.0026", "क्त्वा"))
    }

    @Test fun `shi, jagr, didhi and vevi before the nistha`() {
        assertEquals("शयित", stem("02.0026", "क्त"))
        assertEquals("जागरित", stem("02.0067", "क्त"))
        assertEquals("दीधित", stem("02.0071", "क्त"))
        assertEquals("वेवित्वा", stem("02.0072", "क्त्वा"))
    }

    @Test fun `dhav gives dhauta and shas gives shishta (6_4_19, 6_4_34)`() {
        assertEquals("धौत", stem("01.0685", "क्त"))
        assertEquals("शिष्ट", stem("02.0012", "क्त"))
    }

    @Test fun `a divadi root named by id is that root (vid satta, budh)`() {
        assertEquals("विन्न", stem("04.0067", "क्त"))
        assertEquals("बुद्ध", stem("04.0068", "क्त"))
    }

    @Test fun `ya-final idit roots drop ya before the nistha (6_1_66)`() {
        assertEquals("ऊत", stem("01.0556", "क्त"))
        assertEquals("क्ष्मात", stem("01.0559", "क्त"))
    }

    @Test fun `sphay and pyay are replaced before the nistha (6_1_22, 6_1_28)`() {
        assertEquals("स्फीत", stem("01.0560", "क्त"))
        assertEquals("पीन", stem("01.0561", "क्त"))
    }

    @Test fun `a many-vowel i-final root takes yan before it (6_4_82)`() {
        assertEquals("चिर्यित", stem("05.0034", "क्त"))
    }
}
