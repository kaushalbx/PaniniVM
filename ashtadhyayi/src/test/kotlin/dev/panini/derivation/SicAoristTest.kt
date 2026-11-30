package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * The सिच् aorist (लुङ्): 3.1.44 with इट् (7.2.35), ईट् (7.3.96), the vṛddhi rules 7.2.1–7.2.7, सक् (7.2.73),
 * जुस् (3.4.109), the सिच् lopas 8.2.26–28, kit सिच् in the ātmanepada (1.2.11–12) and वध for हन् (2.4.43).
 * Forms follow the Siddhāntakaumudī.
 */
class SicAoristTest {
    private val engine = TingantaEngine()

    private fun paradigm(root: String, pada: PadaType, gana: DhatuGana? = null): String =
        listOf(Purusha.PRATHAMA, Purusha.MADHYAMA, Purusha.UTTAMA).flatMap { purusha ->
            listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA).map { vacana ->
                engine.derive(TingantaDerivationRequest(root, vacana, purusha, Lakara.LUNG, pada = pada, gana = gana)).final.surface
            }
        }.joinToString(" ")

    private fun sutras(root: String, pada: PadaType = PadaType.PARASMAIPADA, vacana: Vacana = Vacana.EKAVACANA) =
        engine.derive(TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, Lakara.LUNG, pada = pada))
            .applications.map { it.sutra }

    @Test fun `set root takes it, iit and optional vrddhi of a light a`() {
        assertEquals("अपाठीत् अपाठिष्टाम् अपाठिषुः अपाठीः अपाठिष्टम् अपाठिष्ट अपाठिषम् अपाठिष्व अपाठिष्म",
            paradigm("पठ्", PadaType.PARASMAIPADA))
        val applied = sutras("पठ्")
        for (s in listOf("3.1.44", "7.2.35", "7.2.7", "7.3.96", "8.2.28", "6.1.101")) assertTrue(s in applied, s)
        // 7.2.7 is optional (विभाषा): अपठीत् is the other form.
        assertTrue(dev.panini.ashtadhyayi.adhyaya7.pada2.AtoHaladerLaghohSutra.optional)
    }

    @Test fun `ajanta roots take vrddhi before parasmaipada sic`() {
        assertEquals("अनैषीत् अनैष्टाम् अनैषुः अनैषीः अनैष्टम् अनैष्ट अनैषम् अनैष्व अनैष्म", paradigm("नी", PadaType.PARASMAIPADA))
        assertEquals("अकार्षीत् अकार्ष्टाम् अकार्षुः", paradigm("कृ", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अश्रौषीत्", paradigm("श्रु", PadaType.PARASMAIPADA).substringBefore(" "))
        assertTrue("7.2.1" in sutras("नी") && "3.4.109" in sutras("नी", vacana = Vacana.BAHUVACANA))
    }

    @Test fun `halanta roots - 7 2 3 vrddhi, 7 2 4 before it, 7 2 2 and guna`() {
        assertEquals("अवादीत् अवादिष्टाम् अवादिषुः", paradigm("वद्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अव्राजीत्", paradigm("व्रज्", PadaType.PARASMAIPADA).substringBefore(" "))
        assertEquals("अपाक्षीत् अपाक्ताम् अपाक्षुः", paradigm("पच्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अभैत्सीत् अभैत्ताम् अभैत्सुः", paradigm("भिद्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अधाक्षीत् अदाग्धाम् अधाक्षुः", paradigm("दह्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अच्छैत्सीत्", paradigm("छिद्", PadaType.PARASMAIPADA).substringBefore(" "))
        // 7.2.4 नेटि: no vṛddhi before इट्-सिच्; 7.3.86 guṇa instead.
        assertEquals("अदेवीत् अदेविष्टाम् अदेविषुः", paradigm("दिव्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अज्वालीत्", paradigm("ज्वल्", PadaType.PARASMAIPADA).substringBefore(" "))
        assertTrue("8.2.26" in sutras("भिद्", vacana = Vacana.DVIVACANA))
    }

    @Test fun `7 2 5 keeps jagr from vrddhi and 7 2 73 gives sak`() {
        assertEquals("अजागरीत्", paradigm("जागृ", PadaType.PARASMAIPADA).substringBefore(" "))
        assertEquals("अयंसीत् अयंसिष्टाम् अयंसिषुः", paradigm("यम्", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अनंसीत्", paradigm("नम्", PadaType.PARASMAIPADA).substringBefore(" "))
        assertEquals("अयासीत् अयासिष्टाम् अयासिषुः", paradigm("या", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertTrue("7.2.73" in sutras("या"))
    }

    @Test fun `2 4 43 replaces han with vadha in lung`() {
        assertEquals("अवधीत् अवधिष्टाम् अवधिषुः अवधीः अवधिष्टम् अवधिष्ट अवधिषम् अवधिष्व अवधिष्म",
            paradigm("हन्", PadaType.PARASMAIPADA))
        val applied = sutras("हन्")
        assertTrue("2.4.43" in applied && "6.4.48" in applied)
        assertFalse("7.2.7" in applied)
    }

    @Test fun `sic luk roots are unchanged`() {
        assertEquals("अभूत् अभूताम् अभूवन्", paradigm("भू", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अदात् अदाताम् अदुः", paradigm("दा", PadaType.PARASMAIPADA).split(" ").take(3).joinToString(" "))
    }

    @Test fun `atmanepada sic - guna, kit sic by 1 2 11 and 1 2 12, and 8 2 27`() {
        assertEquals("अनेष्ट अनेषाताम् अनेषत अनेष्ठाः अनेषाथाम् अनेध्वम् अनेषि अनेष्वहि अनेष्महि", paradigm("नी", PadaType.ATMANEPADA))
        assertEquals("अकृत अकृषाताम् अकृषत अकृथाः अकृषाथाम् अकृध्वम् अकृषि अकृष्वहि अकृष्महि", paradigm("कृ", PadaType.ATMANEPADA))
        assertEquals("अभित्त अभित्साताम् अभित्सत अभित्थाः अभित्साथाम् अभिद्ध्वम् अभित्सि अभित्स्वहि अभित्स्महि", paradigm("भिद्", PadaType.ATMANEPADA))
        assertEquals("अपक्त अपक्षाताम् अपक्षत", paradigm("पच्", PadaType.ATMANEPADA).split(" ").take(3).joinToString(" "))
        assertEquals("अलब्ध अलप्साताम् अलप्सत अलब्धाः अलप्साथाम् अलब्ध्वम् अलप्सि अलप्स्वहि अलप्स्महि", paradigm("लभ्", PadaType.ATMANEPADA))
        assertEquals("अपविष्ट अपविषाताम् अपविषत", paradigm("पू", PadaType.ATMANEPADA).split(" ").take(3).joinToString(" "))
        assertEquals("ऐधिष्ट ऐधिषाताम् ऐधिषत", paradigm("एध्", PadaType.ATMANEPADA).split(" ").take(3).joinToString(" "))
        assertTrue("1.2.12" in sutras("कृ", PadaType.ATMANEPADA) && "8.2.27" in sutras("कृ", PadaType.ATMANEPADA))
        assertTrue("1.2.11" in sutras("भिद्", PadaType.ATMANEPADA))
        // 7.2.42 is limited to वृ and the ॠ-final roots: नी stays aniṭ.
        assertFalse("7.2.42" in sutras("नी", PadaType.ATMANEPADA))
    }
}
