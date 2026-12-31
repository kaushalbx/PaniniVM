package dev.panini.derivation

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya1.pada1.*
import dev.panini.ashtadhyayi.adhyaya1.pada2.*
import dev.panini.ashtadhyayi.adhyaya1.pada4.*
import dev.panini.core.*
import dev.panini.shiksha.LexicalUse
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

/** The definitions of 1.1, 1.2 and 1.4 and what comes of them. The expected answers are the examples of the Kāśikā on each sūtra. */
class SamjnaDefinitionsTest {
    private fun check(rows: String, answer: (List<String>) -> String) {
        val wrong = rows.trimIndent().trim().lines().map { it.trim() }.mapNotNull { row ->
            val cells = row.split("|"); val got = runCatching { answer(cells.dropLast(1)) }.getOrElse { "$it" }
            "$row => $got".takeIf { got != cells.last() }
        }
        assertEquals("", wrong.joinToString("\n"))
    }
    /** Without the spellings of 8.4.46, 8.4.47, 8.4.57 and 8.4.58 ff., which are options of every word. */
    private fun List<DerivationResult>.plain() = filter { it.applications.none { rule -> rule.sutra in setOf("8.4.46", "8.4.47", "8.4.57") } }.map { it.final.surface }.distinct()

    private fun <T : Enum<T>> senses(cell: String, of: (String) -> T) = cell.split(" ").filter(String::isNotEmpty).map(of).toSet()

    /** the particle | its root | what is meant | the sūtra | the word with क्त्वा */
    @Test fun `a gati makes one word with its verb`() = check("""
        खाट्|08.0010|ANUKARANA|1.4.62|खाट्कृत्य
        खाट्|08.0010|ANUKARANA ITIPARA||खाट् कृत्वा
        सत्|08.0010|ADARA|1.4.63|सत्कृत्य
        असत्|08.0010|ANADARA|1.4.63|असत्कृत्य
        सत्|08.0010|||सत् कृत्वा
        अलम्|08.0010|BHUSHANA|1.4.64|अलङ्कृत्य
        अलम्|08.0010|||अलम् कृत्वा
        अन्तर्|02.0002||1.4.65|अन्तर्हत्य
        अन्तर्|02.0002|PARIGRAHA||अन्तर् हत्वा
        कणे|02.0002|SHRADDHA_PRATIGHATA|1.4.66|कणेहत्य
        मनस्|02.0002|SHRADDHA_PRATIGHATA|1.4.66|मनोहत्य
        पुरस्|08.0010||1.4.67|पुरस्कृत्य
        अस्तम्|01.1137|ANUPALABDHI|1.4.68|अस्तङ्गत्य/अस्तङ्गम्य
        अच्छ|01.1137||1.4.69|अच्छगत्य/अच्छगम्य
        अच्छ|08.0010|||अच्छ कृत्वा
        अदस्|08.0010||1.4.70|अदᳵकृत्य
        अदस्|08.0010|UPADESHA||अदस् कृत्वा
        तिरस्|01.0001|ANTARDHI|1.4.71|तिरोभूय
        तिरस्|01.0001|||तिरस् भूत्वा
        तिरस्|08.0010|ANTARDHI|1.4.72|तिरस्कृत्य/तिरस् कृत्वा
        उपाजे|08.0010||1.4.73|उपाजेकृत्य/उपाजे कृत्वा
        अन्वाजे|08.0010||1.4.73|अन्वाजेकृत्य/अन्वाजे कृत्वा
        साक्षात्|08.0010||1.4.74|साक्षात्कृत्य/साक्षात् कृत्वा
        उरसि|08.0010||1.4.75|उरसिकृत्य/उरसि कृत्वा
        उरसि|08.0010|ATYADHANA||उरसि कृत्वा
        मध्ये|08.0010||1.4.76|मध्येकृत्य/मध्ये कृत्वा
        हस्ते|08.0010|UPAYAMANA|1.4.77|हस्तेकृत्य
        प्राध्वम्|08.0010|BANDHANA|1.4.78|प्राध्वङ्कृत्य
        जीविका|08.0010|AUPAMYA|1.4.79|जीविकाकृत्य
        उपनिषद्|08.0010|AUPAMYA|1.4.79|उपनिषत्कृत्य
    """) { (word, root, meant, sutra) ->
        val use = NipataUse(word, root, senses(meant, NipataSense::valueOf)); val engine = NipataEngine()
        val by = engine.namings(use).first().firstOrNull()?.sutra.orEmpty()
        if (by != sutra) "by $by" else engine.gerunds(use).let { if (it.any { form -> form.endsWith("गत्य") }) it.sorted() else it }.joinToString("/")
    }

    /** the particle | what is meant | the sūtra | the case it asks and by which sūtra */
    @Test fun `a karmapravacaniya asks a case of its noun`() = check("""
        अनु|LAKSHANA|1.4.84|DVITIYA 2.3.8
        अनु|TRTIYARTHA|1.4.85|DVITIYA 2.3.8
        अनु|HINA|1.4.86|DVITIYA 2.3.8
        उप|ADHIKA|1.4.87|SAPTAMI 2.3.9
        उप|HINA|1.4.87|DVITIYA 2.3.8
        अप|VARJANA|1.4.88|PANCHAMI 2.3.10
        परि|VARJANA|1.4.88|PANCHAMI 2.3.10
        आङ्|MARYADA|1.4.89|PANCHAMI 2.3.10
        प्रति|LAKSHANA|1.4.90|DVITIYA 2.3.8
        परि|VIPSA|1.4.90|DVITIYA 2.3.8
        प्रति|BHAGA|1.4.90|DVITIYA 2.3.8
        अभि|ITTHAMBHUTAKHYANA|1.4.91|DVITIYA 2.3.8
        अभि|BHAGA||
        प्रति|PRATINIDHI|1.4.92|PANCHAMI 2.3.11
        अधि|ANARTHAKA|1.4.93|
        सु|PUJA|1.4.94|
        अति|ATIKRAMANA|1.4.95|
        अपि|SAMBHAVANA|1.4.96|
        अधि|ISHVARA|1.4.97|SAPTAMI 2.3.9
    """) { (word, meant, sutra) ->
        val use = NipataUse(word, senses = senses(meant, NipataSense::valueOf)); val engine = NipataEngine()
        val by = engine.namings(use).first().firstOrNull()?.sutra.orEmpty()
        if (by != sutra) "by $by" else engine.cases(use).entries.joinToString { "${it.key} ${it.value}" }
    }

    /** 1.4.98: अधि with कृ of lordship, as an option; else it is a gati. */
    @Test fun `adhi with kr`() = assertEquals(listOf("1.4.98", "1.4.60"), NipataEngine().namings(NipataUse("अधि", "08.0010", setOf(NipataSense.ISHVARA))).map { it.single().sutra })

    @Test fun `where a prefix stands`() {
        assertTrue(TePragDhatohSutra.matches(GatiPrayoga(0, 1)))
        assertFalse(listOf(TePragDhatohSutra, ChandasiPareApiSutra, VyavahitashCaSutra).any { it.matches(GatiPrayoga(0, 3)) || it.matches(GatiPrayoga(1, 0)) })
        assertTrue(ChandasiPareApiSutra.matches(GatiPrayoga(1, 0, chandas = true)))
        assertTrue(VyavahitashCaSutra.matches(GatiPrayoga(0, 4, chandas = true)))
    }

    /** The names of the endings come from their order alone (1.4.99–1.4.104) and are those the affixes have. */
    @Test fun `the endings by threes`() {
        for (affix in TingAffix.entries) {
            assertEquals(affix.purusha, TingasTriniTriniSutra.purusha(affix)); assertEquals(affix.vacana, TanyEkavacanadvivacanabahuvacananiSutra.vacana(affix))
            assertEquals(affix.pada == PadaType.ATMANEPADA, TanganavAtmanepadamSutra.names(affix)); assertEquals(affix.pada == PadaType.PARASMAIPADA, LahParasmaipadamSutra.names(affix))
        }
        for (affix in SupAffix.entries) { assertEquals(affix.vacana, SupahSutra.vacana(affix)); assertEquals(affix.vibhakti, VibhaktishCaSutra.vibhakti(affix)); assertTrue(VibhaktishCaSutra.names(affix)) }
    }

    /** the stems the verb agrees with | in jest | the person and its sūtra */
    @Test fun persons() = check("""
        युष्मद्||MADHYAMA 1.4.105
        अस्मद्||UTTAMA 1.4.107
        युष्मद् अस्मद्||UTTAMA 1.4.107
        देवदत्त युष्मद्||MADHYAMA 1.4.105
        देवदत्त||PRATHAMA 1.4.108
        भवत्||PRATHAMA 1.4.108
        अस्मद्|JEST|MADHYAMA 1.4.106
        अस्मद् मन्|JEST|UTTAMA 1.4.106
    """) { (stems, jest) -> PurushaNirnaya.of(PurushaPrashna(stems.split(" ").toSet(), jest == "JEST")).let { "${it.purusha} ${it.sutra}" } }

    /** the noun | how many | what is meant | the numbers it may have */
    @Test fun numbers() = check("""
        ब्राह्मण|1||EKAVACANA 1.4.22
        ब्राह्मण|2||DVIVACANA 1.4.22
        ब्राह्मण|5||BAHUVACANA 1.4.21
        यव|1|JATI|EKAVACANA 1.4.22, BAHUVACANA 1.2.58
        अस्मद्|1||EKAVACANA 1.4.22, BAHUVACANA 1.2.59
        अस्मद्|2||DVIVACANA 1.4.22, BAHUVACANA 1.2.59
        अस्मद्|1|SAVISHESHANA|EKAVACANA 1.4.22
        फल्गुनी|2|NAKSHATRA|DVIVACANA 1.4.22, BAHUVACANA 1.2.60
        फल्गुनी|2||DVIVACANA 1.4.22
        पुनर्वसु|2|NAKSHATRA CHANDAS|DVIVACANA 1.4.22, EKAVACANA 1.2.61
        पुनर्वसु|2|NAKSHATRA|DVIVACANA 1.4.22
        विशाखा|2|NAKSHATRA CHANDAS|DVIVACANA 1.4.22, EKAVACANA 1.2.62
        तिष्यपुनर्वसु|3|NAKSHATRA|DVIVACANA 1.2.63
    """) { (stem, count, meant) -> VacanaNirnaya.of(VacanaPrashna(stem, count.toInt(), senses(meant, VacanaSense::valueOf))).joinToString { "${it.vacana} ${it.sutra}" } }

    /** the words, each stem:gender:what they share:गोत्र or युवन्:masculine | what is meant | the sūtra | the form that stays */
    @Test fun `one word stays`() = check("""
        वृक्ष:PUMS,वृक्ष:PUMS||1.2.64|वृक्षौ
        वृक्ष:PUMS,वृक्ष:PUMS,वृक्ष:PUMS||1.2.64|वृक्षाः
        गार्ग्य:PUMS:गर्ग:GOTRA,गार्ग्यायण:PUMS:गर्ग:YUVAN||1.2.65|गार्ग्यौ
        गार्गी:STRI:गर्ग:GOTRA:गार्ग्य,गार्ग्यायण:PUMS:गर्ग:YUVAN||1.2.66|गार्ग्यौ
        ब्राह्मणी:STRI:ब्राह्मण,ब्राह्मण:PUMS||1.2.67|ब्राह्मणौ
        भ्रातृ:PUMS,स्वसृ:STRI||1.2.68|भ्रातरौ
        दुहितृ:STRI,पुत्र:PUMS||1.2.68|पुत्रौ
        शुक्ल:PUMS,शुक्ला:STRI:शुक्ल,शुक्ल:NAPUMSAKA||1.2.69|शुक्लानि/शुक्लम्
        मातृ:STRI,पितृ:PUMS||1.2.70|पितरौ
        श्वशुर:PUMS,श्वश्रू:STRI||1.2.71|श्वशुरौ
        तद्:PUMS,देवदत्त:PUMS||1.2.72|तौ
        तद्:PUMS,यद्:PUMS||1.2.72|यौ
        तद्:STRI,देवदत्त:PUMS||1.2.72|तौ
        तद्:STRI,देवदत्त:PUMS,कुण्ड:NAPUMSAKA||1.2.72|तानि
        अज:PUMS,अजा+टाप्:STRI:अज,अजा+टाप्:STRI:अज|GRAMYA_PASHU_SANGHA|1.2.73|अजाः
        अश्व:PUMS,अश्वा:STRI:अश्व|GRAMYA_PASHU_SANGHA EKASHAPHA|1.2.67|अश्वौ
        प्लक्ष:PUMS,न्यग्रोध:PUMS|||
    """) { (words, meant, sutra) ->
        val said = SahaVacana(words.split(",").map { word -> word.split(":").let { SahaPada(it[0].substringBefore("+"), Linga.valueOf(it[1]), it.getOrNull(2) ?: it[0], it.getOrNull(3)?.let(Vamsha::valueOf), it.getOrNull(4) ?: it[0], affix = it[0].substringAfter("+", "").ifEmpty { null }) } }, senses(meant, SahaSense::valueOf))
        val forms = EkasheshaEngine().derive(said)
        if (forms.any { it.sutra != sutra }) "by ${forms.map { it.sutra }}" else forms.joinToString("/") { it.surface }
    }

    @Test fun `gender and number after lup`() {
        assertEquals(Yuktavat.Choice(Linga.PUMS, Vacana.BAHUVACANA, "1.2.51"), Yuktavat.of(LupPrashna(Linga.PUMS, Vacana.BAHUVACANA)))
        assertEquals("1.2.52", Yuktavat.of(LupPrashna(Linga.PUMS, Vacana.BAHUVACANA, qualifier = true))?.sutra)
        assertNull(Yuktavat.of(LupPrashna(Linga.PUMS, Vacana.BAHUVACANA, qualifier = true, jati = true)))
    }

    /** the words with a tone for each syllable (U A S) | where it is said | the readings, each with its sūtras; E one tone, N lower, H higher */
    @Test fun recitation() = check("""
        इमं:AU मे:S गङ्गे:AA यमुने:AAA सरस्वति:AAAA शुतुद्रि:USA||NUSEEEEEEEENUSE 1.2.40 1.2.39
        आगच्छ:SAA देवदत्त:AAAA|DURAT_SAMBUDDHI|EEEEEEE 1.2.33
        अग्निः:AU मूर्धा:AU|YAJNAKARMAN|EEEE 1.2.34
        अग्निः:AU मूर्धा:AU|YAJNAKARMAN JAPA|NUNU 1.2.40
        सोमस्य:USA वौषट्:US|YAJNAKARMAN|EEEHH 1.2.35/USNUS 1.2.40
        अग्निः:AU|CHANDAS|EE 1.2.36/NU 1.2.40
        इन्द्र:US आगच्छ:AAA|SUBRAHMANYA|UUAAA 1.2.37
        देवाः:US ब्रह्माणः:USA|SUBRAHMANYA|UNUAA 1.2.37 1.2.38 1.2.40
    """) { (words, meant) ->
        val tones = mapOf('U' to PathaSvara.UDATTA, 'A' to PathaSvara.ANUDATTA, 'S' to PathaSvara.SVARITA, 'E' to PathaSvara.EKASHRUTI, 'N' to PathaSvara.SANNATARA, 'H' to PathaSvara.UDATTATARA)
        val vakya = PathaVakya(words.split(" ").map { it.substringBefore(':') }, words.split(" ").map { word -> word.substringAfter(':').map(tones::getValue) }, senses(meant, PathaSense::valueOf))
        VakyaPatha.all(vakya).joinToString("/") { way -> way.vakya.tones.flatten().joinToString("") { tone -> tones.entries.first { it.value == tone }.key.toString() } + way.sutras.joinToString("") { " $it" } }
    }

    /** the stem and its last member | gender | case | number | the compound and what is stated | every form */
    @Test fun `pronouns that are nouns too`() = check("""
        परमसर्व सर्व|PUMS|CHATURTHI|EKAVACANA||परमसर्वस्मै
        प्रियविश्व विश्व|PUMS|CHATURTHI|EKAVACANA|BAHUVRIHI|प्रियविश्वाय
        मासपूर्व पूर्व|PUMS|CHATURTHI|EKAVACANA|TATPURUSA TRTIYA_SAMASA|मासपूर्वाय
        कतरकतम कतम|PUMS|SASTHI|BAHUVACANA|DVANDVA|कतरकतमानाम्
        कतरकतम कतम|PUMS|PRATHAMA|BAHUVACANA|DVANDVA|कतरकतमाः कतरकतमे
        प्रथम|PUMS|PRATHAMA|BAHUVACANA||प्रथमाः प्रथमे
        चरम|PUMS|PRATHAMA|BAHUVACANA||चरमाः चरमे
        अल्प|PUMS|PRATHAMA|BAHUVACANA||अल्पाः अल्पे
        अर्ध|PUMS|PRATHAMA|BAHUVACANA||अर्धाः अर्धे
        कतिपय|PUMS|PRATHAMA|BAHUVACANA||कतिपयाः कतिपये
        पूर्व RELATIVE_POSITION|PUMS|PRATHAMA|BAHUVACANA||पूर्वाः पूर्वे
        अधर RELATIVE_POSITION|PUMS|PRATHAMA|BAHUVACANA||अधराः अधरे
        स्व|PUMS|PRATHAMA|BAHUVACANA||स्वाः स्वे
        स्व|PUMS|PRATHAMA|BAHUVACANA|TATPURUSA JNYATI_DHANA|स्वाः
        अन्तर EXTERIOR_ASSOCIATION|PUMS|PRATHAMA|BAHUVACANA||अन्तराः अन्तरे
        सर्व|PUMS|PRATHAMA|BAHUVACANA||सर्वे
    """) { (words, linga, vibhakti, vacana, stated) ->
        val word = words.split(" "); val use = word.getOrNull(1)?.takeIf { it[0] in 'A'..'Z' }; val said = stated.split(" ").filter(String::isNotEmpty)
        val head = word.getOrNull(1)?.takeIf { use == null }
        SubantaEngine().deriveAll(SubantaDerivationRequest(word[0], Vibhakti.valueOf(vibhakti), Vacana.valueOf(vacana), Linga.valueOf(linga), compoundHeadUpadesha = head,
            samasaType = said.firstOrNull()?.let(SamasaType::valueOf), environments = said.drop(1).map(DerivationalEnvironment::valueOf).toSet(),
            lexicalUses = (setOfNotNull(use?.let { name -> LexicalUse.entries.first { it.name == name } }) + if (head == "पूर्व") setOf(LexicalUse.RELATIVE_POSITION) else emptySet())))
            .plain().sorted().joinToString(" ")
    }

    /** 1.4.9 in the Veda, and 1.2.44 with 1.2.48. */
    @Test fun `pati with a genitive, and what stays in one case`() {
        assertEquals(setOf("पतये", "पत्ये"), SubantaEngine().deriveAll(SubantaDerivationRequest("पति", Vibhakti.CHATURTHI, Vacana.EKAVACANA,
            environments = setOf(DerivationalEnvironment.CHANDAS, DerivationalEnvironment.SHASHTHI_YUKTA))).plain().toSet())
        fun compound(first: String, last: String, case: Vibhakti) = SamasaEngine().derive(listOf(dev.panini.analysis.SamasaPada(first), dev.panini.analysis.SamasaPada(last, case, linga = Linga.STRI)),
            SamasaType.TATPURUSA, outputLinga = Linga.PUMS).final.surface
        assertEquals("निष्कौशाम्बिः", compound("निस्", "कौशाम्बी", Vibhakti.PANCHAMI))
        assertEquals("अतिमालः", compound("अति", "माला", Vibhakti.DVITIYA))
    }

    /** 1.1.30, 1.1.48, 3.4.4, 3.4.5, 4.2.66, 8.3.85, 8.4.50: rules that only another sūtra asks. */
    @Test fun `rules that speak through others`() {
        fun dative(environments: Set<DerivationalEnvironment>) = SubantaEngine().deriveAll(SubantaDerivationRequest("मासपूर्व", Vibhakti.CHATURTHI, Vacana.EKAVACANA, environments = environments)).plain().toSet()
        assertEquals(setOf("मासपूर्वाय"), dative(setOf(DerivationalEnvironment.TRTIYA_SAMASA))) // 1.1.30
        val word = DerivationTerm("stem", "इन्द्र", TermKind.PRATIPADIKA)
        val said = DerivationState(listOf(word), context = DerivationalContext(environments = setOf(DerivationalEnvironment.SHAKATAYANA_MATA)))
        fun bars(word: String, at: Int, state: DerivationState = said) = dev.panini.ashtadhyayi.adhyaya8.pada4.TriprabhrtishuShakatayanasyaSutra.bars(state, word.toVarnas(), at)
        assertTrue(bars("इन्द्र", 1)); assertFalse(bars("अर्क", 2)); assertFalse(bars("इन्द्र", 1, DerivationState(listOf(word)))) // 8.4.50
        val asvara = dev.panini.ashtadhyayi.adhyaya1.pada1.EcaIgGhrasvadesheSutra
        assertEquals(listOf(Svara.I, Svara.U, Svara.I, Svara.U, null), listOf(Svara.E, Svara.O, Svara.AI, Svara.AU, Svara.AA).map(asvara::hrasva)) // 1.1.48
        val taught = dev.panini.ashtadhyayi.adhyaya4.pada2.ChandobrahmananiCaTadvishayaniSutra
        assertTrue(taught.mayNameTheText(DerivationState(listOf(word))))
        assertFalse(taught.mayNameTheText(DerivationState(listOf(word), context = DerivationalContext(environments = setOf(DerivationalEnvironment.CHANDAS))))) // 4.2.66
    }

    /** 3.4.23 न यद्यनाकाङ्क्षे: with यद्, and nothing more expected, neither क्त्वा nor णमुल्. */
    @Test fun `no gerund where nothing more is expected`() {
        fun gerunds(vararg said: DerivationalEnvironment) = runCatching { KrtSenseEngine().deriveAll(KrtSenseRequest("भुज्", meaning = DerivationalMeaning.SAHAKRIYA, environments = said.toSet())).map { it.stem } }.getOrNull()
        assertEquals(listOf("भुक्त्वा"), gerunds())
        assertNull(gerunds(DerivationalEnvironment.YAD_ANAKANKSHA))
    }

    /** 8.4.67 keeps 8.4.66 from an anudātta that has an udātta or a svarita after it. */
    @Test fun `a low vowel between two high ones stays low`() {
        fun accents(vararg said: AccentType): List<AccentType> {
            val rule = dev.panini.ashtadhyayi.adhyaya8.pada4.UdattadAnudattasyaSvaritahSutra
            val source = SvaraAssignmentSource.Lexical("test")
            val state = DerivationState(listOf(DerivationTerm("stem", "पचति", TermKind.PRATIPADIKA)), context = DerivationalContext(environments = setOf(DerivationalEnvironment.STATED_SVARA)),
                svaraAssignments = said.mapIndexed { i, accent -> SvaraAssignment(i, accent, source) })
            return (if (rule.matches(state)) rule.apply(state).state else state).svaraAssignments.sortedBy { it.vowelIndex }.map { it.accent }
        }
        val (high, low, falling) = listOf(AccentType.UDATTA, AccentType.ANUDATTA, AccentType.SVARITA)
        assertEquals(listOf(high, falling, low), accents(high, low, low))
        assertEquals(listOf(high, low, high), accents(high, low, high))
        assertEquals(listOf(high, low, falling), accents(high, low, falling))
    }

    @Test fun `sounds and their names`() {
        fun light(word: String, at: Int) = HrasvamLaghuSutra.names(word.toVarnas(), at)
        assertTrue(light("मुनि", 1)); assertFalse(light("कुण्ड", 1)); assertTrue(SamyogeGuruSutra.names("कुण्ड".toVarnas(), 1)); assertTrue(DirghamCaSutra.names("ईहा".toVarnas(), 0))
        assertEquals("इत्".toVarnas(), AcoAntyadiTiSutra.of("अग्निचित्".toVarnas())); assertEquals("आम्".toVarnas(), AcoAntyadiTiSutra.of("आताम्".toVarnas()))
        assertTrue(VrddhirYasyacamadisSutra.names("शाला".toVarnas())); assertFalse(VrddhirYasyacamadisSutra.names("सभासन्नयन".toVarnas())); assertTrue(TyadadiniCaSutra.names("तद्"))
        assertTrue(EngPracamDesheSutra.names("गोनर्द".toVarnas(), true)); assertFalse(EngPracamDesheSutra.names("देवदत्त".toVarnas(), false))
        assertTrue(YenaVidhisTadantasyaSutra.covers("चि".toVarnas(), "इ".toVarnas()))
        assertEquals(0.5 to 1.5, TasyaditaUdattamSutra.parts(2))
        assertTrue(KtvatosunkasunahSutra.isAvyaya(KrtAffix.KTVA) && KtvatosunkasunahSutra.isAvyaya(KrtAffix.TUMUN) && !KtvatosunkasunahSutra.isAvyaya(KrtAffix.GHAN))
        assertEquals("अयस्मय", AyasmayadiniChandasiSutra.word("अयस्", true)); assertNull(AyasmayadiniChandasiSutra.word("अयस्", false))
    }
}
