package dev.panini.derivation

import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/** What the accent rules ask about a root or an affix. A step may carry several marks; an apavāda is read before its utsarga. */
enum class SvaraMark {
    /** A dhātu, plain or ending in a sanādi affix (6.1.162). */
    DHATU,
    /** An affix with प् for an it, or a case ending (3.1.4). */
    PIT_OR_SUP,
    /** ल्, च्, त् or र् for an it (6.1.193, 6.1.163, 6.1.185, 6.1.217). */
    LIT, CIT, TIT, RIT,
    /** ञ् or न् for an it (6.1.197). */
    NNIT,
    /** घञ् after कर्षति or after a root that has आ (6.1.159). */
    KARSHADI_GHAN,
    /** A word of two vowels in यत् (6.1.213). */
    DVYAC_YAT,
    /** A लसार्वधातुक after तास्, an अनुदात्तेत् or ङित् root, or an अदुपदेश (6.1.186). */
    LASARVADHATUKA_ANUDATTA,
    /** A doubled stem before a vowel-initial लसार्वधातुक without इट् (6.1.189), or before one with no udātta (6.1.190). */
    ABHYASTA_AJADI, ABHYASTA_ANUDATTA,
    /** भी, ह्री, भृ, हु and the rest, doubled, before a pit (6.1.192). */
    BHYADI_PIT,
    /** णमुल् (6.1.194), and चङ् in a verb without अट् (6.1.218). */
    NAMUL, CANG,
    /** थल् with इट् (6.1.196). */
    SET_THAL,
    /** The anudātta affix before which an udātta vowel was dropped (6.1.161). */
    UDATTA_LOPA,
    /** A third or later case ending after a stem of one vowel in सु (6.1.168). */
    EKAC_VIBHAKTI,
    /** The same after a compound, not one formed by a नित्य rule, whose last member has one vowel, the accented one (6.1.169). */
    ANITYASAMASA_EKAC,
    /** A weak case ending after अञ्च् in the Veda (6.1.170), and one before which अञ्च् is only च् (6.1.222). */
    ANC_VIBHAKTI, CAU,
    /** The ending of a stem in सिच्, said without अट् (6.1.187). */
    SIJANTA,
    /** यक् after a vowel-final root whose object is spoken of as the agent (6.1.195). */
    KARTRYAK,
    /** A word in तवै (6.1.200), and one with a gati right before it (6.2.51). */
    TAVAI, GATI_TAVAI,
    /** नाम् after an antodātta stem whose vowel is short before मतुप् (6.1.177). */
    NAM,
    /** A consonant-initial ending after षट्, त्रि, चतुर् (6.1.179), and one beginning with a झल् in a word of three vowels or more (6.1.180). */
    SHAT_HALADI, SHAT_JHALADI,
    /** A taddhita with च् (6.1.164) or क् (6.1.165) for an it. */
    TADDHITA_CIT, TADDHITA_KIT,
    /** मतुप् after an antodātta stem in a short vowel, or after नुट् (6.1.176). */
    HRASVA_MATUP,
    /** जस् after तिसृ (6.1.166). */
    TISR_JAS,
    /** A weak case ending after इदम्, पद् and the rest, अप्, पुम्, रै, दिव् (6.1.171), after अष्टा (6.1.172), or a vowel-initial one after an antodātta शतृ (6.1.173). */
    UDIDAM, ASHTAN_DIRGHA, SHATR_AJADI,
    /** स्वप्, श्वस्, अन् and हिंस् before a vowel-initial ṅit लसार्वधातुक (6.1.188). */
    SVAPADI_AJADI,
    /** A vocative (6.1.198). */
    AMANTRITA,
    /** A compound (6.1.223) and the places where it keeps the accent of its first member (6.2.1, 6.2.2) or is accented at the end (6.2.172). */
    SAMASA, BAHUVRIHI, NAN_SU_BAHUVRIHI, TATPURUSHA_PRAKRTI,
    /** A gati before a kṛt word (6.2.139), before a passive क्त (6.2.49), before a त-initial nit affix (6.2.50), or before घञ्, अप् and the like (6.2.144). */
    GATI_KRT, GATI_KTA, GATI_TADI_NIT, THATHADI,
}

/**
 * One step in accenting a word: its root, an affix or a member comes in, and may move the accent to itself, since the later
 * accent is the stronger (सतिशिष्टस्वरबलीयस्त्वम्). Vowels are counted from 0 in the finished word.
 */
data class SvaraStep(
    /** What comes in (भू, तिप्, घञ्), for the trace. */
    val name: String,
    /** The first vowel of the word the step completes. */
    val start: Int,
    /** The first and last vowels of what comes in. */
    val first: Int,
    val last: Int,
    /** The vowel just before it. */
    val before: Int,
    val marks: Set<SvaraMark>,
    /** The sūtra that has itself given an udātta to [first] (3.4.103 यासुट् … उदात्तः). */
    val prescribedBy: String? = null,
    /** For a compound: its two members, which 6.2 asks about. */
    val samasa: SamasaSvara? = null,
    /** For a case form: its stem and ending. */
    val sup: SupSvara? = null,
    /** For a whole word that 6.1 names: the word and what is meant by it. */
    val shabda: ShabdaSvara? = null,
)

/** The stem and the case ending that 6.1.167–6.1.212 ask about. */
data class SupSvara(val stem: String, val vibhakti: dev.panini.core.Vibhakti, val vacana: dev.panini.core.Vacana, val firstSound: dev.panini.shiksha.Varna?,
    /** The word is Vedic; otherwise it is of ordinary speech (6.1.181 भाषायाम्). */
    val chandas: Boolean, val suffixes: Set<String> = emptySet()) {
    /** झल् among the sounds that begin a case ending: भ् and स्. */
    val jhaladi get() = firstSound in setOf(dev.panini.shiksha.Vyanjana.BHA, dev.panini.shiksha.Vyanjana.SA, dev.panini.shiksha.Vyanjana.SSA)
    val sarvanamasthana get() = vibhakti == dev.panini.core.Vibhakti.PRATHAMA || vibhakti == dev.panini.core.Vibhakti.DVITIYA && vacana != dev.panini.core.Vacana.BAHUVACANA
}

/** What is meant by a word whose accent 6.1.160–6.1.221 teach. The speaker states it. */
enum class ShabdaSense { NIVASA, KARANA, UPAMANA, SAMJNA, KARTR, CHANDAS, MANTRA,
    /** गर as a poison. */
    DUSHYA,
    /** युग as an age, or the yoke of a chariot. */
    KALA_RATHANGA }

/** A [word], the [affix] that ends it where that is known, and what is meant by it. */
data class ShabdaSvara(val word: String, val senses: Set<ShabdaSense>, val affix: String? = null) {
    val vowels get() = word.toVarnas().count { it is Svara }
    fun says(sense: ShabdaSense) = sense in senses
}

/** What the speaker means by a compound or by one of its members, where 6.2 makes the accent depend on it. Never read from the form. */
enum class SamasaSense {
    VARNA, PRAMANA, DAYADYA, PRATIBANDHI, APADESHA, SADRSHYA, GANTAVYA_PANYA, HITA,
    PRITI, SVA, AISHVARYA, BHUTAPURVA, SAMIPYA, KALA, PRAKRTI_VIKARA, KTANTA,
    NISHTHANTA_PURVA, HINA, KARMANI, HIRANYA_PARIMANA, SHILPI, PRASHAMSA, YUKTA, ANGA,
    BHAKTA_TADARTHA, UPAMANA, NINI, NIVASANTAH, UDICYA_NAGARA, GUNA_KARTSNYA, VAYAS, MISHRA,
    NAPUMSAKA, PRACAM_DESHA, SAMJNA, KSHEPA, LAKSHANA, AUPAMYA, AVASTHA, GARHA,
    /** The members name gods (6.2.141). */
    DEVATA,
    /** The first member praises the second (8.1.67). */
    PUJANA,
    PUM_PURVA, ACARYADI, VANA, SANDHI_SAMAYA, RSHI, SVANGA, DIKSHABDA, AVAYAVA,
    /** A shelter from the wind (6.2.8). */
    VATATRANA,
    /** Fresh, of शारद when it does not speak of the season (6.2.9). */
    ANARTAVA,
    /** A kind of person or thing (6.2.10, 6.2.170). */
    JATI,
    /** The second member is itself a dvigu (6.2.12, 6.2.97). */
    DVIGU_UTTARAPADA,
    /** It is thought likely (6.2.21). */
    SAMBHAVANA,
    /** The second member names a quality (6.2.24). */
    GUNAVACANA,
    /** The first member names an act (6.2.25). */
    BHAVA,
    /** A guild (6.2.28). */
    PUGA,
    /** What is left out (6.2.33). */
    VARJYAMANA,
    /** A part of the day or night (6.2.33). */
    AHORATRAVAYAVA,
    /** Kṣatriyas of the Andhakas and Vṛṣṇis, said in the plural (6.2.34). */
    ANDHAKAVRSHNI,
    /** Pupils called after their teacher (6.2.36, 6.2.69, 6.2.104). */
    ANTEVASIN,
    /** Newly come to it (6.2.56). */
    ACIROPASAMPATTI,
    /** Always (6.2.61). */
    NITYA_ARTHA,
    /** A gift due by custom (6.2.65). */
    DHARMYA,
    /** The first member names who takes it (6.2.65). */
    HARIN,
    /** A descendant (6.2.69). */
    GOTRA,
    /** The second member ends in अक (6.2.73, 6.2.74). */
    AKANTA,
    /** A livelihood (6.2.73). */
    JIVIKA,
    /** A game of the eastern country (6.2.74). */
    PRACAM_KRIDA,
    /** The second member ends in अण् (6.2.75–6.2.77). */
    ANNANTA,
    /** One appointed to a task (6.2.75). */
    NIYUKTA,
    /** A Soma sacrifice (6.2.97). */
    KRATU,
    /** The second member names a village, a country or a tale (6.2.103). */
    GRAMA_JANAPADA_AKHYANA,
    /** The second member has the vṛddhi of 7.3.10–7.3.31 (6.2.105). */
    UTTARAPADA_VRDDHI,
    /** In the Veda (6.2.119, 6.2.120, 6.2.164). */
    CHANDASI,
    /** The first member is a genitive and names no living thing (6.2.134, 6.2.135). */
    APRANI_SHASHTHI,
    /** The name was given as a blessing (6.2.148). */
    ASHIS,
    /** Done by one in that state (6.2.149). */
    ITTHAMBHUTA,
    /** The second member ends in अन and names the act or its object (6.2.150). */
    ANA_BHAVAKARMAN,
    /** The second member ends in मन् or क्तिन् (6.2.151). */
    MAN_KTIN,
    /** नञ् denies the quality (6.2.155, 6.2.156). */
    GUNAPRATISHEDHA,
    /** The second member has a taddhita of 5.1.99, 5.1.63, 5.1.5 or 5.1.101 (6.2.155). */
    SAMPADYARHAHITALAM,
    /** The second member has the taddhita य or यत्, not in the sense "for that" (6.2.156). */
    YAYAT_ATADARTHA,
    /** The second member ends in अच् or क (6.2.157, 6.2.158). */
    ACKANTA,
    /** One who cannot (6.2.157). */
    ASHAKTI,
    /** Abuse (6.2.158, 6.2.159). */
    AKROSHA,
    /** The second member ends in a kṛtya affix, उक or इष्णुच् (6.2.160). */
    KRTYOKESHNUC,
    /** The second member ends in तृन् (6.2.161). */
    TRNNANTA,
    /** It counts the times of an act (6.2.162). */
    KRIYAGANANA,
    /** The first member names what lies between (6.2.166). */
    VYAVAYIN,
    /** The first member names a cloth (6.2.170). */
    ACCHADANA,
    /** The compound ends in कप् (6.2.173, 6.2.174). */
    KAP,
    /** Always of that one form (6.2.177). */
    DHRUVA,
    /** Something that lies on both sides (6.2.182). */
    ABHITOBHAVIN,
    /** Something that stands above (6.2.188). */
    UPARISTHA,
    /** The second member is not the chief one (6.2.189). */
    APRADHANA,
    /** Mentioned afterwards (6.2.190). */
    ANVADISHTA,
    /** Gone beyond it (6.2.191). */
    ATIKRANTA,
    /** Hidden away (6.2.192). */
    NIDHANA,
    /** The root of the second member means a sound by itself (6.2.80). */
    SHABDARTHA,
}

/** The two members of a compound as 6.2 sees them, with the places of their vowels in the finished word. */
data class SamasaSvara(
    val first: String,
    val second: String,
    val type: dev.panini.core.SamasaType,
    /** The last vowel of the first member and the first vowel of the second; sandhi may have made them one (गुडोदकम्). */
    val purvanta: Int,
    val uttaradi: Int,
    /** What the first member is: TULYARTHA, TRTIYA, SAPTAMI, UPAMANA, AVYAYA, DVITIYA, KRTYA or CATURTHI. */
    val purvapada: String? = null,
    val senses: Set<SamasaSense> = emptySet(),
    /** Where the members' own accents stand in the finished word, for the compounds that keep both (6.2.140, 6.2.141). */
    val firstAccents: List<Int> = emptyList(),
    val secondAccents: List<Int> = emptyList(),
) {
    private fun vowels(text: String) = text.toVarnas().count { it is Svara }
    val firstVowels get() = vowels(first)
    val secondVowels get() = vowels(second)
    val firstEndsLong get() = first.toVarnas().last() in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.E, Svara.AI, Svara.O, Svara.AU)
    val firstEndsInIk get() = first.toVarnas().last() in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L)
    val secondEndsInIk get() = second.toVarnas().last() in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L)
    val firstIsNumber get() = dev.panini.sankhya.PrimitiveSankhya.fromPratipadika(first) != null ||
        dev.panini.sankhya.ShatNumeralIdentity.contains(first.toVarnas())
    val karmadharaya get() = type == dev.panini.core.SamasaType.KARMADHARAYA
    val dvigu get() = type == dev.panini.core.SamasaType.DVIGU
    val tatpurusha get() = karmadharaya || dvigu || type in setOf(dev.panini.core.SamasaType.TATPURUSA, dev.panini.core.SamasaType.UPAPADA_TATPURUSA,
        dev.panini.core.SamasaType.ALUK_TATPURUSA, dev.panini.core.SamasaType.MAYURAVYAMSAKADI)
    val bahuvrihi get() = type == dev.panini.core.SamasaType.BAHUVRIHI
    val avyayibhava get() = type == dev.panini.core.SamasaType.AVYAYIBHAVA
    val dvandva get() = type == dev.panini.core.SamasaType.DVANDVA

    companion object {
        val dikshabdas = setOf("पूर्व", "अपर", "दक्षिण", "उत्तर", "अधर", "पर", "अवर")
        val upasargas = setOf("प्र", "परा", "अप", "सम्", "अनु", "अव", "निस्", "निर्", "दुस्", "दुर्", "वि", "आ", "नि", "अधि", "अपि", "अति", "सु", "उद्", "अभि", "प्रति", "परि", "उप")
    }
}

/** The vowel that carries the word's udātta or independent svarita, with the rest left to 6.1.158. */
fun DerivationState.placeSvara(vowelIndex: Int, sutra: String, accent: AccentType = AccentType.UDATTA): DerivationState =
    copy(svaraAssignments = listOf(SvaraAssignment(vowelIndex, accent, SvaraAssignmentSource.Sutra(sutra))))

/** The vowels that one sūtra makes udātta together (युगपत्): कर्त॒वै, इन्द्रा॒वरु॑णौ. */
fun DerivationState.placeSvaras(vowels: List<Int>, sutra: String): DerivationState =
    copy(svaraAssignments = vowels.distinct().sorted().map { SvaraAssignment(it, AccentType.UDATTA, SvaraAssignmentSource.Sutra(sutra)) })
