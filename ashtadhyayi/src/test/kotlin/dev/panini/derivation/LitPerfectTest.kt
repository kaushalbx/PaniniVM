package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * लिट्: आत औ णलः (7.1.34), आतो लोप इटि च (6.4.64), the वचादि samprasāraṇa of root (6.1.15, kit by 1.2.5) and
 * abhyāsa (6.1.17), and शर्पूर्वाः खयः (7.4.61). Forms follow the Siddhāntakaumudī.
 */
class LitPerfectTest {
    private val engine = TingantaEngine()

    private fun paradigm(root: String): String =
        listOf(Purusha.PRATHAMA, Purusha.MADHYAMA, Purusha.UTTAMA).flatMap { purusha ->
            listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA).map { vacana ->
                engine.derive(TingantaDerivationRequest(root, vacana, purusha, Lakara.LIT, pada = PadaType.PARASMAIPADA)).final.surface
            }
        }.joinToString(" ")

    private fun sutras(root: String, vacana: Vacana) =
        engine.derive(TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, Lakara.LIT, pada = PadaType.PARASMAIPADA))
            .applications.map { it.sutra }

    @Test fun `a-final roots take au for nal and lose a before kit endings and it`() {
        assertEquals("ददौ ददतुः ददुः ददाथ ददथुः दद ददौ ददिव ददिम", paradigm("दा"))
        assertEquals("पपौ पपतुः पपुः", paradigm("पा").split(" ").take(3).joinToString(" "))
        assertTrue("7.1.34" in sutras("दा", Vacana.EKAVACANA))
        val dual = sutras("दा", Vacana.DVIVACANA)
        assertTrue("6.4.64" in dual)
        // लिट् is ārdhadhātuka (3.4.115): 6.4.112, a sārvadhātuka rule, has no place here.
        assertTrue("6.4.112" !in dual)
    }

    @Test fun `vacadi roots take samprasarana in the abhyasa always and in the root before kit endings`() {
        assertEquals("उवाद ऊदतुः ऊदुः उवदिथ ऊदथुः ऊद उवद ऊदिव ऊदिम", paradigm("वद्"))
        assertEquals("उवाच ऊचतुः ऊचुः", paradigm("वच्").split(" ").take(3).joinToString(" "))
        assertEquals("इयाज ईजतुः ईजुः", paradigm("यज्").split(" ").take(3).joinToString(" "))
        assertEquals("उवाह ऊहतुः ऊहुः", paradigm("वह्").split(" ").take(3).joinToString(" "))
        assertTrue("6.1.17" in sutras("वद्", Vacana.EKAVACANA))
        assertTrue(listOf("6.1.15", "6.1.17", "6.1.101").all { it in sutras("वद्", Vacana.DVIVACANA) })
    }

    @Test fun `the s of a shopadesha root is s again after an in abhyasa`() {
        assertEquals("सुष्वाप सुषुपतुः सुषुपुः", paradigm("स्वप्").split(" ").take(3).joinToString(" "))
        assertTrue("8.3.59" in sutras("स्वप्", Vacana.EKAVACANA))
    }

    @Test fun `vah thal loses dh and takes o, or takes the optional it`() {
        assertEquals("उवोढ", paradigm("वह्").split(" ")[3])
        val form = engine.derive(TingantaDerivationRequest("वह्", Vacana.EKAVACANA, Purusha.MADHYAMA, Lakara.LIT, pada = PadaType.PARASMAIPADA))
        assertTrue(listOf("8.2.40", "8.3.13", "6.3.112").all { it in form.applications.map { a -> a.sutra } })
        assertTrue("6.3.111" !in form.applications.map { it.sutra })
        val withIt = TingantaEngine(config = DerivationConfig(alternativeChoices = mapOf("7.2.63" to 0)))
        fun thal(root: String) = withIt.derive(TingantaDerivationRequest(root, Vacana.EKAVACANA, Purusha.MADHYAMA, Lakara.LIT, pada = PadaType.PARASMAIPADA)).final.surface
        assertEquals("उवहिथ", thal("वह्"))
        assertEquals("ददिथ", thal("दा"))
        // ṛ-final roots and the krādi stay aniṭ.
        assertEquals("चकर्थ", thal("कृ"))
    }

    private fun first3(root: String, pada: PadaType = PadaType.PARASMAIPADA) = listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA)
        .joinToString(" ") { engine.derive(TingantaDerivationRequest(root, it, Purusha.PRATHAMA, Lakara.LIT, pada = pada)).final.surface }

    @Test fun `the root takes guna before an apit ending and not before a kit one`() {
        assertEquals("बुबोध बुबुधतुः बुबुधुः", first3("बुध्"))
        assertEquals("बिभेद बिभिदतुः बिभिदुः", first3("भिद्"))
    }

    @Test fun `vowel-initial roots reduplicate with 7_4_70 and 6_4_78`() {
        assertEquals("आस आसतुः आसुः", first3("अस्"))
        assertEquals("आट आटतुः आटुः", first3("अट्"))
        assertEquals("इयेष ईषतुः ईषुः", first3("इष्"))
        assertEquals("उवोख ऊखतुः ऊखुः", first3("उख्"))
    }

    @Test fun `grahadi and abhyasa shortening of e`() {
        assertEquals("जग्राह जगृहतुः जगृहुः", first3("ग्रह्"))
        assertEquals("सिषेवे सिषेवाते सिषेविरे", first3("सेव्", PadaType.ATMANEPADA))
    }

    @Test fun `heavy ich-initial roots take am and an auxiliary in lit`() {
        assertEquals("एधाञ्चक्रे एधाञ्चक्राते एधाञ्चक्रिरे", first3("एध्", PadaType.ATMANEPADA))
        assertEquals("ईक्षाञ्चक्रे", first3("ईक्ष्", PadaType.ATMANEPADA).split(" ").first())
        assertEquals("कासाञ्चक्रे", first3("कास्", PadaType.ATMANEPADA).split(" ").first())
        // 3.1.40 कृञ्: कृ, भू and अस्; 1.3.63 gives only कृ the main root's pada.
        assertEquals(listOf("एधाञ्चक्रे", "एधाम्बभूव", "एधामास"),
            engine.forms(TingantaDerivationRequest("एध्", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LIT, pada = PadaType.ATMANEPADA)))
    }

    @Test fun `forms lists every optional form and leaves out sound variants`() {
        fun thal(root: String) = engine.forms(TingantaDerivationRequest(root, Vacana.EKAVACANA, Purusha.MADHYAMA, Lakara.LIT, pada = PadaType.PARASMAIPADA))
        assertEquals(listOf("उवोढ", "उवहिथ"), thal("वह्"))
        assertEquals(listOf("ददाथ", "ददिथ"), thal("दा"))
        assertEquals(listOf("चकर्थ"), thal("कृ"))
        assertTrue("चकर्त्थ" in engine.forms(TingantaDerivationRequest("कृ", Vacana.EKAVACANA, Purusha.MADHYAMA, Lakara.LIT,
            pada = PadaType.PARASMAIPADA), phoneticVariants = true))
    }

    @Test fun `a khay after a shar stays in the abhyasa`() {
        assertEquals("तस्थौ तस्थतुः तस्थुः", paradigm("ष्ठा").split(" ").take(3).joinToString(" "))
        assertTrue("7.4.61" in sutras("ष्ठा", Vacana.EKAVACANA))
    }

    @Test fun `r and rcch take guna in lit and dvihal roots take nut after the lengthened abhyasa`() {
        // 7.4.11 ऋच्छत्यॄताम्, 7.2.115 before णल्, 7.2.66 इट् before थल् for ऋ.
        assertEquals("आर आरतुः आरुः आरिथ आरथुः आर आर आरिव आरिम", paradigm("ऋ"))
        assertTrue(listOf("7.4.11", "6.1.101").all { it in sutras("ऋ", Vacana.DVIVACANA) })
        // 7.4.71 तस्मान्नुड् द्विहलः.
        assertEquals("आनर्छ आनर्छतुः आनर्छुः", paradigm("ऋच्छ्").split(" ").take(3).joinToString(" "))
        assertTrue(listOf("7.4.11", "7.4.71").all { it in sutras("ऋच्छ्", Vacana.DVIVACANA) })
        assertEquals("आनर्च आनर्चतुः आनर्चुः", paradigm("अर्च्").split(" ").take(3).joinToString(" "))
        // ॠ-final: vṛddhi before ṇit णल्, guṇa elsewhere, even before kit.
        assertEquals("शशार शशरतुः शशरुः शशरिथ शशरथुः शशर शशर शशरिव शशरिम", paradigm("शॄ"))
        assertEquals("आदिथ", paradigm("अद्").split(" ")[3])
    }

    @Test fun `a causative root takes am in lit and ni becomes ay before it`() {
        // 3.1.35 कासप्रत्ययादाममन्त्रे लिटि, 6.4.55 अयामन्ताल्वाय्येत्न्विष्णुषु, 2.4.81, 3.1.40.
        fun causative(root: String, pada: PadaType) = engine.deriveExplicitSanadi(TingantaDerivationRequest(root, Vacana.EKAVACANA,
            Purusha.PRATHAMA, Lakara.LIT, pada = pada, sanadiPratyayas = listOf("णिच्")))
        assertEquals("भावयाञ्चकार", causative("भू", PadaType.PARASMAIPADA).final.surface)
        assertEquals("कारयाञ्चक्रे", causative("कृ", PadaType.ATMANEPADA).final.surface)
        assertEquals("पाचयाञ्चकार", causative("पच्", PadaType.PARASMAIPADA).final.surface)
        assertEquals(listOf("भावयाञ्चकार", "भावयाम्बभूव", "भावयामास"), engine.forms(TingantaDerivationRequest("भू", Vacana.EKAVACANA,
            Purusha.PRATHAMA, Lakara.LIT, pada = PadaType.PARASMAIPADA, sanadiPratyayas = listOf("णिच्"))))
    }

    @Test fun `desiderative and intensive roots take am in lit`() {
        fun forms(root: String, sanadi: String, pada: PadaType, vacana: Vacana = Vacana.EKAVACANA) = engine.forms(
            TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, Lakara.LIT, pada = pada, sanadiPratyayas = listOf(sanadi)))
        // 3.1.35 with सन्; the सन् abhyāsa keeps its उ (7.4.73 is for the लिट् abhyāsa only).
        assertEquals(listOf("बुभूषाञ्चकार", "बुभूषाम्बभूव", "बुभूषामास"), forms("भू", "सन्", PadaType.PARASMAIPADA))
        assertEquals("बुभूषाञ्चक्रुः", forms("भू", "सन्", PadaType.PARASMAIPADA, Vacana.BAHUVACANA).first())
        assertEquals(listOf("पिपक्षाञ्चकार", "पिपक्षाम्बभूव", "पिपक्षामास"), forms("पच्", "सन्", PadaType.PARASMAIPADA))
        // 1.2.9 इको झल्: सन् is kit after जि, so no guṇa; 6.4.16 lengthens.
        assertEquals("जिगीषाञ्चकार", forms("जि", "सन्", PadaType.PARASMAIPADA).first())
        // यङ् is Ātmanepada; 1.3.63 gives कृ its pada, भू and अस् stay parasmaipada.
        assertEquals(listOf("बोभूयाञ्चक्रे", "बोभूयाम्बभूव", "बोभूयामास"), forms("भू", "यङ्", PadaType.ATMANEPADA))
    }
}
