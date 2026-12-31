package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.phitsutra.PhitWord
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Accents worked out from the root, the affixes and the members, against the accented examples of the Kāśikā. */
class WordAccentTest {
    private val accent = WordAccent()

    /** The signs on each vowel, whichever side of a visarga or anusvāra the text writes them. */
    private fun signs(text: String): Pair<String, List<Char>> {
        val bare = text.filter { it != '\u0951' && it != '\u0952' }
        val marks = MutableList(bare.toVarnas().count { it is Svara }) { ' ' }
        text.forEachIndexed { i, c -> if (c == '\u0951' || c == '\u0952')
            marks[text.take(i).filter { it != '\u0951' && it != '\u0952' }.let { before -> DevanagariVowelLoci.positions(bare).count { it < before.length } } - 1] = c }
        return bare to marks
    }

    private fun check(rows: String, forms: (List<String>) -> List<AccentedForm>) {
        val wrong = rows.trimIndent().lines().filter { it.isNotBlank() }.mapNotNull { row ->
            val c = row.split("|")
            val got = runCatching { forms(c).map { it.marked() } }.getOrElse { listOf("${it::class.simpleName} ${it.message.orEmpty().take(160)}") }
            val want = c.last().split(" ")
            "$row => $got".takeIf { runCatching { got.map(::signs).toSet() != want.map(::signs).toSet() || signs(got.first()) != signs(want.first()) }.getOrDefault(true) }
        }
        assertEquals(emptyList(), wrong)
    }

    @Test fun `finite verbs`() = check("""
        BHVADI|पच्|LAT|TIP|||पच॑ति
        BHVADI|पच्|LAT|TAS|||पच॑तः
        BHVADI|पठ्|LAT|TIP|||पठ॑ति
        ADADI|ऊर्णु|LAT|TIP|||ऊ॒र्णौति॑
        ADADI|या|LAT|TIP|||याति॑
        TUDADI|तुद्|LAT|TAS|||तु॒दतः॑
        TUDADI|नुद्|LAT|TAS|||नु॒दतः॑
        SVADI|चि|LAT|TAS|||चि॒नु॒तः
        SVADI|चि|LAT|JHI|||चि॒न्वन्ति॑
        ADADI|हन्|LAT|TAS|||ह॒तः
        ADADI|स्वप्|LAT|JHI|||स्वप॑न्ति स्व॒पन्ति॑
        ADADI|श्वस्|LAT|JHI|||श्वस॑न्ति श्व॒सन्ति॑
        RUDHADI|हिंस्|LAT|JHI|||हिंस॑न्ति हिं॒सन्ति॑
        ADADI|स्वप्|LAT|TAS|||स्व॒पि॒तः
        ADADI|अस्|LOT|TIP|||अस्तु॑
        BHVADI|श्रु|LAT|TIP|||शृ॒णोति॑
        BHVADI|श्रु|LAT|TAS|||शृ॒णु॒तः
        BHVADI|श्रु|LAT|JHI|||शृ॒ण्वन्ति॑
        ADADI|हन्|LAT|THA|||ह॒थ
        KRYADI|लू|LAT|TIP|||लु॒नाति॑
        KRYADI|लू|LAT|TAS|||लु॒नी॒तः
        KRYADI|पू|LAT|TAS|||पु॒नी॒तः
        BHVADI|पच्|LAT|VAS|||पचा॑वः
        ADADI|आस्|LAT|TA|||आस्ते॑
        ADADI|सू|LAT|TA|||सूते॑
        ADADI|शी|LAT|TA|||शेते॑
        ADADI|ह्नु|LAT|TA|||ह्नु॒ते
        TANADI|कृ|LUT|TIP|||क॒र्ता
        TANADI|कृ|LUT|TAS|||क॒र्तारौ॑
        TANADI|कृ|LUT|JHI|||क॒र्तारः॑
        TUDADI|मृ|LRT|TIP|||म॒रि॒ष्यति॑
        ADADI|शी|LIT|TA|||शि॒श्ये
        ADADI|शी|LIT|ATAM|||शि॒श्याते॑
        ADADI|शी|LIT|JHA|||शि॒श्यि॒रे
        ADADI|या|LIT|SIP|||य॒याथ॑
        KRYADI|लू|LIT|SIP|||लु॒लवि॑थ लु॒ल॒विथ॑ लु॒ल॒वि॒थ लुल॑विथ
        JUHOTYADI|दा|LAT|TIP|||ददा॑ति
        JUHOTYADI|दा|LAT|JHI|||दद॑ति
        JUHOTYADI|दा|LOT|JHI|||दद॑तु
        JUHOTYADI|धा|LAT|JHI|||दध॑ति
        JUHOTYADI|दा|LING|TIP|||द॒द्यात्
        JUHOTYADI|मा|LAT|TA|||मिमी॑ते
        JUHOTYADI|भी|LAT|TIP|||बि॒भेति॑
        JUHOTYADI|ह्री|LAT|TIP|||जि॒ह्रेति॑
        JUHOTYADI|भृ|LAT|TIP|||बि॒भर्ति॑
        JUHOTYADI|हु|LAT|TIP|||जु॒होति॑
        ADADI|जागृ|LAT|TIP|||जा॒गर्ति॑
        ADADI|जागृ|LAT|JHI|||जाग्र॑ति
        ADADI|दरिद्रा|LAT|TIP|||द॒रि॒द्राति॑
        TANADI|कृ|LAT|TIP|||क॒रोति॑
        TANADI|कृ|LING|TIP|||कु॒र्यात्
        BHVADI|पच्|LAT|TIP|सन्||पिप॑क्षति
        CURADI|चुर्|LAT|TIP|||चो॒रय॑ति
        TANADI|कृ|LAT|TA||KARMANI|क्रि॒यते॑
        BHVADI|लप्|LAT|TIP|यङ्|LUK|लाल॑पीति
        BHVADI|ईक्ष्|LANG|TA|||ऐक्ष॑त
        BHVADI|पच्|LANG|TIP|||अप॑चत्
    """) { c ->
        val a = TingAffix.valueOf(c[3])
        accent.tinanta(TingantaDerivationRequest(c[1], a.vacana, a.purusha, Lakara.valueOf(c[2]), pada = a.pada, gana = DhatuGana.valueOf(c[0]),
            sanadiPratyayas = listOf(c[4]).filter(String::isNotEmpty), prayoga = if (c[5] == "KARMANI") Prayoga.KARMANI else Prayoga.KARTARI, yangLuk = c[5] == "LUK"))
    }

    /** 6.1.187 without the अट् (6.4.74), and 6.1.195 where the object is spoken of as the agent. */
    @Test fun `aorists with माङ् and objects spoken of as agents`() = check("""
        08.0010|LUNG|TAS|MANG_YOGA|कार्ष्टा॑म् का॒र्ष्टाम्
        09.0016|LUNG|TAS|MANG_YOGA|लावि॑ष्टाम् ला॒विष्टा॑म्
        08.0010|LUNG|MIP|MANG_YOGA|कार्ष॑म् का॒र्षम्
        09.0016|LUNG|MIP|MANG_YOGA|लावि॑षम् ला॒विष॑म्
        09.0016|LAT|TA|KARMAKARTR|लूय॑ते लू॒यते॑
        09.0017|LAT|TA|KARMAKARTR|स्तीर्य॑ते स्ती॒र्यते॑
        07.0002|LAT|TA|KARMAKARTR|भि॒द्यते॑
        09.0016|LAT|TA||लू॒यते॑
    """) { c ->
        val a = TingAffix.valueOf(c[2])
        accent.tinanta(TingantaDerivationRequest(c[0], a.vacana, a.purusha, Lakara.valueOf(c[1]), pada = a.pada,
            prayoga = if (c[1] == "LAT") Prayoga.KARMANI else Prayoga.KARTARI, environments = setOfNotNull(c[3].takeIf(String::isNotEmpty)?.let(DerivationalEnvironment::valueOf))))
    }

    @Test fun `no augment with माङ्`() {
        fun form(root: String, affix: TingAffix, lakara: Lakara) = TingantaEngine().deriveAll(TingantaDerivationRequest(root, affix.vacana, affix.purusha, lakara, pada = affix.pada,
            environments = setOf(DerivationalEnvironment.MANG_YOGA))).map { it.final.surface }
        assertEquals(listOf("भूत्", "भूद्"), form("01.0001", TingAffix.TIP, Lakara.LUNG))
        assertEquals(listOf("कार्षीत्", "कार्षीद्"), form("08.0010", TingAffix.TIP, Lakara.LUNG))
        assertEquals(listOf("करोत्", "करोद्"), form("08.0010", TingAffix.TIP, Lakara.LANG))
        assertEquals(listOf("ईहिष्ट"), form("01.0719", TingAffix.TA, Lakara.LUNG))
        assertEquals(listOf("ईहत"), form("01.0719", TingAffix.TA, Lakara.LANG))
    }

    /** 6.1.169, 6.1.170 and 6.1.222. */
    @Test fun `case endings after a compound and after अञ्च्`() {
        fun forms(stem: String, udatta: Int, vibhakti: Vibhakti, vacana: Vacana, uttarapada: String? = null, chandas: Boolean = false) =
            accent.inflect(AccentedWord.of(stem, udatta), vibhakti, vacana, uttarapada = uttarapada, chandas = chandas).map { signs(it.marked()) }
        val eka = Vacana.EKAVACANA; val bahu = Vacana.BAHUVACANA
        assertEquals(listOf("प॒र॒म॒वा॒चा", "प॒र॒म॒वाचा॑").map(::signs), forms("परमवाच्", 3, Vibhakti.TRTIYA, eka, "वाच्"))
        assertEquals(listOf(signs("अ॒ग्नि॒चिता॑")), forms("अग्निचित्", 2, Vibhakti.TRTIYA, eka))
        assertEquals(listOf(signs("सु॒गुना॑")), forms("सुगु", 1, Vibhakti.TRTIYA, eka, "गो"))
        assertEquals(listOf(signs("द॒धीचः॑")), forms("दध्यच्", 1, Vibhakti.DVITIYA, bahu))
        assertEquals(listOf(signs("म॒धूचा॑")), forms("मध्वच्", 1, Vibhakti.TRTIYA, eka))
        assertEquals(listOf(signs("द॒धी॒चः")), forms("दध्यच्", 1, Vibhakti.DVITIYA, bahu, chandas = true))
        assertEquals(listOf(signs("प्र॒ती॒चः")), forms("प्रत्यच्", 1, Vibhakti.DVITIYA, bahu, chandas = true))
    }

    /** 6.1.200, 6.2.51 and 6.2.140–6.2.142: accents that one rule gives together. */
    @Test fun `words with two or three accents`() {
        assertEquals(listOf("कर्त॒वै", "अन्वे॑त॒वै", "परि॑स्तरित॒वै", "अ॒भिच॑रित॒वै").map(::signs),
            listOf("कर्तवै" to null, "अन्वेतवै" to "अनु", "परिस्तरितवै" to "परि", "अभिचरितवै" to "अभि").map { (word, gati) -> signs(accent.tavai(word, gati).marked()) })
        fun word(text: String, vararg udattas: Int) = AccentedWord.of(text, null).let { it.copy(accents = it.accents.mapIndexed { i, a -> if (i in udattas) AccentType.UDATTA else a }) }
        fun nominative(stem: String, first: AccentedWord, second: AccentedWord, type: SamasaType, vacana: Vacana, vararg senses: SamasaSense) =
            signs(accent.compound(stem, first, second.surface, type, senses = senses.toSet(), secondAccent = second).single()
                .let { accent.inflect(it.word, Vibhakti.PRATHAMA, vacana).single() }.marked())
        val gods = SamasaSense.DEVATA; val dvandva = SamasaType.DVANDVA; val dual = Vacana.DVIVACANA; val one = Vacana.EKAVACANA
        val indra = word("इन्द्र", 0)
        assertEquals(signs("वन॒स्पतिः॑"), nominative("वनस्पति", word("वन", 0), word("पति", 0), SamasaType.TATPURUSA, one))
        assertEquals(signs("बृह॒स्पतिः॑"), nominative("बृहस्पति", word("बृहत्", 0), word("पति", 0), SamasaType.TATPURUSA, one))
        assertEquals(signs("नरा॒शंसः॑"), nominative("नराशंस", word("नर", 0), word("शंस", 0), SamasaType.TATPURUSA, one))
        assertEquals(signs("इन्द्रा॒सोमौ॑"), nominative("इन्द्रासोम", indra, word("सोम", 0), dvandva, dual, gods))
        assertEquals(signs("इन्द्रा॒वरु॑णौ"), nominative("इन्द्रावरुण", indra, word("वरुण", 0), dvandva, dual, gods))
        assertEquals(signs("इन्द्रा॒बृह॒स्पती॑"), nominative("इन्द्राबृहस्पति", indra, word("बृहस्पति", 0, 2), dvandva, dual, gods))
        assertEquals(signs("इ॒न्द्रा॒ग्नी"), nominative("इन्द्राग्नि", indra, word("अग्नि", 1), dvandva, dual, gods))
        assertEquals(signs("इ॒न्द्र॒वा॒यू"), nominative("इन्द्रवायु", indra, word("वायु", 1), dvandva, dual, gods))
        assertEquals(signs("सोमा॑रु॒द्रौ"), nominative("सोमारुद्र", word("सोम", 0), word("रुद्र", 1), dvandva, dual, gods))
        assertEquals(signs("प्ल॒क्ष॒न्य॒ग्रो॒धौ"), nominative("प्लक्षन्यग्रोध", word("प्लक्ष", 0), word("न्यग्रोध", 0), dvandva, dual))
    }

    @Test fun `krt words`() = check("""
        डुपचँष्|GHAN||पा॒कः
        त्यजँ|GHAN||त्यागः॑ त्या॒गः
        भिदिँर्|GHAN||भेदः॑
        डुकृञ्|NYAT||का॒र्यः॑
        हृञ्|NYAT||हा॒र्यः॑
        चिञ्|YAT||चेयः॑
        जि|YAT||जेयः॑
        डुकृञ्|ANIYAR||क॒र॒णीयः॑
        हृञ्|ANIYAR||ह॒र॒णीयः॑
        डुकृञ्|KTA||कृ॒तः
        हृञ्|KTA||हृ॒तः
        रक्षँ|KTA||र॒क्षि॒तः
        डुकृञ्|NVUL||कार॑कः
        डुकृञ्|NVUL|प्र|प्र॒कार॑कः
        डुकृञ्|LYUT|प्र|प्र॒कर॑णः
        हृञ्|NVUL|प्र|प्र॒हार॑कः
        हृञ्|LYUT|प्र|प्र॒हर॑णः
        डुकृञ्|KTA|प्र|प्रकृ॑तः
        हृञ्|KTA|प्र|प्रहृ॑तः
        भिदिँर्|GHAN|प्र|प्र॒भे॒दः
        लूञ्|AP|प्र|प्र॒ल॒वः
    """) { c ->
        accent.krdanta(KrdantaDerivationRequest(c[0], Samjna.valueOf(c[1]), upasarga = c[2].takeIf(String::isNotEmpty)))
            .flatMap { accent.inflect(it.word, Vibhakti.PRATHAMA, Vacana.EKAVACANA) }
    }

    @Test fun `indeclinable and feminine krt words`() = check("""
        डुकृञ्|TUMUN|प्र|प्रक॑र्तुम्
        डुकृञ्|KTIN|प्र|प्रकृ॑ति
        डुकृञ्|TUMUN||कर्तु॑म्
        डुकृञ्|KTVA||कृ॒त्वा
    """) { c -> accent.krdanta(KrdantaDerivationRequest(c[0], Samjna.valueOf(c[1]), upasarga = c[2].takeIf(String::isNotEmpty))) }

    /** stem | its accented vowel, from 0 | case | number | gender | forms */
    @Test fun `case forms`() = check("""
        वाच्|0|TRTIYA|EKAVACANA|STRI|वा॒चा
        वाच्|0|TRTIYA|DVIVACANA|STRI|वा॒ग्भ्याम्
        वाच्|0|TRTIYA|BAHUVACANA|STRI|वा॒ग्भिः
        वाच्|0|CHATURTHI|BAHUVACANA|STRI|वा॒ग्भ्यः
        वाच्|0|PRATHAMA|DVIVACANA|STRI|वाचौ॑
        वाच्|0|PRATHAMA|BAHUVACANA|STRI|वाचः॑
        राजन्|0|TRTIYA|EKAVACANA|PUMS|राज्ञा॑
        राजन्|0|CHATURTHI|EKAVACANA|PUMS|राज्ञे॑
        राजन्|0|SAPTAMI|BAHUVACANA|PUMS|राज॑सु
        हरि|0|TRTIYA|EKAVACANA|PUMS|हरि॑णा
        गिरि|1|TRTIYA|EKAVACANA|PUMS|गि॒रिणा॑
        अग्नि|1|SASTHI|BAHUVACANA|PUMS|अ॒ग्नी॒नाम् अ॒ग्नीना॑म्
        वायु|1|SASTHI|BAHUVACANA|PUMS|वा॒यू॒नाम् वा॒यूना॑म्
        कर्तृ|1|SASTHI|BAHUVACANA|PUMS|क॒र्तॄ॒णाम् क॒र्तॄणा॑म्
        षष्|0|TRTIYA|BAHUVACANA|PUMS|ष॒ड्भिः
        त्रि|0|TRTIYA|BAHUVACANA|PUMS|त्रि॒भिः
        पञ्चन्|0|SASTHI|BAHUVACANA|PUMS|प॒ञ्चा॒नाम्
        सप्तन्|1|SASTHI|BAHUVACANA|PUMS|स॒प्ता॒नाम्
        पञ्चन्|0|TRTIYA|BAHUVACANA|PUMS|प॒ञ्चभिः॑ प॒ञ्च॒भिः
        सप्तन्|1|TRTIYA|BAHUVACANA|PUMS|स॒प्तभिः॑ स॒प्त॒भिः
        चतुर्|1|TRTIYA|BAHUVACANA|PUMS|च॒तुर्भिः॑ च॒तु॒र्भिः
        कर्तृ|1|TRTIYA|EKAVACANA|PUMS|क॒र्त्रा
        कुमारी|2|PRATHAMA|DVIVACANA|STRI|कु॒मा॒र्यौ॑
    """) { c -> accent.inflect(AccentedWord.of(c[0], c[1].toInt()), Vibhakti.valueOf(c[2]), Vacana.valueOf(c[3]), Linga.valueOf(c[4])) }

    /** 6.1.167–6.1.212: stem:accented vowel:its affix | case | number | gender | CHANDAS | the sūtra | forms */
    @Test fun `case forms that have a sutra of their own`() {
        val wrong = """
            चतुर्:1|DVITIYA|BAHUVACANA|PUMS||6.1.167|च॒तुरः॑
            ब्रह्मबन्धू:3:ऊङ्|TRTIYA|EKAVACANA|STRI||8.2.4|ब्र॒ह्म॒ब॒न्ध्वा॑
            नदी:1:ङीप्|SASTHI|BAHUVACANA|STRI|CHANDAS|6.1.178|न॒दी॒नाम् न॒दीना॑म्
            पञ्चन्:0|TRTIYA|BAHUVACANA|PUMS|CHANDAS|6.1.180|प॒ञ्चभिः॑
            पञ्चन्:0|TRTIYA|BAHUVACANA|PUMS||6.1.181|प॒ञ्चभिः॑ प॒ञ्च॒भिः
            दिव्:0|TRTIYA|BAHUVACANA|STRI||3.1.4|द्युभिः॑
            दिव्:0|TRTIYA|EKAVACANA|STRI||6.1.171|दि॒वा
            गो:0|TRTIYA|EKAVACANA|STRI||3.1.4|गवा॑
            नृ:0|TRTIYA|BAHUVACANA|PUMS||6.1.184|नृभिः॑ नृ॒भिः
            सर्व:1|PRATHAMA|DVIVACANA|PUMS||6.1.191|सर्वौ॑
            पथिन्:1|PRATHAMA|EKAVACANA|PUMS||6.1.199|पन्थाः॑
            पथिन्:1|PRATHAMA|DVIVACANA|PUMS||6.1.199|पन्था॑नौ
            युष्मद्:1|SASTHI|EKAVACANA|PUMS||6.1.211|तव॑
            अस्मद्:1|SASTHI|EKAVACANA|PUMS||6.1.211|मम॑
            युष्मद्:1|CHATURTHI|EKAVACANA|PUMS||6.1.212|तुभ्य॑म्
            अस्मद्:1|CHATURTHI|EKAVACANA|PUMS||6.1.212|मह्य॑म्
        """.trimIndent().lines().mapNotNull { row ->
            val c = row.split("|"); val stem = c[0].split(":")
            val got = accent.inflect(AccentedWord.of(stem[0], stem[1].toInt()), Vibhakti.valueOf(c[1]), Vacana.valueOf(c[2]), Linga.valueOf(c[3]),
                sourceSuffixUpadeshas = setOfNotNull(stem.getOrNull(2)), chandas = c[4] == "CHANDAS")
            "$row => ${got.map { it.marked() }} ${got.map { form -> form.applications.map { it.sutra } }}".takeIf { got.map { signs(it.marked()) } != c[6].split(" ").map(::signs) || got.first().applications.none { it.sutra == c[5] } }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    /** 6.1.160, 6.1.201–6.1.221: word:the vowel accented by its affix:affix | what is meant | the sūtra ("-": none) | the vowels that may be accented */
    @Test fun `words that have a sutra of their own`() {
        val wrong = """
            उञ्छ:0||6.1.160|1
            युग:0|KALA_RATHANGA|6.1.160|1
            युग:0||-|0
            गर:0|DUSHYA|6.1.160|1
            वेद:0|KARANA|6.1.160|1
            क्षय:1|NIVASA|6.1.201|0
            क्षय:1||-|1
            जय:1|KARANA|6.1.202|0
            जय:1||-|1
            वृष:1||6.1.203|0
            जन:1||6.1.203|0
            चञ्चा:1|UPAMANA SAMJNA|6.1.204|0
            दत्त:1:क्त|SAMJNA|6.1.205|0
            दत्त:1:क्त||-|1
            त्रात:1:क्त|SAMJNA|-|1
            शुष्क:1:क्त||6.1.206|0
            आशित:2:क्त|KARTR|6.1.207|0
            रिक्त:1:क्त||6.1.208|0 1
            रिक्त:1:क्त|SAMJNA|6.1.205|0
            जुष्ट:1:क्त|CHANDAS|6.1.209|0 1
            जुष्ट:1:क्त|MANTRA|6.1.210|0
            जुष्ट:1:क्त||-|1
            ईड्य:1:ण्यत्||6.1.214|0
            वार्य:1:ण्यत्||6.1.214|0
            वेणु:1||6.1.215|0 1
            इन्धान:2||6.1.215|0 2
            राग:1:घञ्||6.1.216|0 1
            उदुम्बरावती:5:मतुप्|SAMJNA|6.1.219|3
            अजिरवती:2:मतुप्|SAMJNA|6.1.220|4
            अहीवती:1:मतुप्|SAMJNA|6.1.221|3
        """.trimIndent().lines().mapNotNull { row ->
            val c = row.split("|"); val word = c[0].split(":")
            val got = accent.named(AccentedWord.of(word[0], word[1].toInt()), c[1].split(" ").filter(String::isNotEmpty).map(ShabdaSense::valueOf).toSet(), word.getOrNull(2))
            val at = got.joinToString(" ") { form -> "${form.word.accents.indexOf(AccentType.UDATTA)}" }
            val by = got.first().applications.map { it.sutra }
            "$row => $at $by".takeIf { at != c[3] || (if (c[2] == "-") by.isNotEmpty() else c[2] !in by) }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `namul and an aorist in chang without its augment`() {
        assertEquals(listOf("जाग॑रम्", "जा॒गर॑म्").map(::signs), accent.krdanta(KrdantaDerivationRequest("02.0067", Samjna.NAMUL)).map { signs(it.marked()) })
        assertEquals(listOf("ची॒कर॑ताम्", "ची॒क॒रता॑म्").map(::signs), accent.tinanta(TingantaDerivationRequest("08.0010", Vacana.DVIVACANA, Purusha.PRATHAMA, Lakara.LUNG, pada = PadaType.PARASMAIPADA,
            sanadiPratyayas = listOf("णिच्"), environments = setOf(DerivationalEnvironment.MANG_YOGA))).map { signs(it.marked()) })
    }

    @Test fun vocative() {
        assertEquals("देव॑दत्त", accent.inflect(AccentedWord.of("देवदत्त", 3), Vibhakti.PRATHAMA, Vacana.EKAVACANA, vocative = true).single().marked())
    }

    @Test fun `an underived stem has the accent of the Phitsutras and keeps it in its cases`() {
        val ghrta = accent.stem(PhitWord("घृत", setOf(dev.panini.core.Linga.NAPUMSAKA))).single()
        assertEquals(signs("घृ॒त"), signs(ghrta.marked()))
        assertEquals("phit:1.21", ghrta.applications.single().sutra)
        assertEquals(signs("क॒ल्याण॑"), signs(accent.stem(PhitWord("कल्याण")).single().marked()))
        assertEquals(signs("वना॑नि"), signs(accent.inflect(accent.stem(PhitWord("वन", setOf(dev.panini.core.Linga.NAPUMSAKA))).single().word,
            Vibhakti.PRATHAMA, Vacana.BAHUVACANA, dev.panini.core.Linga.NAPUMSAKA).single().marked()))
    }

    @Test fun `compounds`() {
        fun compound(surface: String, first: String, udatta: Int, type: SamasaType, kind: PurvapadaKind? = null) =
            signs(accent.compound(surface, AccentedWord.of(first, udatta), type, kind).marked())
        assertEquals(signs("रा॒ज॒पु॒रु॒ष"), compound("राजपुरुष", "राजन्", 0, SamasaType.TATPURUSA))
        assertEquals(signs("न॒दी॒घो॒ष"), compound("नदीघोष", "नदी", 1, SamasaType.TATPURUSA))
        assertEquals(signs("यूप॑वलज"), compound("यूपवलज", "यूप", 0, SamasaType.BAHUVRIHI))
        assertEquals(signs("सु॒व्री॒हि"), compound("सुव्रीहि", "सु", 0, SamasaType.BAHUVRIHI))
        assertEquals(signs("अ॒मा॒ष"), compound("अमाष", "अ", 0, SamasaType.BAHUVRIHI))
        assertEquals(signs("तुल्य॑श्वेत"), compound("तुल्यश्वेत", "तुल्य", 0, SamasaType.KARMADHARAYA, PurvapadaKind.TULYARTHA))
        assertEquals(signs("कि॒रिका॑ण"), compound("किरिकाण", "किरि", 1, SamasaType.TATPURUSA, PurvapadaKind.TRTIYA))
    }

    /** 6.1.179–6.1.181 hold after every षट्, not only up to दशन्: एकाद॒शभिः as पञ्चभिः. */
    @Test
    fun `the numerals from eleven to nineteen follow the shat accents`() {
        for (stem in listOf("पञ्चन्", "एकादशन्", "पञ्चदशन्")) {
            val forms = WordAccent().inflect(AccentedWord.of(stem, 0), Vibhakti.TRTIYA, Vacana.BAHUVACANA)
            assertTrue(forms.any { form -> form.applications.any { it.sutra == "6.1.181" } &&
                form.word.accents.indexOf(AccentType.UDATTA) == form.word.accents.size - 2 }, stem)
        }
    }
}
