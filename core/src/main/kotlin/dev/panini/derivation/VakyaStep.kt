package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti

/** What the speaker means by a sentence, where 8.1 makes the accent or the form of a word depend on it. Never read from the words. */
enum class VakyaSense {
    /** The text is Vedic. */
    CHANDAS,
    PUJA, PRATYARAMBHA, PRASHNA, KRIYA_PRASHNA, PRATILOMYA, PARIPSA, ANUJNAISHANA, PRAHASA, KSHIYA, VINIYOGA, AVADHARANA, YATHAKAMYA,
    /** च in the sense of चेत् (8.1.30), and एक that sets one apart from another (8.1.65). */
    CED_ARTHA, VYAVASTHA,
    /** च, वा, ह, अह or एव is meant but not said (8.1.62, 8.1.63). */
    CADI_LOPA,
    /** The agent or object of the verb is wholly other than that of the लोट् before it (8.1.51). */
    KARAKA_SARVANYAT,
    /** The action itself is blamed (8.1.69), or said to be blamed or repeated by a word like गोत्र (8.1.27). */
    KRIYA_KUTSANA, KUTSANA, ABHIKSHNYA,
    /** The one called is not near (8.1.55). */
    ANANTIKA,
    /** A verb of seeing that means knowing, not looking (8.1.25). */
    ANALOCANA,
    /** The one spoken of has been spoken of already (8.1.26). */
    ANVADESHA,
}

enum class VakyaWordKind { SUBANTA, TINANTA, AMANTRITA, NIPATA, GATI, TADDHITA, AMREDITA }

/** A word of a sentence as 8.1 sees it. The speaker states what it is; [stem] is the word without its ending (यद् for येन). */
data class VakyaWord(
    val surface: String,
    val kind: VakyaWordKind = VakyaWordKind.SUBANTA,
    val stem: String = surface,
    val lakara: Lakara? = null,
    val purusha: Purusha? = null,
    val vacana: Vacana? = null,
    val vibhakti: Vibhakti? = null,
    val dhatuId: String? = null,
    /** The word begins a quarter of a verse (अपादादौ, 8.1.18). */
    val padadi: Boolean = false,
    /** A vocative that names more closely the one the vocative before it called by a general word (8.1.73, 8.1.74). */
    val visheshavacana: Boolean = false,
    /** The place of the verb a particle goes with. Unsaid, it is the next verb, or else the last one before it. */
    val withVerb: Int? = null,
    /** The word goes with the vocative right after it: परशुना in परशुना वृश्चन् (2.1.2, तन्निमित्तग्रहणम्). */
    val parangavat: Boolean = false,
)

/** The word at [at] in its sentence. [absent] holds the vocatives that count as not there (8.1.72), and [amantrita] the one being judged. */
data class VakyaStep(
    val words: List<VakyaWord>,
    val at: Int,
    val senses: Set<VakyaSense> = emptySet(),
    val absent: Set<Int> = emptySet(),
    val amantrita: Int? = null,
    /** The verb after a gati has an udātta (8.1.71). */
    val udattavat: Boolean = false,
)

/** What the speaker means by saying a word twice (8.1.4 ff.). */
enum class DvirvacanaSense {
    /** An action done over and over, and each and every thing (8.1.4). */
    NITYA, VIPSA,
    VARJANA, PADAPURANA, SAMIPYA, ASUYA, SAMMATI, KOPA, KUTSANA, BHARTSANA, ABADHA,
    /** Somewhat so (8.1.12), and the senses its vārttikas add. */
    PRAKARA, ANUPURVYA, AVADHARANA, CAPALA, ATISHAYA, KARMAVYATIHARA,
    /** A command said over and over (लुनीहि लुनीहि), and "which of the two?" of a feminine quality (कतरा कतरा). */
    KRIYASAMABHIHARA, SAMPRADHARANA,
    AKRCCHRA, YATHASVA,
    /** The senses of द्वन्द्वम् (8.1.15). */
    RAHASYA, MARYADA, VYUTKRAMANA, YAJNAPATRA, ABHIVYAKTI,
}

/** A word to be said twice: its [stem], in the masculine, and what kind of word it is. */
data class DvirvacanaStep(val stem: String, val kind: VakyaWordKind, val sense: DvirvacanaSense)
