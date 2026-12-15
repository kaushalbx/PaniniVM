package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya2.pada4.AtmanepadesvAnyatarasyamSutra
import dev.panini.ashtadhyayi.adhyaya2.pada4.LungiCaSutra
import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** The चङ् aorist (3.1.48 with 7.4.1, 6.4.51, 6.1.11, 7.4.93–94), 7.2.38 वॄतो वा and 2.4.44. */
class CangAoristTest {
    private val engine = TingantaEngine()

    private fun lung(root: String, vacana: Vacana = Vacana.EKAVACANA, sanadi: List<String> = emptyList(),
        pada: PadaType = PadaType.PARASMAIPADA, gana: DhatuGana? = null) =
        engine.derive(TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, Lakara.LUNG, pada = pada,
            sanadiPratyayas = sanadi, gana = gana))

    @Test fun `nyanta roots reduplicate with sanvadbhava and lengthening`() {
        assertEquals("अचीकरत्", lung("कृ", sanadi = listOf("णिच्")).final.surface)
        assertEquals("अचीकरताम्", lung("कृ", Vacana.DVIVACANA, listOf("णिच्")).final.surface)
        assertEquals("अचीकरन्", lung("कृ", Vacana.BAHUVACANA, listOf("णिच्")).final.surface)
        assertEquals("अबीभवत्", lung("भू", sanadi = listOf("णिच्")).final.surface)
        assertEquals("अपीपठत्", lung("पठ्", sanadi = listOf("णिच्")).final.surface)
        assertEquals("अजीगमत्", lung("गम्", sanadi = listOf("णिच्")).final.surface)
        val applied = lung("कृ", sanadi = listOf("णिच्")).applications.map { it.sutra }
        for (s in listOf("3.1.48", "7.4.1", "6.4.51", "6.1.11", "7.4.93", "7.4.94")) assertTrue(s in applied, s)
    }

    @Test fun `curadi roots - heavy root syllable keeps a short abhyasa`() {
        assertEquals("अचूचुरत्", lung("चुर्").final.surface)
        assertEquals("अचिचिन्तत्", lung("चिन्त्").final.surface)
        assertFalse("7.4.93" in lung("चिन्त्").applications.map { it.sutra })
    }

    @Test fun `shri dru sru take cang without nic`() {
        assertEquals("अशिश्रियत्", lung("श्रि").final.surface)
        assertEquals("अदुद्रुवत्", lung("द्रु").final.surface)
    }

    @Test fun `7 2 38 lengthens it optionally after rr-final roots but not before parasmaipada sic`() {
        assertEquals("अस्तरीष्ट", lung("स्तॄ", pada = PadaType.ATMANEPADA).final.surface)
        assertTrue("7.2.38" in lung("स्तॄ", pada = PadaType.ATMANEPADA).applications.map { it.sutra })
        assertEquals("अस्तारीत्", lung("स्तॄ").final.surface)
        // वृञ् (svādi) is seṭ: अवारीत्; the bhvādi वृ संवरणे is aniṭ: अवार्षीत्.
        assertEquals("अवारीत्", lung("वृ", gana = DhatuGana.SVADI).final.surface)
        assertEquals("अवार्षीत्", lung("वृ").final.surface)
    }

    @Test fun `2 4 43 is nitya in parasmaipada and 2 4 44 optional in atmanepada`() {
        val han = DerivationTerm("dhatu", "हन्", TermKind.DHATU, upadesha = "हनँ", gana = DhatuGana.ADADI)
        fun state(pada: PadaType) = DerivationState(listOf(han),
            context = DerivationalContext(rupa = Rupa(lakara = Lakara.LUNG, pada = pada)))
        assertTrue(LungiCaSutra.matches(state(PadaType.PARASMAIPADA)))
        assertFalse(LungiCaSutra.matches(state(PadaType.ATMANEPADA)))
        assertTrue(AtmanepadesvAnyatarasyamSutra.matches(state(PadaType.ATMANEPADA)))
        assertTrue(AtmanepadesvAnyatarasyamSutra.optional)
        val vadha = AtmanepadesvAnyatarasyamSutra.apply(state(PadaType.ATMANEPADA)).state.terms.single()
        assertEquals("वध", vadha.surface)
    }

    @Test fun `7 4 3 makes the upadha shortening optional for bhraj and the others`() {
        val nic = listOf("णिच्")
        // The option taken: भ्राज्/भास् shortened despite 7.4.2; the rest keep the long vowel.
        assertEquals("अबिभ्रजत्", lung("भ्राज्", sanadi = nic, gana = DhatuGana.BHVADI).final.surface)
        assertEquals("अदिदीपत्", lung("दीप्", sanadi = nic).final.surface)
        assertEquals("अपिपीडत्", lung("पीड्", sanadi = nic).final.surface)
        assertEquals("अजिजीवत्", lung("जीव्", sanadi = nic).final.surface)
        assertTrue("7.4.3" in lung("दीप्", sanadi = nic).applications.map { it.sutra })
        // The option declined: 7.4.1 (with 7.4.93–94) or 7.4.2 as usual.
        val declined = TingantaEngine(config = DerivationConfig(alternativeChoices = mapOf("7.4.3" to 1)))
        fun alt(root: String) = declined.derive(TingantaDerivationRequest(root, Vacana.EKAVACANA, Purusha.PRATHAMA,
            Lakara.LUNG, pada = PadaType.PARASMAIPADA, sanadiPratyayas = nic)).final.surface
        assertEquals("अदीदिपत्", alt("दीप्"))
        assertEquals("अपीपिडत्", alt("पीड्"))
        assertEquals("अबभ्राजत्", alt("भ्राज्"))
    }
}
