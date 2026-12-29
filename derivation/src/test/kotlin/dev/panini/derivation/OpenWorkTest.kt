package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.*

/** 3.4.84 with 8.2.35 (आह, आत्थ), and the remaining 8.2 and 7.4 sūtras: 8.2.17, 22, 61, 63, 65, 67, 70, 71; 7.4.64, 90. */
class OpenWorkTest {
    private fun forms(req: TingantaDerivationRequest) = TingantaEngine().deriveAll(req).map { it.final.surface }.toSet()
        .filterNot { it.endsWith("द्") }.toSet()

    private fun bru(purusha: Purusha, vacana: Vacana) = forms(TingantaDerivationRequest("ब्रूञ्", purusha = purusha,
        vacana = vacana, pada = PadaType.PARASMAIPADA))

    @Test fun `bruvah pancanam and ahasthah (3_4_84, 8_2_35)`() {
        assertEquals(setOf("ब्रवीति", "आह"), bru(Purusha.PRATHAMA, Vacana.EKAVACANA))
        assertEquals(setOf("ब्रूतः", "आहतुः"), bru(Purusha.PRATHAMA, Vacana.DVIVACANA))
        assertEquals(setOf("ब्रुवन्ति", "आहुः"), bru(Purusha.PRATHAMA, Vacana.BAHUVACANA))
        assertEquals(setOf("ब्रवीषि", "आत्थ"), bru(Purusha.MADHYAMA, Vacana.EKAVACANA))
        assertEquals(setOf("ब्रूथः", "आहथुः"), bru(Purusha.MADHYAMA, Vacana.DVIVACANA))
        assertEquals(setOf("ब्रूथ"), bru(Purusha.MADHYAMA, Vacana.BAHUVACANA))
    }

    private val vedic = setOf(DerivationalEnvironment.CHANDAS)

    @Test fun `nad ghasya (8_2_17)`() {
        val taddhita = TaddhitaEngine()
        assertEquals("सुपथिन्तर", taddhita.derive("सुपथिन्", dev.panini.shiksha.Samjna.TARAP, vedic).final.surface)
        assertEquals("दस्युहन्तम", taddhita.derive("दस्युहन्", dev.panini.shiksha.Samjna.TAMAP, vedic).final.surface)
        assertEquals("राजतर", taddhita.derive("राजन्", dev.panini.shiksha.Samjna.TARAP).final.surface)
    }

    @Test fun `paresh ca ghankayoh (8_2_22)`() {
        val sandhi = SandhiEngine()
        fun pada(id: String, surface: String) = SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface))
        fun join(right: String, choice: Int) = sandhi.join(pada("l", "परि"), pada("r", right),
            DerivationConfig(alternativeChoices = mapOf("8.2.22" to choice)), environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA)).final.surface
        assertEquals("पलिघः", join("घः", 0)); assertEquals("परिघः", join("घः", 1))
        assertEquals("पल्यङ्कः", join("अङ्कः", 0)); assertEquals("पर्यङ्कः", join("अङ्कः", 1))
        assertEquals("पलियोगः", join("योगः", 0))
        assertEquals("परिघटः", join("घटः", 0))
        assertEquals("पर्यङ्कः", sandhi.joinSamasaMembers("परि", "अङ्कः").final.surface)
    }

    @Test fun `nasatta nishatta (8_2_61)`() {
        fun kta(dhatu: String, upasarga: String? = null, env: Set<DerivationalEnvironment> = vedic) =
            KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu, dev.panini.shiksha.Samjna.KTA, upasarga = upasarga, environments = env))
                .map { it.final.surface }.toSet()
        assertEquals(setOf("सत्त"), kta("षदॢँ", env = vedic + DerivationalEnvironment.NAN_PURVA))
        assertEquals(setOf("सन्न"), kta("षदॢँ"))
        assertEquals(setOf("निषत्त"), kta("षदॢँ", "नि"))
        assertEquals(setOf("उत्त"), kta("उन्दीँ", env = vedic + DerivationalEnvironment.NAN_PURVA))
        assertEquals(setOf("प्रतूर्त"), kta("तुर्वीँ", "प्र"))
        assertEquals(setOf("सूर्त"), kta("सृ")); assertEquals(setOf("सृत"), kta("सृ", env = emptySet()))
        assertEquals(setOf("गूर्त"), kta("गुरीँ")); assertEquals(setOf("गूर्ण"), kta("गुरीँ", env = emptySet()))
    }

    @Test fun `nasher va (8_2_63)`() {
        val nash = dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == "णशँ" }.id
        val forms = SubantaEngine().deriveAll(SubantaDerivationRequest("जीवनश्", Vibhakti.PRATHAMA, Vacana.EKAVACANA,
            sourceDhatuId = nash, sourceSuffixUpadeshas = setOf(KrtAffix.KVIP.upadesha))).map { it.final.surface }.toSet()
        assertTrue(setOf("जीवनट्", "जीवनक्").all { it in forms }, forms.toString())
        assertTrue(forms.none { "च" in it || "ज्" in it }, forms.toString())
    }

    @Test fun `mvosh ca (8_2_65)`() {
        val gam = dev.panini.dhatupatha.DhatuPatha.all.first { it.upadesha == "गमॢँ" }
        val state = DerivationState(terms = listOf(DerivationTerm.fromDhatu(gam).copy(surface = "गम्"),
            DerivationTerm("vas", "वस्", TermKind.PRATYAYA, upadesha = "वस्")))
        val root = state.terms.first()
        assertEquals(listOf(dev.panini.shiksha.Vyanjana.GA, dev.panini.shiksha.Svara.A, dev.panini.shiksha.Vyanjana.MA), root.varnas)
        val sutra = dev.panini.ashtadhyayi.adhyaya8.pada2.MvoshCaSutra
        assertTrue(sutra.matches(state))
        assertEquals("गन्", sutra.apply(state).state.terms.first().surface)
    }

    @Test fun `avayah shvetavah purodah (8_2_67)`() {
        fun voc(stem: String) = SubantaEngine().derive(SubantaDerivationRequest(stem, Vibhakti.PRATHAMA, Vacana.EKAVACANA,
            sambodhana = true)).final.surface
        assertEquals("अवयाः", voc("अवयस्")); assertEquals("पुरोडाः", voc("पुरोडस्")); assertEquals("उक्थशाः", voc("उक्थशस्"))
        assertEquals("सुमनः", voc("सुमनस्"))
    }

    @Test fun `amnar udhar avar and bhuvas (8_2_70, 8_2_71)`() {
        val sandhi = SandhiEngine()
        fun pada(id: String, surface: String) = SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface))
        fun derived(left: String, choices: Map<String, Int>, env: Set<DerivationalEnvironment> = vedic) = sandhi.join(pada("l", left), pada("r", "एव"),
            DerivationConfig(alternativeChoices = choices), environments = env)
        val r = mapOf("8.2.70" to 0, "8.2.71" to 0)
        fun join(left: String, env: Set<DerivationalEnvironment> = vedic) = derived(left, r, env).final.surface
        assertEquals("ऊधरेव", join("ऊधस्")); assertEquals("अम्नरेव", join("अम्नस्")); assertEquals("अवरेव", join("अवस्"))
        val mahavyahrti = vedic + DerivationalEnvironment.MAHAVYAHRTI
        assertEquals("भुवरेव", join("भुवस्", mahavyahrti))
        // Each acts under its own number, and only where it is taught; without a choice 8.2.66 gives रुँ.
        assertTrue(derived("ऊधस्", r).applications.any { it.sutra == "8.2.70" } && derived("ऊधस्", r).applications.none { it.sutra == "8.2.66" })
        assertTrue(derived("भुवस्", r, mahavyahrti).applications.any { it.sutra == "8.2.71" })
        for ((left, env) in listOf("ऊधस्" to vedic, "ऊधस्" to emptySet(), "भुवस्" to vedic, "भुवस्" to mahavyahrti, "मनस्" to vedic)) {
            val plain = derived(left, emptyMap(), env)
            assertTrue(plain.applications.any { it.sutra == "8.2.66" } && plain.applications.none { it.sutra in r })
        }
        // A later word keeps its own रुँ (8.2.66) after 8.2.70 has acted on an earlier one.
        val three = sandhi.joinAll(listOf(pada("l", "ऊधस्"), pada("m", "मनस्"), pada("r", "गच्छति")), environments = vedic)
            .map { result -> result.final.terms.map { it.surface } }
        assertTrue(listOf("ऊधर्", "मनो", "गच्छति") in three, "$three")
        assertTrue(three.none { it[1].endsWith("द्") }, "$three")
        assertEquals("ऊधेव", derived("ऊधस्", emptyMap()).final.surface)
        assertEquals(join("मनस्"), derived("मनस्", emptyMap()).final.surface)
        assertEquals(join("भुवस्"), derived("भुवस्", emptyMap()).final.surface)
        assertEquals(join("ऊधस्", emptySet()), derived("ऊधस्", emptyMap(), emptySet()).final.surface)
    }

    @Test fun `rig rdupadhasya and krshesh chandasi (7_4_90, 7_4_64)`() {
        fun yang(dhatu: String, chandas: Boolean = false) = TingantaEngine().forms(TingantaDerivationRequest(dhatu,
            sanadiPratyayas = listOf("यङ्"), pada = PadaType.ATMANEPADA, chandas = chandas)).toSet()
        assertEquals(setOf("चरीकृष्यते"), yang("कृषँ"))
        assertEquals(setOf("करीकृष्यते"), yang("कृषँ", chandas = true))
        assertEquals(setOf("वरीवृत्यते"), yang("वृतुँ"))
        assertEquals(setOf("नरीनृत्यते"), yang("नृतीँ"))
    }

    @Test fun `san with it after smi and pung, and ajader dvitiyasya (7_2_74, 1_1_59, 6_1_2, 6_1_3)`() {
        fun san(dhatu: String) = TingantaEngine().forms(TingantaDerivationRequest(dhatu, sanadiPratyayas = listOf("सन्"))).toSet()
        assertEquals(setOf("पिपविषते"), san("पूङ्"))
        assertEquals(setOf("सिस्मयिषते"), san("ष्मिङ्"))
        assertEquals(setOf("बुभूषति"), san("भू"))
        assertEquals(setOf("अटिटिषति"), san("अटँ"))
        assertEquals(setOf("अरिरिषति"), san("ऋ"))
        assertEquals(setOf("उन्दिदिषति"), san("उन्दीँ"))
        assertEquals(setOf("अर्चिचिषति"), san("अर्चँ"))
        assertEquals(setOf("ईचिक्षिषते"), san("ईक्षँ"))
        assertEquals(setOf("ओचिखिषति"), san("उखँ"))
        assertEquals(setOf("अड्डिडिषति"), san("अड्डँ"))
        assertEquals(setOf("उब्जिजिषति"), san("उब्जँ"))
        assertEquals(setOf("अञ्जिजिषति"), san("अन्जूँ"))
        assertEquals(setOf("अशिशिषते"), san("अशूँ"))
    }

    @Test fun `yang after ri and samyoga, and the vartika on 7_4_90 (7_4_27, 7_4_30)`() {
        fun yang(dhatu: String) = TingantaEngine().forms(TingantaDerivationRequest(dhatu, sanadiPratyayas = listOf("यङ्"))).toSet()
        assertEquals(setOf("चेक्रीयते"), yang("डुकृञ्")); assertEquals(setOf("सास्मर्यते"), yang("स्मृ"))
        assertEquals(setOf("परीपृच्छ्यते"), yang("प्रछँ")); assertEquals(setOf("वरीवृश्च्यते"), yang("ओँव्रस्चूँ"))
    }

    @Test fun `natva inside the root and ukthashah (8_4_2, 8_4_41, 6_4_14)`() {
        fun kta(dhatu: String, upasarga: String?) = KrdantaEngine().derive(KrdantaDerivationRequest(dhatu, dev.panini.shiksha.Samjna.KTA, upasarga = upasarga)).final.surface
        assertEquals("निषण्ण", kta("षदॢँ", "नि")); assertEquals("क्षुण्ण", kta("क्षुदिँर्", null))
        assertEquals("प्रसन्न", kta("षदॢँ", "प्र")); assertEquals("प्रपन्न", kta("पदँ", "प्र"))
        assertEquals("उक्थशाः", SubantaEngine().derive(SubantaDerivationRequest("उक्थशस्", Vibhakti.PRATHAMA, Vacana.EKAVACANA)).final.surface)
    }

    @Test fun `weak perfect (6_4_120)`() {
        fun lit(dhatu: String, vacana: Vacana = Vacana.DVIVACANA) = TingantaEngine().derive(TingantaDerivationRequest(dhatu, vacana,
            lakara = Lakara.LIT, pada = PadaType.PARASMAIPADA)).final.surface
        assertEquals("पेचतुः", lit("डुपचँष्")); assertEquals("नेमतुः", lit("णमँ")); assertEquals("बभणतुः", lit("भणँ"))
        assertEquals("शशरतुः", lit("शॄ"))
        assertEquals("पपाच", lit("डुपचँष्", Vacana.EKAVACANA))
    }

    @Test fun `kvasu (3_2_107, 7_2_67, 7_2_68, 8_2_65)`() {
        fun stems(dhatu: String) = KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu, dev.panini.shiksha.Samjna.KVASU)).map { it.final.surface }.toSet()
        assertEquals(setOf("जग्मिवस्", "जगन्वस्"), stems("गमॢँ")); assertEquals(setOf("जघ्निवस्", "जघन्वस्"), stems("हनँ"))
        assertEquals(setOf("पेचिवस्"), stems("डुपचँष्")); assertEquals(setOf("तस्थिवस्"), stems("ष्ठा"))
        assertEquals(setOf("बिभिद्वस्"), stems("भिदिँर्")); assertEquals(setOf("बभूवस्"), stems("भू"))
        fun form(stem: String, vibhakti: Vibhakti, vacana: Vacana) = SubantaEngine().derive(SubantaDerivationRequest(stem, vibhakti, vacana,
            sourceSuffixUpadeshas = setOf("क्वसुँ"))).final.surface
        assertEquals("जगन्वान्", form("जगन्वस्", Vibhakti.PRATHAMA, Vacana.EKAVACANA))
        assertEquals("विविद्वांसः", form("विविद्वस्", Vibhakti.PRATHAMA, Vacana.BAHUVACANA))
        assertEquals("जग्मुषा", form("जग्मिवस्", Vibhakti.TRTIYA, Vacana.EKAVACANA)); assertEquals("बभूवुषा", form("बभूवस्", Vibhakti.TRTIYA, Vacana.EKAVACANA))
        assertEquals("जग्मिवद्भ्याम्", form("जग्मिवस्", Vibhakti.TRTIYA, Vacana.DVIVACANA))
        assertEquals("विद्वांसः", SubantaEngine().derive(SubantaDerivationRequest("विद्वस्", Vibhakti.PRATHAMA, Vacana.BAHUVACANA)).final.surface)
    }

    private fun luk(dhatu: String, purusha: Purusha = Purusha.PRATHAMA, vacana: Vacana = Vacana.EKAVACANA, chandas: Boolean = false, lakara: Lakara = Lakara.LAT) =
        TingantaEngine().forms(TingantaDerivationRequest(dhatu, vacana, purusha, lakara, sanadiPratyayas = listOf("यङ्"), yangLuk = true, chandas = chandas)).toSet()

    @Test fun `yang luk (2_4_74, 7_3_87, 7_3_94, 7_4_91, 7_4_92)`() {
        assertEquals(setOf("लालपीति", "लालप्ति"), luk("लपँ")); assertEquals(setOf("बोभवीति", "बोभोति"), luk("भू"))
        assertTrue(luk("डुकृञ्").containsAll(setOf("चर्कर्ति", "चरिकर्ति", "चरीकर्ति"))); assertTrue("चाकर्ति" in luk("कॄ"))
        assertTrue(luk("नृतीँ").containsAll(setOf("नर्नर्ति", "नरिनर्ति", "नरीनर्ति", "नरीनृतीति")), luk("नृतीँ").toString())
        assertEquals(setOf("बोभुवति"), luk("भू", vacana = Vacana.BAHUVACANA))
        // 8.2.65 म्वोश्च in common speech.
        assertEquals(setOf("जङ्गमीमि", "जङ्गन्मि", "जंगमीमि", "जंगन्मि"), luk("गमॢँ", Purusha.UTTAMA))
    }

    @Test fun `dadharti dardharti (7_4_65)`() {
        val rule = dev.panini.ashtadhyayi.adhyaya7.pada4.DadhartiDardhartiSutra
        assertEquals(18, rule.words.size)
        rule.words.forEach { word -> assertTrue(word.word in rule.applyAll(rule.initial(word)).map { it.state.surface }, word.word) }
        assertEquals(setOf("दाधर्ति", "दर्धर्ति"), luk("धृञ्", chandas = true)); assertEquals(setOf("तेतिक्ते"), luk("तिजँ", chandas = true))
        assertEquals(setOf("बोभूतु"), luk("भू", chandas = true, lakara = Lakara.LOT))
    }

    /** उ, अ, स for each vowel, as the Kāśikā marks these on 6.1.174, 8.2.4–8.2.6. */
    private fun show(results: List<DerivationResult>) = results.map { r -> r.final.surface + " " + AccentedSandhi.accents(r).joinToString("") {
        when (it) { AccentType.UDATTA -> "उ"; AccentType.ANUDATTA -> "अ"; AccentType.SVARITA -> "स" } } }.toSet()

    @Test fun `accents through sandhi (6_1_174, 8_2_4 to 8_2_6, 8_4_66)`() {
        val accented = AccentedSandhi(); fun word(surface: String, udatta: Int?) = AccentedWord.of(surface, udatta)
        fun inflect(stem: String, udatta: Int, vibhakti: Vibhakti, vacana: Vacana, linga: Linga = Linga.PUMS) = show(accented.inflect(stem, udatta, vibhakti, vacana, linga))
        assertEquals(setOf("कुमार्यौ अअस"), inflect("कुमारी", 2, Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.STRI))
        assertEquals(setOf("कुमार्यः अअस"), inflect("कुमारी", 2, Vibhakti.PRATHAMA, Vacana.BAHUVACANA, Linga.STRI))
        assertEquals(setOf("अग्नी अउ"), inflect("अग्नि", 1, Vibhakti.PRATHAMA, Vacana.DVIVACANA))
        assertEquals(setOf("वृक्षैः अउ"), inflect("वृक्ष", 1, Vibhakti.TRTIYA, Vacana.BAHUVACANA))
        assertEquals(setOf("कर्त्रा अउ"), inflect("कर्तृ", 1, Vibhakti.TRTIYA, Vacana.EKAVACANA))
        assertEquals(setOf("कर्त्रा उस"), inflect("कर्तृ", 0, Vibhakti.TRTIYA, Vacana.EKAVACANA))
        assertEquals(setOf("कुमार्यत्र अअउस"), show(accented.join(word("कुमारी", 2), word("अत्र", 0))))
        assertEquals(setOf("वीक्षते सअअ", "वीक्षते उसअ"), show(accented.join(word("वि", 0), word("ईक्षते", null))))
        assertEquals(setOf("वसुकोऽसि अअसअ", "वसुकोऽसि अअउस"),
            show(accented.join(AccentedWord.of("वसुकः", 2, VisargaSource.S), word("असि", null))))
    }
}
