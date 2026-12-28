package dev.panini.derivation

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** The sūtras of 6.3.109–6.3.136 and 6.4.136 that lengthen or replace, with the Kāśikā's examples. */
class SamhitaDirghaTest {
    private fun pada(id: String, form: String, rupa: Rupa = Rupa(), upadesha: String = form, nipata: Boolean = false) =
        SandhiEngine.Pada(DerivationTerm(id, form, TermKind.PRATIPADIKA, upadesha = upadesha), rupa = rupa, samjnas = if (nipata) setOf(Samjna.NIPATA) else emptySet())

    private fun rk(left: SandhiEngine.Pada, right: String, vararg said: DerivationalEnvironment, upadesha: String = right): String {
        val engine = SandhiEngine()
        return engine.render(engine.join(left, pada("r", right, upadesha = upadesha), environments = said.toSet()))
    }

    private val lat = Rupa(lakara = Lakara.LAT, purusha = Purusha.UTTAMA, vacana = Vacana.BAHUVACANA)

    @Test fun `the named words and endings in a rk (6_3_133)`() {
        assertEquals("तूनः", rk(pada("l", "तु"), "नः", RK))
        assertEquals("मक्षूगोमन्तम्", rk(pada("l", "मक्षु"), "गोमन्तम्", RK))
        assertEquals("अत्रागौः", rk(pada("l", "अत्र"), "गौः", RK))
        val said = Rupa(lakara = Lakara.LOT, purusha = Purusha.MADHYAMA, vacana = Vacana.BAHUVACANA)
        assertEquals("भरताजातवेदसम्", rk(pada("l", "भरत", said), "जातवेदसम्", RK))
        assertEquals("शृणोतग्रावाणः", rk(pada("l", "शृणोत", said), "ग्रावाणः", RK))
        assertEquals("अत्रगौः", rk(pada("l", "अत्र"), "गौः"))
    }

    @Test fun `before su, in a verb of two vowels, and in a particle (6_3_134 to 6_3_136)`() {
        assertEquals("अभीषु", rk(pada("l", "अभि"), "सु", MANTRA, CHANDAS, upadesha = "सुञ्"))
        assertEquals("विद्माहि", rk(pada("l", "विद्म", lat), "हि", RK))
        assertEquals("विद्महि", rk(pada("l", "विद्म", lat), "हि"))
        assertEquals("यक्षिच", rk(pada("l", "यक्षि", lat), "च", RK))
        assertEquals("एवाते", rk(pada("l", "एव", nipata = true), "ते", RK))
        assertEquals("एवते", rk(pada("l", "एव"), "ते", RK))
    }

    @Test fun `before matup and valac (6_3_118 to 6_3_120, 6_3_131)`() {
        fun matup(stem: String, vararg said: DerivationalEnvironment) = TaddhitaEngine().derive(stem, Samjna.MATUP, said.toSet()).final.surface
        assertEquals("उदुम्बरावत्", matup("उदुम्बर", SAMJNA))
        assertEquals("अमरावत्", matup("अमर", SAMJNA))
        assertEquals("अजिरवत्", matup("अजिर", SAMJNA))
        assertEquals("वलयवत्", matup("वलय"))
        assertEquals("शरावत्", matup("शर", SAMJNA))
        assertEquals("अश्वावत्", matup("अश्व", MANTRA))
        assertEquals("अश्ववत्", matup("अश्व"))
        fun valac(stem: String, vararg said: DerivationalEnvironment) =
            TaddhitaEngine().deriveAll(TaddhitaDerivationRequest(stem, DerivationalMeaning.MATVARTHA, environments = said.toSet())).map { it.final.surface }.toSet()
        for ((stem, form) in listOf("कृषि" to "कृषीवल", "आसुति" to "आसुतीवल", "रजस्" to "रजस्वल", "परिषद्" to "परिषद्वल", "भ्रातृ" to "भ्रातृवल", "उत्साह" to "उत्साहवल")) assertTrue(form in valac(stem), "$form ${valac(stem)}")
        assertTrue("दन्तावल" in valac("दन्त", SAMJNA))
        assertFalse("दन्तावल" in valac("दन्त"))
    }

    private fun forms(stem: String, v: Vibhakti, n: Vacana, linga: Linga = Linga.PUMS, said: Set<DerivationalEnvironment> = emptySet()) =
        SubantaEngine().deriveAll(SubantaDerivationRequest(stem, v, n, linga, environments = said)).filter { r -> r.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57") } }.map { it.final.surface }.toSet()

    @Test fun `case forms (6_3_110, 6_3_132, 6_4_136)`() {
        assertEquals(setOf("ओषधीभिः"), forms("ओषधि", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.STRI, setOf(MANTRA)))
        assertEquals(setOf("ओषधिभिः"), forms("ओषधि", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.STRI))
        assertEquals(setOf("ओषधिः"), forms("ओषधि", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.STRI, setOf(MANTRA)))
        assertEquals(setOf("राज्ञि", "राजनि"), forms("राजन्", Vibhakti.SAPTAMI, Vacana.EKAVACANA))
        assertEquals(setOf("साम्नी", "सामनी"), forms("सामन्", Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.NAPUMSAKA))
        assertEquals(setOf("आत्मनि"), forms("आत्मन्", Vibhakti.SAPTAMI, Vacana.EKAVACANA))
        assertEquals(setOf("द्व्यह्ने", "द्व्यह्नि", "द्व्यहनि"), forms("द्व्यह्न", Vibhakti.SAPTAMI, Vacana.EKAVACANA))
        assertEquals(setOf("पूर्वाह्णे"), forms("पूर्वाह्ण", Vibhakti.SAPTAMI, Vacana.EKAVACANA))
    }

    @Test fun `sah in the Veda (6_3_113)`() {
        fun all(samjna: Samjna, vararg said: DerivationalEnvironment) = KrdantaEngine().deriveAll(KrdantaDerivationRequest("01.0988", samjna, environments = said.toSet())).map { it.final.surface }.toSet()
        assertTrue(all(Samjna.KTVA, CHANDAS).containsAll(setOf("साढ्वा", "साढ्यै")), all(Samjna.KTVA, CHANDAS).toString())
        assertTrue("सोढ्वा" in all(Samjna.KTVA))
        assertTrue("साढृ" in all(Samjna.TRC, CHANDAS), all(Samjna.TRC, CHANDAS).toString())
    }

    @Test fun `words right as the learned say them (6_3_109)`() {
        fun compound(first: String, second: String, vararg said: SamasaSemanticRelation) = SamasaEngine().derive(
            listOf(SamasaPada(first, Vibhakti.PRATHAMA), SamasaPada(second, Vibhakti.PRATHAMA)), SamasaType.BAHUVRIHI, semanticRelations = said.toSet()).final.surface
        assertEquals("पृषोदरः", compound("पृषत्", "उदर"))
    }

    @Test fun `sas after many and few (5_4_42)`() {
        for ((stem, form) in listOf("बहु" to "बहुशः", "अल्प" to "अल्पशः", "स्तोक" to "स्तोकशः", "पाद" to "पादशः"))
            assertEquals(form, TaddhitaEngine().deriveShas(stem).final.surface)
    }
}
