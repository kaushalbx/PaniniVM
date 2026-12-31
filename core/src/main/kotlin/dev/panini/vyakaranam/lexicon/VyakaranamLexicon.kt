package dev.panini.vyakaranam.lexicon

import dev.panini.core.Linga
import dev.panini.dhatupatha.Dhatu

import dev.panini.core.NominalCategory
import dev.panini.analysis.SemanticRelation
import dev.panini.derivation.NominalStemFormation
import dev.panini.core.LingaSemanticClass

data class PratipadikaEntry(
    val text: String,
    val linga: Set<Linga>,
    val stemClass: String? = null,
    val ganaNames: Set<String> = emptySet(),
    val lingaRuleIds: Set<String> = emptySet(),
    val categories: Set<NominalCategory> = emptySet(),
    val semanticRelations: Set<SemanticRelation> = emptySet(),
    /** Independently sourced meaning classes consumed by Liṅgānuśāsana rules. */
    val lingaSemanticClasses: Set<LingaSemanticClass> = emptySet(),
    /** Independently established derivational affix used by Liṅgānuśāsana. */
    val lingaPratyaya: String? = null,
    /** Declared morphology, independent of the spelling or gender. */
    val stemFormation: NominalStemFormation = NominalStemFormation.UNSPECIFIED,
    val upadesha: String = text,
    val nominalUse: dev.panini.analysis.NominalUse = dev.panini.analysis.NominalUse.ENTITY,
    val nominalMeanings: Set<dev.panini.analysis.NominalMeaning> = emptySet(),
    /** The affixes a kṛt stem was made with, and its Dhātupāṭha root, where its case forms depend on them (भवत्, ददत्). */
    val madeWith: Set<String> = emptySet(),
    val madeFrom: String? = null,
)

interface PratipadikaLexicon {
    fun findPratipadika(text: String): PratipadikaEntry?
}

/** Shared lexical metadata for established pratipadikas used across runtimes. */
object StandardPratipadikaLexicon : PratipadikaLexicon {
    private val entries = buildMap {
        put("नील", PratipadikaEntry(
            "नील", setOf(Linga.PUMS, Linga.NAPUMSAKA),
            nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
            nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.PROPERTY),
        ))
        put("नीला", PratipadikaEntry(
            "नीला", setOf(Linga.STRI), stemFormation = NominalStemFormation.AP, upadesha = "नील",
            nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
            nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.PROPERTY),
        ))
        put("उत्पल", PratipadikaEntry("उत्पल", setOf(Linga.NAPUMSAKA)))
        put("ज्ञान", PratipadikaEntry("ज्ञान", setOf(Linga.NAPUMSAKA)))
        listOf("सङ्ख्या", "गुण", "वृद्धि", "लोप", "साधकतमम्", "कर्म", "करणम्").forEach { text ->
            put(
                text,
                PratipadikaEntry(
                    text = text,
                    linga = emptySet(),
                    categories = setOf(NominalCategory.TECHNICAL_SAMJNA),
                ),
            )
        }
        listOf("मूल्य", "परिमाण", "मान", "फल", "परीक्षण", "गणित", "वार्तिक", "वार्त्तिक").forEach { text ->
            put(text, PratipadikaEntry(text = text, linga = setOf(Linga.NAPUMSAKA)))
        }
        // Technical category and grammatical gender are independent metadata.
        put("सङ्ख्या", getValue("सङ्ख्या").copy(linga = setOf(Linga.STRI), stemFormation = NominalStemFormation.AP))
        put("सूची", PratipadikaEntry("सूची", setOf(Linga.STRI)))
        put("कर्मन्", PratipadikaEntry("कर्मन्", setOf(Linga.NAPUMSAKA),
            categories = setOf(NominalCategory.TECHNICAL_SAMJNA)))
        put("शब्द", PratipadikaEntry("शब्द", emptySet()))
        // Independently attested masculine nominal examples, not corpus output aliases:
        // Kāśikā 6.1.113 (vṛkṣa/plakṣa), 6.1.114 (puruṣa), and
        // Siddhāntakaumudī/Bālamanoramā on those rules (Śiva).
        listOf("वृक्ष", "प्लक्ष", "पुरुष", "शिव").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS)))
        }
        // Kāśikā 6.1.113 independently attests अग्निरत्र (not preceding अ).
        put("अग्नि", PratipadikaEntry("अग्नि", setOf(Linga.PUMS)))
        // Independently attested masculine dictionary entry: Vācaspatyam udadhi.
        // Kapi belongs to the exact Liṅgānuśāsana 109 enumeration below.
        put("उदधि", PratipadikaEntry("उदधि", setOf(Linga.PUMS)))
        // Siddhāntakaumudī 187ff. (Rāma); Śabdamañjarī, nominal table p.15 (deva).
        // These are lexical stems; their case forms are generated with full proofs.
        listOf("राम", "देव").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS)))
        }
        // Amarakośa (GRETIL 2.8.1352, vaiśyavarga): पादस्तुरीयो भागः स्यादंशभागौ तु वण्टके. पादः, भागः and the dual अंशभागौ are
        // masculine forms, which is how the kośa states gender; 1.3.206 (कला तु षोडशो भागो) has भाग masculine too. The
        // fraction words of §7.17 decline from these.
        listOf("भाग", "अंश", "पाद").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS)))
        }
        // लब्धि, the quotient: लभ् + क्तिन् (3.3.94 स्त्रियां क्तिन्), so Liṅgānuśāsana 9 क्तिन्नन्तः makes it feminine.
        put("लब्धि", PratipadikaEntry("लब्धि", emptySet(), lingaPratyaya = "क्तिन्"))
        // Masculine nominal stems explicitly attested by Amarakośa:
        // ghaṭa 2.9.32, putra 2.6.27, doṣa 3.3.226, guru 1.3.24/2.7.7,
        // hetu 1.4.28, and prabhu 3.1.23. Admit stems, never corpus surface forms; gender is
        // attached by the Liṅgānuśāsanam-layer PaninianPratipadikaLexicon.
        listOf("घट", "पुत्र", "दोष", "गुरु", "हेतु", "प्रभु").forEach { text ->
            put(text, PratipadikaEntry(text, emptySet()))
        }
        // Amarakośa 1.11.518–520 enumerates these as ocean synonyms.
        // Gender is assigned by Liṅgānuśāsana 43, not stored lexically.
        listOf("सागर", "रत्नाकर").forEach { text ->
            put(text, PratipadikaEntry(text, emptySet(),
                lingaSemanticClasses = setOf(LingaSemanticClass.SAMUDRA_ABHIDHANA)))
        }
        // Amarakośa 2.8.1152 attests विजयः; its vi-√ji-ac formation is in the
        // domain of Liṅgānuśāsana 37. Gender remains assigned by that rule.
        put("विजय", PratipadikaEntry("विजय", emptySet(), lingaPratyaya = "अच्"))
        // गणना: curādi √गण + णिच्, युच् by 3.3.107 (ण्यासश्रन्थो युच्), then टाप् by 4.1.4.
        // Gender is assigned by Liṅgānuśāsana 11 (ऊङाबन्तश्च), not stored lexically.
        put("गणना", PratipadikaEntry("गणना", emptySet(), lingaPratyaya = "टाप्",
            stemFormation = NominalStemFormation.AP))
        // प्रक्रिया: प्र + √कृ + श by 3.3.100 (कृञः श च); अवस्था: अव + √स्था + अङ् by 3.3.106
        // (आतश्चोपसर्गे); both then take टाप् by 4.1.4. सीमा: सीमन् + डाप् by 4.1.13
        // (डाबुभाभ्यामन्यतरस्याम्). Gender is assigned by Liṅgānuśāsana 11 (ऊङाबन्तश्च).
        put("प्रक्रिया", PratipadikaEntry("प्रक्रिया", emptySet(), lingaPratyaya = "टाप्",
            stemFormation = NominalStemFormation.AP))
        put("अवस्था", PratipadikaEntry("अवस्था", emptySet(), lingaPratyaya = "टाप्",
            stemFormation = NominalStemFormation.AP))
        put("सीमा", PratipadikaEntry("सीमा", emptySet(), lingaPratyaya = "डाप्",
            stemFormation = NominalStemFormation.AP))
        // लता: लत + अच् + टाप् ("लतति वेष्टयति"), the traditional kośa derivation; Amarakośa
        // (vanauṣadhivarga: वल्ली तु व्रततिर्लता) attests it. टाप् is by 4.1.4 (अजाद्यतष्टाप्).
        // √लत is not in this project's Dhātupāṭha, so the अच् stage is lexical, not derived here.
        // Gender is assigned by Liṅgānuśāsana (11 ऊङाबन्तश्च; 18 also names लता), not stored.
        put("लता", PratipadikaEntry("लता", emptySet(), lingaPratyaya = "टाप्",
            stemFormation = NominalStemFormation.AP))
        // कथा: curādi √कथ + णिच्, अङ् by 3.3.104 (चिन्तिपूजिकथिकुम्बिचर्चश्च); विद्या: √विद् + क्यप् by
        // 3.3.99 (संज्ञायां समजनिषदनिपतमनविदषुञ्शीङ्भृञिणः); भाषा: √भाष + अ by 3.3.103 (गुरोश्च हलः).
        // Each then takes टाप् by 4.1.4 (अजाद्यतष्टाप्).
        // सीता (Amarakośa 2.9.14 सीता लाङ्गलपद्धतिः), माला (माल्यं मालास्रजौ) and कन्या (कन्या कुमारी) are
        // attested feminine ā-stems whose आप् declension (सीतायाः, by 7.3.113 याडापः) is attested; their
        // formation is lexical, not derived here. All six get their gender from Liṅgānuśāsana 11.
        // ज्या "bowstring, sine" (Amarakośa 2.8.86 मौर्वी ज्या शिञ्जिनी गुणः) is likewise a lexical feminine ā-stem;
        // as the final member it gives त्रिज्या its gender (2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः).
        for (stem in listOf("कथा", "विद्या", "भाषा", "सीता", "माला", "कन्या", "ज्या", "घण्टा")) {
            put(stem, PratipadikaEntry(stem, emptySet(), lingaPratyaya = "टाप्",
                stemFormation = NominalStemFormation.AP))
        }
        // गदा: √गद् + अच् (पचादि) + टाप्; लङ्का is a name with आप्. Their case forms (गदया, लङ्कायाम्) are those of आबन्त stems.
        // बालिका: बाल + कन् + टाप्, with इ by 7.3.44.
        // नौका: नौ + क + टाप्, a boat.
        for (stem in listOf("गदा", "लङ्का", "बालिका", "नौका")) put(stem, PratipadikaEntry(stem, emptySet(), lingaPratyaya = "टाप्", stemFormation = NominalStemFormation.AP))
        // Exceptions to the rule for stems with ल before the final अ that the Liṅgānuśāsana does not name: नकुलः, तिलः.
        for (stem in listOf("नकुल", "तिल")) put(stem, PratipadikaEntry(stem, setOf(Linga.PUMS)))
        // भद्र and कल्याण, good fortune, are neuter (Amarakośa, Kālavarga: श्वःश्रेयसं शिवं भद्रं कल्याणं मङ्गलं शुभम्); said of a man they are masculine.
        for (stem in listOf("भद्र", "कल्याण")) put(stem, PratipadikaEntry(stem, setOf(Linga.NAPUMSAKA, Linga.PUMS)))
        // कार्य: √कृ + ण्यत् (3.1.124); as a noun, "what is to be done", neuter.
        put("कार्य", PratipadikaEntry("कार्य", setOf(Linga.NAPUMSAKA)))
        // आलस्य: अलस + ष्यञ् by 5.1.124. Liṅgānuśāsana 121 त्वष्यञौ तद्धितौ gives the neuter.
        put("आलस्य", PratipadikaEntry("आलस्य", emptySet(), lingaPratyaya = "ष्यञ्"))
        // ङी-formed feminine ī-stems. नदी and देवी: नदट् and देवट् are पचादि (3.1.134), so टित्, and take ङीप् by
        // 4.1.15 (टिड्ढाणञ्…); कुमारी: ङीप् by 4.1.20 (वयसि प्रथमे); गौरी: ङीष् by 4.1.41 (षिद्गौरादिभ्यश्च);
        // स्त्री: √स्त्यै + ड्रट् (Uṇādi स्त्यायतेर्ड्रट्), टित्, so ङीप् by 4.1.15. Gender comes from Liṅgānuśāsana 11
        // through the affix. 6.1.68 drops सुँ after any ङी (नदी), so no separate formation is recorded.
        for ((stem, affix) in listOf("नदी" to "ङीप्", "देवी" to "ङीप्", "कुमारी" to "ङीप्", "गौरी" to "ङीष्", "स्त्री" to "ङीप्")) {
            put(stem, PratipadikaEntry(stem, emptySet(), lingaPratyaya = affix))
        }
        // भुज is named in Liṅgānuśāsana 43 (…स्तनभुजकण्ठ…अभिधानानि): words for the arm are masculine. The
        // geometric side (भुजः of a triangle) is the same word, so it keeps that gender.
        put("भुज", PratipadikaEntry("भुज", emptySet(), lingaSemanticClasses = setOf(LingaSemanticClass.BHUJA_ABHIDHANA)))
        // शर is named there too (…खड्गशर…) and an arrow is masculine; 169 has the same word as a neuter.
        put("शर", PratipadikaEntry("शर", setOf(Linga.PUMS, Linga.NAPUMSAKA)))
        // लम्ब "perpendicular": √लबिँ (अवस्रंसने, इदित्, so नुम् by 7.1.58) + अच् by 3.1.134 (पचादि, "what hangs
        // down"). Liṅgānuśāsana 37 घाजन्तश्च gives अच्-derivatives the masculine, as for विजय.
        put("लम्ब", PratipadikaEntry("लम्ब", emptySet(), lingaPratyaya = "अच्"))
        // बाल, a boy, is masculine (Amarakośa, manuṣyavarga: बालस्तु स्यान्माणवकः); without its gender the rule for stems in ल would make it neuter.
        // भक्त, devoted, is masculine of a person and neuter of food (भक्तमन्धोऽन्नम्).
        for (stem in listOf("बाल", "भक्त")) put(stem, PratipadikaEntry(stem, setOf(Linga.PUMS, Linga.NAPUMSAKA)))
        // आदि: आङ् + √दा + कि by 3.3.92 (उपसर्गे घोः किः); दा is घु by 1.1.20. Liṅgānuśāsana 41 क्यन्तो घुः.
        put("आदि", PratipadikaEntry("आदि", emptySet(), lingaPratyaya = "कि",
            lingaSemanticClasses = setOf(LingaSemanticClass.GHU_ROOT)))
        // स्वरत्व: स्वर + त्व by 5.1.119 (तस्य भावस्त्वतलौ). Liṅgānuśāsana 121 त्वष्यञौ तद्धितौ gives the neuter.
        put("स्वरत्व", PratipadikaEntry("स्वरत्व", emptySet(), lingaPratyaya = "त्व"))
        // Independently selected prātipadika identities from the exact
        // Liṅgānuśāsana 109–117 and 158 enumerations. Gender
        // is intentionally absent here and is supplied only by the registered
        // LinganushasanaSutra. The rule objects retain the complete lists.
        // Source text:
        // https://sanskritdocuments.org/doc_z_misc_major_works/lingAnushAsanam.pdf
        // Their complete paradigms are generated; no corpus surface is entered.
        listOf(
            "ऋषि", "राशि", "ध्वनि", "रवि", "कवि", "कपि", "मुनि",
            "ध्वज", "गज",
            "हस्त", "अन्त", "दूत", "सूत", "मुहूर्त",
            "मुण्ड", "वंश", "अंश", "पुरोडाश",
            "ह्रद", "कुन्द", "शब्द",
            "पथि", "पूग",
            "कफ", "मठ", "मणि", "गन्ध", "स्कन्ध", "मृदङ्ग", "सङ्ग",
            "सारथि", "अतिथि", "कुक्षि", "पाणि", "अञ्जलि",
            "अमित्र", "छात्र", "मन्त्र", "उष्ट्र",
        ).forEach { text -> put(text, PratipadikaEntry(text, emptySet())) }
        // Exact identities in Liṅgānuśāsana 145 and 183 (बाल, hair there, is given above with both its genders). Gender is supplied by
        // those registered rules; the complete enumerations remain in that module.
        listOf("मूल", "शूल", "दण्ड", "शव").forEach { text ->
            put(text, PratipadikaEntry(text, emptySet()))
        }
        // Śabdakalpadruma's Indra entry and Amarakośa's svargavarga synonym list.
        // Admit stems, never completed visarga spellings or guessed sources.
        listOf("इन्द्र", "शक्र").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS)))
        }
        // Names of sounds (pratyāhāras, letters, तपर vowels) are built from varṇas by the derivation
        // module's PratyaharaNamePratipadikas, never typed here as characters.
        // Saṃjñās defined by their own sūtras, with the gender those sūtras show:
        // लोप 1.1.60 अदर्शनं लोपः; ह्रस्व, दीर्घ, प्लुत 1.2.27 (qualifying masculine अच्);
        // अनुनासिक 1.1.8; उदात्त, अनुदात्त, स्वरित 1.2.29–31; संयोग 1.1.7; धातु 1.3.1 भूवादयो धातवः;
        // प्रत्यय 3.1.1; वृद्धि 1.1.1 and उपधा 1.1.65 (feminine); पद 1.4.14 and अङ्ग 1.4.13 (neuter).
        listOf("लोप", "ह्रस्व", "दीर्घ", "प्लुत", "अनुनासिक", "उदात्त", "अनुदात्त", "स्वरित", "संयोग",
            "धातु", "प्रत्यय").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS), categories = setOf(NominalCategory.TECHNICAL_SAMJNA)))
        }
        put("वृद्धि", PratipadikaEntry("वृद्धि", setOf(Linga.STRI), categories = setOf(NominalCategory.TECHNICAL_SAMJNA)))
        put("उपधा", PratipadikaEntry("उपधा", setOf(Linga.STRI), categories = setOf(NominalCategory.TECHNICAL_SAMJNA),
            stemFormation = NominalStemFormation.AP))
        listOf("पद", "अङ्ग").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.NAPUMSAKA), categories = setOf(NominalCategory.TECHNICAL_SAMJNA)))
        }
        // Sarvādi pronouns; lexical gender is independent of their derived
        // ka/ya/sa and feminine forms (7.2.102/103, then genuine ṭāp formation).
        listOf("किम्", "यद्", "तद्", "एतद्", "इदम्").forEach { text ->
            put(text, PratipadikaEntry(text, Linga.entries.toSet(),
                nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
                nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.REFERENCE)))
        }
        // Ordinal adjective stems retain gender independently of numeric identity.
        // Directional/relative adjectives can also stand substantively.
        listOf("पूर्व", "उत्तर").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS, Linga.NAPUMSAKA),
                nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
                nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.REFERENCE)))
        }
        listOf("प्रथम", "द्वितीय", "तृतीय").forEach { text ->
            put(text, PratipadikaEntry(text, setOf(Linga.PUMS, Linga.NAPUMSAKA),
                nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
                nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.ORDINAL)))
        }
        listOf("प्रथमा" to "प्रथम", "द्वितीया" to "द्वितीय", "तृतीया" to "तृतीय").forEach { (text, base) ->
            put(text, PratipadikaEntry(text, setOf(Linga.STRI),
                stemFormation = NominalStemFormation.AP, upadesha = base,
                nominalUse = dev.panini.analysis.NominalUse.ENTITY_OR_MODIFIER,
                nominalMeanings = setOf(dev.panini.analysis.NominalMeaning.ORDINAL)))
        }
    }

    override fun findPratipadika(text: String): PratipadikaEntry? = entries[text.trim()]

    /** Declared lexical evidence, not inferred stems or generated surface aliases. */
    fun declaredPratipadikas(): List<PratipadikaEntry> = entries.values.toList()
}

interface DhatuLexicon {
    fun findDhatu(text: String): Dhatu?
}

interface VyakaranamLexicon :
    PratipadikaLexicon,
    DhatuLexicon

class InMemoryVyakaranamLexicon(
    pratipadikas: Collection<PratipadikaEntry>,
    dhatus: Collection<Dhatu>,
) : VyakaranamLexicon {

    private val pratipadikaByText =
        pratipadikas.associateBy { normalize(it.text) }

    private val dhatuByForm =
        buildMap {
            dhatus.forEach { dhatu ->
                put(normalize(dhatu.upadesha), dhatu)
                put(normalize(dhatu.sourceSurface), dhatu)
                put(normalize(dhatu.derivationalSurface), dhatu)
            }
        }

    override fun findPratipadika(text: String): PratipadikaEntry? =
        pratipadikaByText[normalize(text)]

    override fun findDhatu(text: String): Dhatu? =
        dhatuByForm[normalize(text)]

    private fun normalize(text: String): String =
        text.trim()
}
