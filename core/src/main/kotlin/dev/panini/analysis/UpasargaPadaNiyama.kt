package dev.panini.analysis

import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.core.Upasarga.*

/** What a pada niyama's sūtra makes its application depend on. */
enum class NiyamaCondition {
    /** Unconditional: the upasarga fixes the pada (1.3.17 नेर्विशः). */
    ALWAYS,

    /** A meaning the program does not state (1.3.20 अनास्यविहरणे): the pada is only added to the root's own. */
    MEANING,

    /** Only when the verb has no object (1.3.26 अकर्मकाच्च, 1.3.29); with one, the root's own pada. */
    AKARMAKA,

    /**
     * When the verb has no object, or with one in a meaning the program does not state: the object is the agent's
     * own limb (1.3.27, 1.3.28 अकर्मकस्वाङ्गकर्मकयोः), or उप + स्था praises with a mantra (1.3.25).
     * Without an object the pada is fixed; with one, the pada is only added.
     */
    AKARMAKA_OR_MEANING,

    /** Fixed with an object, optional without one (1.3.84 उपाच्च with 1.3.85 विभाषाऽकर्मकात्). */
    UNLESS_AKARMAKA,
}

/**
 * Aṣṭādhyāyī 1.3.17–1.3.85: an upasarga immediately before certain roots fixes their pada, unconditionally or
 * under the [condition] its sūtra names.
 */
data class UpasargaPadaNiyama(
    val sutra: String,
    val text: String,
    val upasargas: Set<Upasarga>,
    val dhatuUpadeshas: Set<String>,
    val pada: PadaType,
    val condition: NiyamaCondition,
) {
    val required: Boolean get() = condition == NiyamaCondition.ALWAYS

    /** Whether the condition turns on the verb having an object, which only the clause can tell. */
    val dependsOnKarman: Boolean get() = condition in setOf(
        NiyamaCondition.AKARMAKA, NiyamaCondition.AKARMAKA_OR_MEANING, NiyamaCondition.UNLESS_AKARMAKA)

    /**
     * The padas the verb may take, given the root's own [lexical] padas and whether the verb has an object
     * ([hasKarman]; null when only the word is known, so an object-conditioned niyama only adds its pada).
     */
    fun allowedPadas(lexical: Set<PadaType>, hasKarman: Boolean?): Set<PadaType> {
        val both = setOf(PadaType.ATMANEPADA, PadaType.PARASMAIPADA)
        return when (condition) {
            NiyamaCondition.ALWAYS -> setOf(pada)
            NiyamaCondition.MEANING -> lexical + pada
            NiyamaCondition.AKARMAKA -> when (hasKarman) { false -> setOf(pada); true -> lexical; null -> lexical + pada }
            NiyamaCondition.AKARMAKA_OR_MEANING -> if (hasKarman == false) setOf(pada) else lexical + pada
            NiyamaCondition.UNLESS_AKARMAKA -> when (hasKarman) { true -> setOf(pada); false -> both; null -> lexical + pada }
        }
    }
}

object UpasargaPadaNiyamas {
    private val A = PadaType.ATMANEPADA
    private val P = PadaType.PARASMAIPADA
    private val ALWAYS = NiyamaCondition.ALWAYS
    private val MEANING = NiyamaCondition.MEANING

    val all: List<UpasargaPadaNiyama> = listOf(
        UpasargaPadaNiyama("1.3.17", "नेर्विशः", setOf(NI), setOf("विशँ"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.18", "परिव्यवेभ्यः क्रियः", setOf(PARI, VI, AVA), setOf("डुक्रीञ्"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.19", "विपराभ्यां जेः", setOf(VI, PARA), setOf("जि"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.20", "आङो दोऽनास्यविहरणे", setOf(ANG), setOf("डुदाञ्"), A, MEANING),
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(ANU, PARI, ANG), setOf("क्रीडृँ"), A, ALWAYS),
        // सम् + क्रीड् is ātmanepada only outside the sense of a sound (vārttika समोऽकूजने).
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(SAM), setOf("क्रीडृँ"), A, MEANING),
        UpasargaPadaNiyama("1.3.22", "समवप्रविभ्यः स्थः", setOf(SAM, AVA, PRA, VI), setOf("ष्ठा", "स्थाञँ"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.24", "उदोऽनूर्ध्वकर्मणि", setOf(UD), setOf("ष्ठा", "स्थाञँ"), A, MEANING),
        // उप + स्था: 1.3.26 अकर्मकाच्च fixes the intransitive (भोजनकाल उपतिष्ठते); 1.3.25 उपान्मन्त्रकरणे the mantra sense.
        UpasargaPadaNiyama("1.3.25–26", "उपान्मन्त्रकरणे । अकर्मकाच्च", setOf(UPA), setOf("ष्ठा", "स्थाञँ"), A, NiyamaCondition.AKARMAKA_OR_MEANING),
        UpasargaPadaNiyama("1.3.27", "उद्विभ्यां तपः", setOf(UD, VI), setOf("तपँ"), A, NiyamaCondition.AKARMAKA_OR_MEANING),
        UpasargaPadaNiyama("1.3.28", "आङो यमहनः", setOf(ANG), setOf("यमँ", "हनँ"), A, NiyamaCondition.AKARMAKA_OR_MEANING),
        UpasargaPadaNiyama("1.3.29", "समो गम्यृच्छिभ्याम्", setOf(SAM), setOf("गमॢँ", "ऋछँ"), A, NiyamaCondition.AKARMAKA),
        UpasargaPadaNiyama("1.3.30", "निसमुपविभ्यो ह्वः", setOf(NI, SAM, UPA, VI), setOf("ह्वेञ्"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.79", "अनुपराभ्यां कृञः", setOf(ANU, PARA), setOf("डुकृञ्"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.80", "अभिप्रत्यतिभ्यः क्षिपः", setOf(ABHI, PRATI, ATI), setOf("क्षिपँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.81", "प्राद्वहः", setOf(PRA), setOf("वहँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.82", "परेर्मृषः", setOf(PARI), setOf("मृषँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.83", "व्याङ्परिभ्यो रमः", setOf(VI, ANG, PARI), setOf("रमँ", "रमुँ"), P, ALWAYS),
        // 1.3.84 उपाच्च makes उप + रम् parasmaipada; 1.3.85 विभाषाऽकर्मकात् makes it optional when intransitive.
        UpasargaPadaNiyama("1.3.84", "उपाच्च", setOf(UPA), setOf("रमँ", "रमुँ"), P, NiyamaCondition.UNLESS_AKARMAKA),
    )

    /** The niyama for the upasarga immediately before the root, if any. */
    fun find(upasargas: List<Upasarga?>, dhatuUpadesha: String): UpasargaPadaNiyama? {
        val nearest = upasargas.lastOrNull() ?: return null
        return all.firstOrNull { nearest in it.upasargas && dhatuUpadesha in it.dhatuUpadeshas }
    }
}
