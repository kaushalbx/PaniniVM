package dev.panini.derivation

import kotlin.test.*

class PurvapadaNatvaTest {
    private val engine = SandhiEngine()
    private fun samasa(left: String, right: String, vararg env: DerivationalEnvironment) =
        engine.joinSamasaMembers(left, right, environments = env.toSet()).final.surface

    @Test fun `vana after the listed prior members takes nna (8_4_5)`() {
        assertEquals("इक्षुवणम्", samasa("इक्षु", "वनम्"))
        assertEquals("प्रवणम्", samasa("प्र", "वनम्"))
        assertEquals("आम्रवणम्", samasa("आम्र", "वनम्"))
        assertEquals("खदिरवणम्", samasa("खदिर", "वनम्"))
    }

    @Test fun `vana after other members keeps na`() {
        assertEquals("देववनम्", samasa("देव", "वनम्"))
    }

    @Test fun `ahna after an a-final member with r takes nna (8_4_7)`() {
        assertEquals("पूर्वाह्णः", samasa("पूर्व", "अह्नः"))
        assertEquals("अपराह्णः", samasa("अपर", "अह्नः"))
        assertEquals("मध्याह्नः", samasa("मध्य", "अह्नः"))
    }

    @Test fun `vana after a herb or tree optionally takes nna (8_4_6)`() {
        val forms = engine.joinAll(listOf(
            SandhiEngine.Pada(DerivationTerm("l", "शिरीष", TermKind.PRATIPADIKA)),
            SandhiEngine.Pada(DerivationTerm("r", "वनम्", TermKind.PRATIPADIKA))),
            environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA, DerivationalEnvironment.OSHADHI_VANASPATI))
            .withoutIndependentOptions().map(engine::render).toSet()
        assertEquals(setOf("शिरीषवणम्", "शिरीषवनम्"), forms)
    }
}

class PurvapadaNatvaMeaningTest {
    private val engine = SandhiEngine()
    private fun forms(left: String, right: String, vararg env: DerivationalEnvironment) = engine.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("l", left, TermKind.PRATIPADIKA)), SandhiEngine.Pada(DerivationTerm("r", right, TermKind.PRATIPADIKA))),
        environments = env.toSet() + DerivationalEnvironment.SAMASA_PURVAPADA).withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `in a name the prior member's r reaches the later na (8_4_3)`() {
        assertEquals(setOf("शूर्पणखा"), forms("शूर्प", "नखा", DerivationalEnvironment.SAMJNA))
        assertEquals(setOf("शूर्पनखा"), forms("शूर्प", "नखा"))
    }

    @Test fun `not after a ga-final prior member (8_4_3 agah)`() {
        assertFalse(forms("ऋग्", "अयनम्", DerivationalEnvironment.SAMJNA).any { "ण" in it })
    }

    @Test fun `vana after the listed members in a name (8_4_4)`() {
        assertEquals(setOf("मिश्रकावणम्"), forms("मिश्रका", "वनम्", DerivationalEnvironment.SAMJNA))
        assertEquals(setOf("अग्रेवणम्"), forms("अग्रे", "वनम्", DerivationalEnvironment.SAMJNA))
    }

    @Test fun `vahana after what it carries (8_4_8)`() {
        assertEquals(setOf("इक्षुवाहणम्"), forms("इक्षु", "वाहनम्", DerivationalEnvironment.AHITA))
    }

    @Test fun `pana for a country, and optionally for drinking (8_4_9, 8_4_10)`() {
        assertEquals(setOf("क्षीरपाणाः"), forms("क्षीर", "पानाः", DerivationalEnvironment.DESHA))
        assertEquals(setOf("क्षीरपाणम्", "क्षीरपानम्"), forms("क्षीर", "पानम्", DerivationalEnvironment.BHAVA_KARANA))
    }
}

class AniLotTest {
    private val engine = SandhiEngine()
    private fun dhatu(upadesha: String) = dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == upadesha }

    @Test fun `the loT ending aani after an upasarga with r takes nna (8_4_16)`() {
        assertEquals("प्रभवाणि", engine.joinPrefix("प्र", "भवानि", dhatu("भू")))
        assertEquals("परिभवाणि", engine.joinPrefix("परि", "भवानि", dhatu("भू")))
        assertEquals("प्रयाणि", engine.joinPrefix("प्र", "यानि", dhatu("या")))
    }

    @Test fun `not across a consonant outside 8_4_2`() {
        assertEquals("प्रगच्छानि", engine.joinPrefix("प्र", "गच्छानि", dhatu("गमॢँ")))
    }
}
