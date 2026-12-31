package dev.panini.ashtadhyayi

import dev.panini.core.Lakara
import dev.panini.sutra.*

/** When the act lies, as the speaker sees it. */
enum class KriyaKala {
    /** Past in general; not of this day; not of this day and unseen by the speaker. */
    BHUTA, BHUTA_ANADYATANA, BHUTA_PAROKSHA,
    VARTAMANA,
    /** To come in general; not on this day. */
    BHAVISHYAT, BHAVISHYAT_ANADYATANA;

    val past get() = this == BHUTA || this == BHUTA_ANADYATANA || this == BHUTA_PAROKSHA
    val future get() = this == BHAVISHYAT || this == BHAVISHYAT_ANADYATANA
}

/** What else the speaker means, which 3.2, 3.3 and 3.4 read when they choose a lakāra. */
enum class LakaraArtha {
    /** 3.3.161, 3.3.162, 3.3.173: a command, wish or question; a blessing. */
    VIDHI, ASHIS,
    /** 3.3.156: one act is the cause of the other. 3.3.139: the act did not or will not come about. */
    HETU_HETUMAT, KRIYATIPATTI,
    /** 3.2.114: something more is to be said. 3.2.117: a question about what is not long past. 3.2.120: an answer. */
    SAKANKSHA, PRASHNA_ASANNA, PRSHTA_PRATIVACANA,
    /** 3.3.6, 3.3.7: the wish to get; the gain that comes of what is wanted. */
    LIPSA, LIPSYAMANA_SIDDHI,
    /** 3.3.8, 3.3.9: it gives the occasion for a command; after a muhūrta. */
    LODARTHA_LAKSHANA, URDHVA_MAUHURTIKA,
    /** 3.3.131–3.3.134. */
    VARTAMANA_SAMIPYA, ASHAMSA,
    /** 3.3.135–3.3.138: without a break, or next to it in time; on the near or the far side of a limit; of time; counted in days and nights. */
    KRIYA_PRABANDHA, SAMIPYA, MARYADA_AVARA, MARYADA_PARA, KALA_VIBHAGA, AHORATRA,
    /** 3.3.142–3.3.155: blame; what one does not think possible or does not bear; wonder; telling a wish; trust in ability. */
    GARHA, ANAVAKLPTI, CITRIKARANA, KAMA_PRAVEDANA, SAMBHAVANA,
    /** 3.3.163–3.3.166: an errand, a leave or the right time; a polite charge. */
    PRAISHA, ADHISHTA,
    /** 3.3.169–3.3.172: fitness; necessity or debt; ability. */
    ARHA, AVASHYAKA, SHAKTI,
    /** 3.4.1–3.4.5: the act is told beside another; over and over or with force; several acts together. */
    DHATU_SAMBANDHA, SAMABHIHARA, SAMUCCAYA,
    /** 3.4.8: a bargain or a fear. */
    UPASAMVADA,
    /** The vārttikas on 3.2.110 and 3.2.111: one lay awake to the end of the night; an act unseen but known to all, which the speaker could have seen. */
    RATRI_SHESHA_JAGARANA, LOKA_VIJNATA,
    /** The Veda. */
    CHANDAS,
}

/** The words beside the verb that a sūtra names by what they mean. */
enum class LakaraUpapada {
    /** 3.2.112: अभिजानासि, स्मरसि, बुध्यसे. */
    ABHIJNA,
    /** 3.3.6: a case form of किम्, or कतर, कतम. */
    KIMVRTTA,
    /** 3.3.133: क्षिप्रम्, आशु, शीघ्रम्. 3.3.134: आशंसे, अवकल्पये. */
    KSHIPRA, ASHAMSA_VACANA,
    /** 3.3.146: अस्ति, भवति, विद्यते. */
    ASTYARTHA,
    /** 3.3.155: सम्भावयामि, अवकल्पयामि. */
    SAMBHAVANA_VACANA,
    /** 3.3.157, 3.3.159: a verb of wishing; one with the same doer. */
    ICCHARTHA, ICCHARTHA_SAMANAKARTRKA,
    /** 3.3.168: कालः, समयः, वेला. */
    KALA_SAMAYA,
}

/** All that the speaker states for the choice of a lakāra. [words] are the particles beside the verb: स्म, पुरा, यद्. */
data class LakaraAsk(
    val kala: KriyaKala? = null,
    val arthas: Set<LakaraArtha> = emptySet(),
    val words: Set<String> = emptySet(),
    val upapadas: Set<LakaraUpapada> = emptySet(),
    val dhatu: String? = null,
) {
    fun means(artha: LakaraArtha) = artha in arthas
    fun beside(vararg word: String) = word.any { it in words }
    fun beside(upapada: LakaraUpapada) = upapada in upapadas
    val past get() = kala?.past == true
    val future get() = kala?.future == true
    val veda get() = means(LakaraArtha.CHANDAS)
}

/** What a sūtra gives: lakāras, or kṛt affixes in their place (3.3.163 कृत्याश्च). */
data class LakaraGift(val lakaras: Set<Lakara>, val krts: Set<String> = emptySet(),
    /** 3.4.2: हि and स्व whatever the person and number; for the second person plural त and ध्वम् may stay. */
    val anyPerson: Boolean = false,
    /** 3.4.4 and 3.4.5: what verb follows. */
    val anuprayoga: Anuprayoga? = null)

enum class Anuprayoga { SAME_ROOT, COMMON_VERB }

/** Adhyāya, pāda and sūtra of a number; a vārttika has those of the sūtra it is on. */
private fun place(number: String) = number.removePrefix("vartika:").substringBefore(':').split('.').map(String::toInt)

/** A sūtra that is read when a lakāra is to be chosen. */
abstract class LakaraChoiceSutra(number: String, text: String, hindi: String, type: SutraType, vibhasha: Boolean, role: SutraRole, action: SutraAction) : Sutra<LakaraAsk, LakaraGift>(
    number = number, text = text, hindiExplanation = hindi, type = type, chapter = 3, pada = place(number)[1], optional = vibhasha,
    kramaValue = place(number).let { (a, p, n) -> a * 100000 + p * 10000 + n }, role = role, action = action, scope = SutraScope.DERIVATION)

/**
 * A sūtra of 3.2, 3.3 or 3.4 that gives a lakāra for what the speaker states. [vibhasha]: what would come without it stands beside it. Of two that match, the later
 * is heard first (1.4.2 विप्रतिषेधे परं कार्यम्) unless the other names it in [bars].
 */
abstract class LakaraSutra(
    number: String, text: String, hindi: String,
    val lakaras: Set<Lakara>,
    val krts: Set<String> = emptySet(),
    val vibhasha: Boolean = false,
    val bars: Set<String> = emptySet(),
) : LakaraChoiceSutra(number, text, hindi, if (vibhasha) SutraType.VIBHASHA else SutraType.APAVADA, vibhasha, SutraRole.Vidhi, SutraAction.PRATYAYA_SELECTION) {
    protected abstract fun applies(ask: LakaraAsk): Boolean

    override fun matches(context: LakaraAsk) = applies(context)

    override fun apply(context: LakaraAsk) = LakaraGift(lakaras, krts)
}

/** 3.2.113 and 3.3.135–3.3.138: a lakāra is kept away, and the one for the time in general stands. */
abstract class LakaraNishedhaSutra(number: String, text: String, hindi: String, val forbids: Set<Lakara>, val vibhasha: Boolean = false) :
    LakaraChoiceSutra(number, text, hindi, if (vibhasha) SutraType.VIBHASHA else SutraType.NISHEDHA, vibhasha, SutraRole.Nishedha, SutraAction.NISHEDHA) {
    protected abstract fun applies(ask: LakaraAsk): Boolean

    override fun matches(context: LakaraAsk) = applies(context)

    override fun apply(context: LakaraAsk) = LakaraGift(emptySet())
}

/** A heading: what it names is understood in the sūtras up to [limit]. */
abstract class LakaraAdhikaraSutra(number: String, text: String, hindi: String, private val limit: Int) :
    LakaraChoiceSutra(number, text, hindi, SutraType.ADHIKARA, false, SutraRole.Adhikara(limit), SutraAction.ADHIKARA) {
    fun governs(sutra: Sutra<*, *>) = sutra.kramaValue in (kramaValue + 1)..limit

    override fun apply(context: LakaraAsk) = LakaraGift(emptySet())
}
