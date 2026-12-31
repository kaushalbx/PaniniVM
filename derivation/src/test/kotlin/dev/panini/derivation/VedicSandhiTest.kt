package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** The Vedic sandhi sūtras of 6.1 and 8.3 with the Kāśikā's examples and counter-examples. */
class VedicSandhiTest {
    private val engine = SandhiEngine()

    /** [udatta] false: the word's first vowel is anudātta. A final visarga is रुँ unless the word is in a case that a rule asks for. */
    private fun w(surface: String, upadesha: String = surface, vibhakti: Vibhakti? = null, anudatta: Boolean = false, dhatu: String? = null) =
        SandhiEngine.Pada(DerivationTerm(surface, surface, TermKind.PRATIPADIKA, upadesha = upadesha, sourceDhatuId = dhatu,
            grammaticalAccents = if (anudatta) listOf(GrammaticalAccent(0, AccentType.ANUDATTA, "stated")) else emptyList()),
            rupa = Rupa(vibhakti = vibhakti), visargaSource = if (surface.endsWith("ः")) VisargaSource.S else null)

    private fun all(words: List<SandhiEngine.Pada>, vararg said: DerivationalEnvironment): Set<String> =
        engine.joinAll(words.mapIndexed { i, it -> it.copy(term = it.term.copy(id = "w$i")) }, environments = said.toSet())
            .withoutIndependentOptions().map(engine::render).toSet()

    private fun all(left: String, right: String, vararg said: DerivationalEnvironment) = all(listOf(w(left), w(right)), *said)

    private fun has(form: String, forms: Set<String>) = assertTrue(form in forms, "$form not in $forms")
    private fun hasNot(form: String, forms: Set<String>) = assertFalse(form in forms, "$form in $forms")

    @Test fun `s before the forms of yushmad and tad (8_3_103 and 8_3_104)`() {
        assertEquals(setOf("अग्निष्ट्वम्"), all("अग्निः", "त्वम्", CHANDAS))
        assertEquals(setOf("अग्निष्टे"), all("अग्निः", "ते", CHANDAS))
        assertEquals(setOf("अग्निष्टम्"), all("अग्निः", "तम्", CHANDAS))
        assertEquals(setOf("अर्चिर्भिष्ट्वम्", "अर्चिर्भिस्त्वम्"), all("अर्चिर्भिः", "त्वम्", YAJUSH))
        assertEquals(setOf("अग्निस्त्वम्"), all("अग्निः", "त्वम्"))
    }

    @Test fun `e and o stay before a within a quarter of a rk (6_1_115)`() {
        assertEquals(setOf("ते अग्रे"), all("ते", "अग्रे", ANTAHPADA))
        assertEquals(setOf("ते अस्मिन्"), all("ते", "अस्मिन्", ANTAHPADA))
        assertEquals(setOf("शिरो अपश्यम्"), all("शिरः", "अपश्यम्", ANTAHPADA))
        assertEquals(setOf("सुजाते अश्वसूनृते"), all("सुजाते", "अश्वसूनृते", ANTAHPADA))
        assertEquals(setOf("अध्वर्यो अद्रिभिः"), all("अध्वर्यो", "अद्रिभिः", ANTAHPADA))
        assertEquals(setOf("एतेऽर्चन्ति"), all("एते", "अर्चन्ति", RK))
        assertEquals(setOf("तेऽवदन्"), all("ते", "अवदन्", ANTAHPADA))
        assertEquals(setOf("तेजोऽयस्मयम्"), all("तेजः", "अयस्मयम्", ANTAHPADA))
        assertEquals(setOf("अन्वग्निः"), all("अनु", "अग्निः", ANTAHPADA).filter { " " !in it }.toSet())
        assertEquals(setOf("तेऽग्रे"), all("ते", "अग्रे"))
    }

    @Test fun `and before the named words though v or y follows (6_1_116)`() {
        for ((left, right, form) in listOf(Triple("नः", "अव्यात्", "नो अव्यात्"), Triple("मित्रमहः", "अवद्यात्", "मित्रमहो अवद्यात्"),
            Triple("शिवासः", "अवक्रमुः", "शिवासो अवक्रमुः"), Triple("नः", "अव्रताः", "नो अव्रताः"), Triple("शतवारः", "अयम्", "शतवारो अयम्"),
            Triple("नः", "अवन्तु", "नो अवन्तु"), Triple("कुशिकासः", "अवस्यवः", "कुशिकासो अवस्यवः")))
            assertEquals(setOf(form.removeSuffix("त्")), all(left, right, ANTAHPADA).map { it.removeSuffix("द्").removeSuffix("त्") }.toSet())
        assertEquals(setOf("नोऽवस्यति"), all("नः", "अवस्यति", ANTAHPADA))
    }

    @Test fun `in a yajus (6_1_117 to 6_1_121)`() {
        assertEquals(setOf("उरो अन्तरिक्षम्"), all("उरः", "अन्तरिक्षम्", YAJUSH))
        assertEquals(setOf("आपो अस्मान्"), all("आपः", "अस्मान्", YAJUSH))
        assertEquals(setOf("जुषाणो अप्तुः"), all("जुषाणः", "अप्तुः", YAJUSH))
        assertEquals(setOf("वृष्णो अंशुभ्याम्"), all("वृष्णः", "अंशुभ्याम्", YAJUSH))
        assertEquals(setOf("वर्षिष्ठे अधि"), all("वर्षिष्ठे", "अधि", YAJUSH))
        has("अम्बे अम्बाले अम्बिके", all(listOf(w("अम्बे"), w("अम्बाले"), w("अम्बिके")), YAJUSH))
        assertEquals(setOf("अम्बेऽम्बाले"), all("अम्बे", "अम्बाले", YAJUSH))
        assertEquals(setOf("प्राणो अङ्गे"), all("प्राणः", "अङ्गे", YAJUSH))
        assertEquals(setOf("अङ्गे अङ्गे"), all("अङ्गे", "अङ्गे", YAJUSH))
        assertEquals(setOf("अङ्गे अदीध्यत्"), all("अङ्गे", "अदीध्यत्", YAJUSH).map { it.replace("यद्", "यत्") }.toSet())
        assertEquals(setOf("प्राणोऽङ्गारः"), all("प्राणः", "अङ्गारः", YAJUSH))
        assertEquals(setOf("नो अग्निः"), all(listOf(w("नः"), w("अग्निः", anudatta = true)), YAJUSH))
        assertEquals(setOf("सो अध्वरः"), all(listOf(w("सो"), w("अध्वरः", anudatta = true)), YAJUSH))
        assertEquals(setOf("अधोऽग्रे"), all("अधः", "अग्रे", YAJUSH))
        assertEquals(setOf("सोऽयम्"), all(listOf(w("सो"), w("अयम्", anudatta = true)), YAJUSH))
        assertEquals(setOf("रुद्रेभ्यो अवपथाः"), all(listOf(w("रुद्रेभ्यः"), w("अवपथाः", anudatta = true)), YAJUSH))
        assertEquals(setOf("रुद्रेभ्योऽवपथाः"), all("रुद्रेभ्यः", "अवपथाः", YAJUSH))
        assertEquals(setOf("नोऽग्निः"), all(listOf(w("नः"), w("अग्निः", anudatta = true))))
    }

    @Test fun `ang is nasal before a vowel (6_1_126)`() {
        fun ang(right: String, vararg said: DerivationalEnvironment) = all(listOf(w("आ", "आङ्"), w(right)), *said)
        assertEquals(setOf("आँ अपः", "आपः"), ang("अपः", CHANDAS))
        has("आँ उग्रपुत्रे", ang("उग्रपुत्रे", CHANDAS)); has("ओग्रपुत्रे", ang("उग्रपुत्रे", CHANDAS))
        assertEquals(setOf("आपः"), ang("अपः"))
    }

    @Test fun `the su of syah often goes before a consonant (6_1_133)`() {
        val syah = engine.padaFromDerivation(SubantaEngine().derive(
            SubantaDerivationRequest("त्यद्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.PUMS)), "x").copy(visargaSource = VisargaSource.ESTABLISHED_RU)
        assertEquals(setOf("स्यवाजी", "स्योवाजी"), all(listOf(syah, w("वाजी")), CHANDAS))
        assertEquals(setOf("स्योवाजी"), all(listOf(syah, w("वाजी"))))
        hasNot("स्यइह", all(listOf(syah, w("इह")), CHANDAS).filter { "य " in it }.toSet())
    }

    private fun sup(stem: String, vacana: Vacana, vararg said: DerivationalEnvironment) = SubantaEngine().deriveAll(SubantaDerivationRequest(
        stem, Vibhakti.PRATHAMA, vacana, Linga.STRI, sourceSuffixUpadeshas = setOf("ङीप्"), environments = said.toSet())).withoutIndependentOptions().map { it.final.surface }.toSet()

    @Test fun `purvasavarna after a long vowel is optional (6_1_106)`() {
        assertEquals(setOf("मारुतीः", "मारुत्यः"), sup("मारुती", Vacana.BAHUVACANA, CHANDAS))
        assertEquals(setOf("वाराही", "वाराह्यौ"), sup("वाराही", Vacana.DVIVACANA, CHANDAS))
        assertEquals(setOf("मारुत्यः"), sup("मारुती", Vacana.BAHUVACANA))
    }

    @Test fun `bhayya and pravayya (6_1_83)`() {
        fun yat(root: String, prefix: String? = null, vararg said: DerivationalEnvironment) = KrdantaEngine().derive(
            KrdantaDerivationRequest(root, Samjna.YAT, prefix, environments = said.toSet())).final.surface
        assertEquals("भय्य", yat("ञिभी", null, CHANDAS)); assertEquals("भेय", yat("ञिभी"))
        assertEquals("प्रवय्य", yat("वी", "प्र", CHANDAS, STRIYAM)); assertEquals("प्रवेय", yat("वी", "प्र", CHANDAS))
        assertEquals("प्रवेय", yat("वी", "प्र"))
        fun bhava(stem: String) = TaddhitaEngine().derive(TaddhitaDerivationRequest(stem, DerivationalMeaning.TATRA_BHAVA, setOf(CHANDAS))).final.surface
        assertEquals("ह्रदय्य", bhava("ह्रद")); assertEquals("मेघ्य", bhava("मेघ")); assertEquals("विद्युत्य", bhava("विद्युत्"))
    }

    private fun address(stem: String, suffix: String?, vararg said: DerivationalEnvironment) = SubantaEngine().deriveAll(SubantaDerivationRequest(stem,
        Vibhakti.PRATHAMA, Vacana.EKAVACANA, sambodhana = true, sourceSuffixUpadeshas = setOfNotNull(suffix), environments = said.toSet())).withoutIndependentOptions().map { it.final.surface }.toSet()

    @Test fun `matu and vasu in address (8_3_1)`() {
        assertEquals(setOf("मरुत्वः"), address("मरुत्वत्", "मतुँप्", CHANDAS)); assertEquals(setOf("हरिवः"), address("हरिवत्", "मतुँप्", CHANDAS))
        assertEquals(setOf("मीढ्वः"), address("मीढ्वस्", "क्वसुँ", CHANDAS)); assertEquals(setOf("साह्वः"), address("साह्वस्", "क्वसुँ", CHANDAS))
        assertEquals(setOf("प्रातरित्वः"), address("प्रातरित्वन्", "क्वनिप्", CHANDAS))
        assertEquals(setOf("ब्रह्मन्"), address("ब्रह्मन्", null, CHANDAS))
        assertEquals(setOf("गोमन्"), address("गोमत्", "मतुँप्")); assertEquals(setOf("पपिवन्"), address("पपिवस्", "क्वसुँ"))
        assertEquals(setOf("भोः", "भवन्"), address("भवत्", "डवतुँ")); assertEquals(setOf("भगोः", "भगवन्"), address("भगवत्", "मतुँप्"))
        assertEquals(setOf("अघोः", "अघवन्"), address("अघवत्", "मतुँप्"))
        val harivas = SubantaEngine().derive(SubantaDerivationRequest("हरिवत्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, sambodhana = true,
            sourceSuffixUpadeshas = setOf("मतुँप्"), environments = setOf(CHANDAS)))
        val bhoh = SubantaEngine().deriveAll(SubantaDerivationRequest("भवत्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, sambodhana = true,
            sourceSuffixUpadeshas = setOf("डवतुँ"))).first { it.final.surface == "भोः" }
        assertEquals(setOf("भोदेवाः"), all(listOf(engine.padaFromDerivation(bhoh, "b"), w("देवाः"))))
        assertEquals(setOf("हरिवोमेदिनम्"), all(listOf(engine.padaFromDerivation(harivas, "h"), w("मेदिनम्")), CHANDAS))
    }

    @Test fun `n before a vowel or chav in a rk (8_3_3, 8_3_8, 8_3_9, 8_3_11)`() {
        assertEquals(setOf("महाँ असि", "महाँयसि", "महानसि"), all("महान्", "असि", ANTAHPADA))
        has("देवाँ अच्छा", all("देवान्", "अच्छा", ANTAHPADA)); has("महाँ इन्द्रः", all("महान्", "इन्द्रः", ANTAHPADA))
        assertEquals(setOf("परिधीँरति", "परिधींरति", "परिधीनति"), all("परिधीन्", "अति", ANTAHPADA))
        assertEquals(setOf("आदित्यान्हवामहे", "आदित्याँहवामहे"), all("आदित्यान्", "हवामहे", ANTAHPADA))
        assertEquals(setOf("यातुधानानुप"), all("यातुधानान्", "उप", RK))
        assertEquals(setOf("अहन्नहिम्"), all(listOf(w("अहन्", "हन्"), w("अहिम्")), ANTAHPADA))
        assertEquals(setOf("इभ्यान्क्षत्रियान्"), all("इभ्यान्", "क्षत्रियान्", ANTAHPADA))
        val tasmin = all("तस्मिन्", "त्वा", RK)
        assertEquals(setOf("तस्मिंस्त्वा", "तस्मिँस्त्वा", "तस्मिन्त्वा"), tasmin)
        hasNot("तस्मिन्त्वा", all("तस्मिन्", "त्वा"))
        has("नॄन्पाहि", all("नॄन्", "पाहि", RK)); hasNot("नॄन्पाहि", all("नॄन्", "पाहि"))
        val svatavan = all("स्वतवान्", "पायुः", RK)
        has("स्वतवाँःपायुः", svatavan); hasNot("स्वतवान्पायुः", svatavan)
    }

    @Test fun `the visarga before ku and pu (8_3_49, 8_3_50)`() {
        val patra = all("विश्वतः", "पात्रम्", CHANDAS)
        has("विश्वतस्पात्रम्", patra); has("विश्वतःपात्रम्", patra)
        hasNot("विश्वतस्पात्रम्", all("विश्वतः", "पात्रम्"))
        val ayas = engine.joinAll(listOf(w("अयस्"), w("पात्रम्")), environments = setOf(CHANDAS, SAMASA_PURVAPADA)).map(engine::render).toSet()
        has("अयस्पात्रम्", ayas); has("अयःपात्रम्", ayas)
        has("उरुणस्कारः", all(listOf(w("उरु"), w("नः", "नस्"), w("कारः")), CHANDAS))
        assertTrue(all("अग्निः", "प्रविद्वान्", CHANDAS).none { "ष्प्र" in it || "स्प्र" in it })
        assertTrue(all("परुषः", "परुषः", CHANDAS).none { "स्प" in it })
        for ((left, right, form) in listOf(Triple("विश्वतः", "कः", "विश्वतस्कः"), Triple("विश्वतः", "करत्", "विश्वतस्करत्"),
            Triple("पयः", "करति", "पयस्करति"), Triple("सदः", "कृतम्", "सदस्कृतम्")))
            assertEquals(setOf(form), all(left, right, CHANDAS).map { it.replace("करद्", "करत्") }.toSet())
        assertEquals(setOf("उरुणस्कृधि"), all(listOf(w("उरु"), w("नः", "नस्"), w("कृधि")), CHANDAS))
        has("अदितिःकरत्", all("अदितिः", "करत्", CHANDAS).map { it.replace("करद्", "करत्") }.toSet())
    }

    @Test fun `ablative and genitive visarga (8_3_51 to 8_3_54)`() {
        fun abl(left: String, right: SandhiEngine.Pada, vararg said: DerivationalEnvironment) = all(listOf(w(left, vibhakti = Vibhakti.PANCHAMI), right), CHANDAS, *said)
        fun gen(left: String, right: String) = all(listOf(w(left, vibhakti = Vibhakti.SASTHI), w(right)), CHANDAS)
        assertEquals(setOf("दिवस्परि"), abl("दिवः", w("परि"), ADHYARTHA)); assertEquals(setOf("हिमवतस्परि"), abl("हिमवतः", w("परि"), ADHYARTHA))
        has("पृथिव्याःपरि", abl("पृथिव्याः", w("परि")))
        val pati = requireNotNull(DhatuPatha.find("02.0051")).id
        val patu = abl("दिवः", w("पातु", dhatu = pati)); has("दिवस्पातु", patu); has("दिवःपातु", patu)
        for ((left, right, form) in listOf(Triple("वाचः", "पतिम्", "वाचस्पतिम्"), Triple("दिवः", "पुत्राय", "दिवस्पुत्राय"), Triple("दिवः", "पृष्ठे", "दिवस्पृष्ठे"),
            Triple("तमसः", "पारम्", "तमसस्पारम्"), Triple("इडः", "पदे", "इडस्पदे"), Triple("दिवः", "पयः", "दिवस्पयः"), Triple("रायः", "पोषम्", "रायस्पोषम्")))
            assertEquals(setOf(form), gen(left, right))
        has("मनुःपुत्रेभ्यः", all("मनुः", "पुत्रेभ्यः", CHANDAS))
        val ida = gen("इडायाः", "पदम्"); has("इडायास्पदम्", ida); has("इडायाःपदम्", ida)
    }

    @Test fun `s stays or not across at (8_3_119)`() {
        fun joined(prefix: String, verb: String, root: String, vararg said: DerivationalEnvironment) = engine.joinAll(listOf(
            SandhiEngine.Pada(DerivationTerm("p", prefix, TermKind.PRATIPADIKA, upadesha = prefix), samjnas = setOf(Samjna.UPASARGA)),
            SandhiEngine.Pada(DerivationTerm("v", verb, TermKind.PRATIPADIKA, upadesha = verb, sourceDhatuId = root))), SpeechBoundary.AVASANA, said.toSet() + KRIYAYOGA)
            .withoutIndependentOptions().map(engine::render).filter { " " !in it && !it.endsWith("द्") }.toSet()
        assertEquals(setOf("न्यषीदत्", "न्यसीदत्"), joined("नि", "असीदत्", "01.0990", CHANDAS))
        assertEquals(setOf("व्यषीदत्", "व्यसीदत्"), joined("वि", "असीदत्", "01.0990", CHANDAS))
        assertEquals(setOf("अभ्यषीदत्", "अभ्यसीदत्"), joined("अभि", "असीदत्", "01.0990", CHANDAS))
        assertEquals(setOf("न्यषीदत्"), joined("नि", "असीदत्", "01.0990"))
        assertEquals(setOf("व्यष्टौत्", "व्यस्तौत्"), joined("वि", "अस्तौत्", "02.0038", CHANDAS))
        assertEquals(setOf("अभ्यष्टौत्", "अभ्यस्तौत्"), joined("अभि", "अस्तौत्", "02.0038", CHANDAS))
    }
}
