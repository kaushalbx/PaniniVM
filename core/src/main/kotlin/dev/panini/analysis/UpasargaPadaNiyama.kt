package dev.panini.analysis

import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.core.Upasarga.*

/**
 * Aṣṭādhyāyī 1.3.17–1.3.85: an upasarga immediately before certain roots fixes their pada.
 *
 * @property required true when the sūtra is unconditional. Sūtras conditioned on a meaning or on intransitive
 * use (1.3.20 अनास्यविहरणे, 1.3.24 अनूर्ध्वकर्मणि, 1.3.85 विभाषाऽकर्मकात्) cannot be checked from the program, so
 * they only add [pada] to what the root already allows.
 */
data class UpasargaPadaNiyama(
    val sutra: String,
    val text: String,
    val upasargas: Set<Upasarga>,
    val dhatuUpadeshas: Set<String>,
    val pada: PadaType,
    val required: Boolean,
)

object UpasargaPadaNiyamas {
    private val A = PadaType.ATMANEPADA
    private val P = PadaType.PARASMAIPADA

    val all: List<UpasargaPadaNiyama> = listOf(
        UpasargaPadaNiyama("1.3.17", "नेर्विशः", setOf(NI), setOf("विशँ"), A, true),
        UpasargaPadaNiyama("1.3.18", "परिव्यवेभ्यः क्रियः", setOf(PARI, VI, AVA), setOf("डुक्रीञ्"), A, true),
        UpasargaPadaNiyama("1.3.19", "विपराभ्यां जेः", setOf(VI, PARA), setOf("जि"), A, true),
        UpasargaPadaNiyama("1.3.20", "आङो दोऽनास्यविहरणे", setOf(ANG), setOf("डुदाञ्"), A, false),
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(ANU, PARI, ANG), setOf("क्रीडृँ"), A, true),
        // सम् + क्रीड् is ātmanepada only outside the sense of a sound (vārttika समोऽकूजने).
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(SAM), setOf("क्रीडृँ"), A, false),
        UpasargaPadaNiyama("1.3.22", "समवप्रविभ्यः स्थः", setOf(SAM, AVA, PRA, VI), setOf("ष्ठा"), A, true),
        UpasargaPadaNiyama("1.3.24", "उदोऽनूर्ध्वकर्मणि", setOf(UD), setOf("ष्ठा"), A, false),
        UpasargaPadaNiyama("1.3.25", "उपान्मन्त्रकरणे", setOf(UPA), setOf("ष्ठा"), A, false),
        UpasargaPadaNiyama("1.3.30", "निसमुपविभ्यो ह्वः", setOf(NI, SAM, UPA, VI), setOf("ह्वेञ्"), A, true),
        UpasargaPadaNiyama("1.3.79", "अनुपराभ्यां कृञः", setOf(ANU, PARA), setOf("डुकृञ्"), P, true),
        UpasargaPadaNiyama("1.3.80", "अभिप्रत्यतिभ्यः क्षिपः", setOf(ABHI, PRATI, ATI), setOf("क्षिपँ"), P, true),
        UpasargaPadaNiyama("1.3.81", "प्राद्वहः", setOf(PRA), setOf("वहँ"), P, true),
        UpasargaPadaNiyama("1.3.82", "परेर्मृषः", setOf(PARI), setOf("मृषँ"), P, true),
        UpasargaPadaNiyama("1.3.83", "व्याङ्परिभ्यो रमः", setOf(VI, ANG, PARI), setOf("रमँ", "रमुँ"), P, true),
        // 1.3.84 उपाच्च makes उप + रम् parasmaipada; 1.3.85 विभाषाऽकर्मकात् makes it optional when intransitive.
        UpasargaPadaNiyama("1.3.84", "उपाच्च", setOf(UPA), setOf("रमँ", "रमुँ"), P, false),
    )

    /** The niyama for the upasarga immediately before the root, if any. */
    fun find(upasargas: List<Upasarga?>, dhatuUpadesha: String): UpasargaPadaNiyama? {
        val nearest = upasargas.lastOrNull() ?: return null
        return all.firstOrNull { nearest in it.upasargas && dhatuUpadesha in it.dhatuUpadeshas }
    }
}
