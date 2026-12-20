package dev.panini.derivation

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
    /** नाम् after an antodātta stem whose vowel is short before मतुप् (6.1.177). */
    NAM,
    /** A consonant-initial ending after षट्, त्रि, चतुर् (6.1.179), and one beginning with a झल् in a word of three vowels or more (6.1.180). */
    SHAT_HALADI, SHAT_JHALADI,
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
)

/** The vowel that carries the word's udātta or independent svarita, with the rest left to 6.1.158. */
fun DerivationState.placeSvara(vowelIndex: Int, sutra: String, accent: AccentType = AccentType.UDATTA): DerivationState =
    copy(svaraAssignments = listOf(SvaraAssignment(vowelIndex, accent, SvaraAssignmentSource.Sutra(sutra))))
