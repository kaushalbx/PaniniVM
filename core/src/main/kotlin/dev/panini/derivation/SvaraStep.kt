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
    /** A finite verb after a word that is not one (8.1.28), and a vocative after a word (8.1.19). */
    TIN_AFTER_ATIN, AMANTRITA_AFTER_PADA,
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
)

/** What the speaker means by a compound or by one of its members, where 6.2 makes the accent depend on it. Never read from the form. */
enum class SamasaSense {
    VARNA, PRAMANA, DAYADYA, PRATIBANDHI, APADESHA, SADRSHYA, GANTAVYA_PANYA, HITA,
    PRITI, SVA, AISHVARYA, BHUTAPURVA, SAMIPYA, KALA, PRAKRTI_VIKARA, KTANTA,
    NISHTHANTA_PURVA, HINA, KARMANI, HIRANYA_PARIMANA, SHILPI, PRASHAMSA, YUKTA, ANGA,
    BHAKTA_TADARTHA, UPAMANA, NINI, NIVASANTAH, UDICYA_NAGARA, GUNA_KARTSNYA, VAYAS, MISHRA,
    NAPUMSAKA, PRACAM_DESHA, SAMJNA, KSHEPA, LAKSHANA, AUPAMYA, AVASTHA, GARHA,
    /** The members name gods (6.2.141). */
    DEVATA,
    PUM_PURVA, ACARYADI, VANA, SANDHI_SAMAYA, RSHI, SVANGA, DIKSHABDA, AVAYAVA,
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
        val upasargas = setOf("प्र", "परा", "अप", "सम्", "अनु", "अव", "निस्", "निर्", "दुस्", "दुर्", "वि", "आ", "नि", "अधि", "अपि", "अति", "सु", "उद्", "अभि", "प्रति", "परि", "उप")
    }
}

/** The vowel that carries the word's udātta or independent svarita, with the rest left to 6.1.158. */
fun DerivationState.placeSvara(vowelIndex: Int, sutra: String, accent: AccentType = AccentType.UDATTA): DerivationState =
    copy(svaraAssignments = listOf(SvaraAssignment(vowelIndex, accent, SvaraAssignmentSource.Sutra(sutra))))

/** The vowels that one sūtra makes udātta together (युगपत्): कर्त॒वै, इन्द्रा॒वरु॑णौ. */
fun DerivationState.placeSvaras(vowels: List<Int>, sutra: String): DerivationState =
    copy(svaraAssignments = vowels.distinct().sorted().map { SvaraAssignment(it, AccentType.UDATTA, SvaraAssignmentSource.Sutra(sutra)) })
