package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 6.1.134, 6.1.136 and 8.3.44 with the Kāśikā's examples. */
class SutAcrossAugmentTest {
    private val engine = SandhiEngine()
    private val tinganta = TingantaEngine()

    private fun prefix(surface: String) = SandhiEngine.Pada(
        DerivationTerm("p", surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = setOf(Samjna.UPASARGA))

    private fun joined(left: String, lakara: Lakara, vararg senses: DerivationalEnvironment, vacana: Vacana = Vacana.EKAVACANA,
        purusha: Purusha = Purusha.PRATHAMA, pada: PadaType = PadaType.PARASMAIPADA, dhatu: String = "डुकृञ्", said: Boolean = true): Set<String> {
        val request = TingantaDerivationRequest(dhatu, vacana, purusha, lakara, pada = pada,
            environments = if (said && lakara == Lakara.LIT) setOf(SASUTKA) else emptySet())
        return tinganta.deriveAll(request).flatMap { verb ->
            engine.joinAll(listOf(prefix(left), engine.padaFromDerivation(verb, "v")), SpeechBoundary.AVASANA, environments = senses.toSet() + KRIYAYOGA)
        }.withoutIndependentOptions().map(engine::render).toSet()
    }

    /** The optional homorganic nasal (8.4.59) aside. */
    private fun assertHas(form: String, forms: Set<String>) =
        assertTrue(form in forms || form.replace("संच", "सञ्च") in forms, "$form not in $forms")

    @Test fun `sut stands before the k across at (6_1_136)`() {
        assertEquals(setOf("समस्करोत्", "समस्करोद्"), joined("सम्", Lakara.LANG, BHUSHANA).filter { it.last() != 'ँ' }.toSet() )
        assertHas("समस्कार्षीत्", joined("सम्", Lakara.LUNG, BHUSHANA))
        assertHas("उपास्करोत्", joined("उप", Lakara.LANG, PRATIYATNA_VAIKRTA_VAKYADHYAHARA))
        assertHas("समस्कृत", joined("सम्", Lakara.LUNG, BHUSHANA, pada = PadaType.ATMANEPADA))
        val pari = joined("परि", Lakara.LANG, BHUSHANA)
        assertHas("पर्यष्करोत्", pari)
        assertHas("पर्यस्करोत्", pari)
    }

    @Test fun `sut stands before the k across the abhyasa (6_1_136, 7_2_13 and 7_4_10 varttikas)`() {
        assertHas("संचस्कार", joined("सम्", Lakara.LIT, BHUSHANA))
        assertHas("परिचस्कार", joined("परि", Lakara.LIT, BHUSHANA))
        assertHas("संचस्करतुः", joined("सम्", Lakara.LIT, BHUSHANA, vacana = Vacana.DVIVACANA))
        assertHas("संचस्करुः", joined("सम्", Lakara.LIT, BHUSHANA, vacana = Vacana.BAHUVACANA))
        assertHas("संचस्करिथ", joined("सम्", Lakara.LIT, BHUSHANA, purusha = Purusha.MADHYAMA))
        assertHas("संचस्करिव", joined("सम्", Lakara.LIT, BHUSHANA, purusha = Purusha.UTTAMA, vacana = Vacana.DVIVACANA))
        assertHas("संचस्करिम", joined("सम्", Lakara.LIT, BHUSHANA, purusha = Purusha.UTTAMA, vacana = Vacana.BAHUVACANA))
    }

    @Test fun `no sut without the sense, nor in a perfect derived without it`() {
        assertTrue(joined("सम्", Lakara.LANG).none { "स्क" in it })
        assertTrue(joined("सम्", Lakara.LIT).none { "स्क" in it })
        assertTrue(joined("सम्", Lakara.LIT, BHUSHANA, vacana = Vacana.DVIVACANA, said = false).none { "स्क" in it })
        assertTrue(joined("सम्", Lakara.LIT, BHUSHANA, purusha = Purusha.MADHYAMA, said = false).none { "स्क" in it })
        assertEquals(listOf("चक्रतुः"), tinganta.forms(TingantaDerivationRequest("डुकृञ्", Vacana.DVIVACANA, lakara = Lakara.LIT, pada = PadaType.PARASMAIPADA)))
    }

    @Test fun `the su of sah goes before a vowel to fill the quarter (6_1_134)`() {
        fun pronoun(stem: String, id: String) = engine.padaFromDerivation(
            SubantaEngine().derive(SubantaDerivationRequest(stem, Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS)), id).copy(visargaSource = VisargaSource.ESTABLISHED_RU)
        fun word(surface: String) = SandhiEngine.Pada(DerivationTerm("r", surface, TermKind.PRATIPADIKA, upadesha = surface))
        assertEquals("सैष", engine.render(engine.join(pronoun("तद्", "l"), word("एष"), environments = setOf(PADAPURANA))))
        assertEquals("सेद्", engine.render(engine.join(pronoun("तद्", "l"), word("इद्"), environments = setOf(PADAPURANA))))
        assertTrue("6.1.134" !in engine.join(pronoun("तद्", "l"), word("इव")).applications.map { it.sutra })
        assertTrue("6.1.134" !in engine.join(pronoun("एतद्", "l"), word("इव"), environments = setOf(PADAPURANA)).applications.map { it.sutra })
    }

    @Test fun `a word in is or us optionally takes ssa when construed (8_3_44)`() {
        fun forms(stem: String, affix: Samjna?, vararg senses: DerivationalEnvironment) = engine.joinAll(listOf(
            SandhiEngine.Pada(DerivationTerm("l", stem, TermKind.PRATIPADIKA, upadesha = stem), samjnas = setOfNotNull(affix)),
            SandhiEngine.Pada(DerivationTerm("r", "करोति", TermKind.PRATIPADIKA, upadesha = "करोति"))), environments = senses.toSet())
            .withoutIndependentOptions().map(engine::render).toSet()
        val sarpis = forms("सर्पिस्", Samjna.ISI, SAMARTHYA)
        assertTrue("सर्पिष्करोति" in sarpis && "सर्पिःकरोति" in sarpis, sarpis.toString())
        val yajus = forms("यजुस्", Samjna.USI, SAMARTHYA)
        assertTrue("यजुष्करोति" in yajus && "यजुःकरोति" in yajus, yajus.toString())
        assertFalse("सर्पिष्करोति" in forms("सर्पिस्", Samjna.ISI))
        assertFalse("सर्पिष्करोति" in forms("सर्पिस्", null, SAMARTHYA))
    }
}
