package dev.panini.analysis

import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.core.Upasarga.*
import dev.panini.derivation.DerivationalEnvironment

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

    /** Only when the verb has an object (1.3.53 उदश्चरः सकर्मकात्). */
    SAKARMAKA,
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
    /** The sense the sūtra asks for, where the speaker can state it. */
    val sense: DerivationalEnvironment? = null,
    /** The sense the sūtra leaves out (अनास्यविहरणे, अनाध्याने). */
    val unless: DerivationalEnvironment? = null,
) {
    val required: Boolean get() = condition == NiyamaCondition.ALWAYS

    /** Whether the condition turns on the verb having an object, which only the clause can tell. */
    val dependsOnKarman: Boolean get() = condition in setOf(
        NiyamaCondition.AKARMAKA, NiyamaCondition.AKARMAKA_OR_MEANING, NiyamaCondition.UNLESS_AKARMAKA, NiyamaCondition.SAKARMAKA)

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
            NiyamaCondition.SAKARMAKA -> when (hasKarman) { true -> setOf(pada); false -> lexical; null -> lexical + pada }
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
        UpasargaPadaNiyama("1.3.20", "आङो दोऽनास्यविहरणे", setOf(ANG), setOf("डुदाञ्"), A, MEANING, unless = DerivationalEnvironment.ASYA_VIHARANA),
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(ANU, PARI, ANG), setOf("क्रीडृँ"), A, ALWAYS),
        // सम् + क्रीड् is ātmanepada only outside the sense of a sound (vārttika समोऽकूजने).
        UpasargaPadaNiyama("1.3.21", "क्रीडोऽनुसम्परिभ्यश्च", setOf(SAM), setOf("क्रीडृँ"), A, MEANING, unless = DerivationalEnvironment.KUJANA),
        UpasargaPadaNiyama("1.3.22", "समवप्रविभ्यः स्थः", setOf(SAM, AVA, PRA, VI), setOf("ष्ठा", "स्थाञँ"), A, ALWAYS),
        // Vārttika आङः प्रतिज्ञाने: अस्तिं सकारमात्रमातिष्ठते.
        UpasargaPadaNiyama("1.3.22", "समवप्रविभ्यः स्थः", setOf(ANG), setOf("ष्ठा", "स्थाञँ"), A, MEANING, DerivationalEnvironment.PRATIJNANA),
        UpasargaPadaNiyama("1.3.24", "उदोऽनूर्ध्वकर्मणि", setOf(UD), setOf("ष्ठा", "स्थाञँ"), A, MEANING, DerivationalEnvironment.IHA),
        // उप + स्था: 1.3.26 fixes the intransitive (भोजनकाल उपतिष्ठते); 1.3.25 is for the mantra sense.
        UpasargaPadaNiyama("1.3.25", "उपान्मन्त्रकरणे", setOf(UPA), setOf("ष्ठा", "स्थाञँ"), A, MEANING, DerivationalEnvironment.MANTRAKARANA),
        UpasargaPadaNiyama("1.3.26", "अकर्मकाच्च", setOf(UPA), setOf("ष्ठा", "स्थाञँ"), A, NiyamaCondition.AKARMAKA),
        UpasargaPadaNiyama("1.3.27", "उद्विभ्यां तपः", setOf(UD, VI), setOf("तपँ"), A, NiyamaCondition.AKARMAKA_OR_MEANING, DerivationalEnvironment.SVANGA_KARMAN),
        UpasargaPadaNiyama("1.3.28", "आङो यमहनः", setOf(ANG), setOf("यमँ", "हनँ"), A, NiyamaCondition.AKARMAKA_OR_MEANING, DerivationalEnvironment.SVANGA_KARMAN),
        // The Kāśikā reads प्रच्छि, स्वरति, अर्ति, श्रु and विदि in the sūtra; the Bhāṣya has them in its vārttika. दृशेश्च is a vārttika of its own.
        UpasargaPadaNiyama("1.3.29", "समो गम्यृच्छिभ्याम्", setOf(SAM), setOf("गमॢँ", "ऋछँ", "प्रछँ", "स्वृ", "ऋ", "श्रु", "विदँ", "दृशिँर्"), A, NiyamaCondition.AKARMAKA),
        UpasargaPadaNiyama("1.3.30", "निसमुपविभ्यो ह्वः", setOf(NI, SAM, UPA, VI), setOf("ह्वेञ्"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.31", "स्पर्धायामाङः", setOf(ANG), setOf("ह्वेञ्"), A, MEANING, DerivationalEnvironment.SPARDHA),
        UpasargaPadaNiyama("1.3.33", "अधेः प्रसहने", setOf(ADHI), setOf("डुकृञ्"), A, MEANING, DerivationalEnvironment.PRASAHANA),
        UpasargaPadaNiyama("1.3.34", "वेः शब्दकर्मणः", setOf(VI), setOf("डुकृञ्"), A, MEANING, DerivationalEnvironment.SHABDA_KARMAN),
        UpasargaPadaNiyama("1.3.35", "अकर्मकाच्च", setOf(VI), setOf("डुकृञ्"), A, NiyamaCondition.AKARMAKA),
        UpasargaPadaNiyama("1.3.39", "उपपराभ्याम्", setOf(UPA, PARA), setOf("क्रमुँ"), A, MEANING, DerivationalEnvironment.VRTTI_SARGA_TAYANA),
        UpasargaPadaNiyama("1.3.40", "आङ उद्गमने", setOf(ANG), setOf("क्रमुँ"), A, MEANING, DerivationalEnvironment.UDGAMANA),
        UpasargaPadaNiyama("1.3.41", "वेः पादविहरणे", setOf(VI), setOf("क्रमुँ"), A, MEANING, DerivationalEnvironment.PADAVIHARANA),
        UpasargaPadaNiyama("1.3.42", "प्रोपाभ्यां समर्थाभ्याम्", setOf(PRA, UPA), setOf("क्रमुँ"), A, MEANING, DerivationalEnvironment.ADIKARMAN),
        // The Kāśikā: with an upasarga only is it said of denying, अपजानीते.
        UpasargaPadaNiyama("1.3.44", "अपह्नवे ज्ञः", setOf(APA), setOf("ज्ञा"), A, MEANING, DerivationalEnvironment.APAHNAVA),
        UpasargaPadaNiyama("1.3.46", "सम्प्रतिभ्यामनाध्याने", setOf(SAM, PRATI), setOf("ज्ञा"), A, MEANING, unless = DerivationalEnvironment.ADHYANA),
        UpasargaPadaNiyama("1.3.49", "अनोरकर्मकात्", setOf(ANU), setOf("वदँ"), A, NiyamaCondition.AKARMAKA),
        // गिरति of the तुदादि; गृणाति is not used with अव.
        UpasargaPadaNiyama("1.3.51", "अवाद्ग्रः", setOf(AVA), setOf("गॄ"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.52", "समः प्रतिज्ञाने", setOf(SAM), setOf("गॄ"), A, MEANING, DerivationalEnvironment.PRATIJNANA),
        UpasargaPadaNiyama("1.3.53", "उदश्चरः सकर्मकात्", setOf(UD), setOf("चरँ"), A, NiyamaCondition.SAKARMAKA),
        UpasargaPadaNiyama("1.3.54", "समस्तृतीयायुक्तात्", setOf(SAM), setOf("चरँ"), A, MEANING, DerivationalEnvironment.TRTIYA_YOGA),
        // समा युक्तात्, though प्र stands between: दास्या संप्रयच्छते.
        UpasargaPadaNiyama("1.3.55", "दाणश्च सा चेच्चतुर्थ्यर्थे", setOf(PRA), setOf("दाण्"), A, MEANING, DerivationalEnvironment.CATURTHY_ARTHA),
        UpasargaPadaNiyama("1.3.56", "उपाद्यमः स्वकरणे", setOf(UPA), setOf("यमँ"), A, MEANING, DerivationalEnvironment.SVAKARANA),
        // Vārttika स्वराद्यन्तोपसृष्टात्: उद्युङ्क्ते, नियुङ्क्ते.
        UpasargaPadaNiyama("1.3.64", "प्रोपाभ्यां युजेरयज्ञपात्रेषु", setOf(PRA, UPA, UD, NI), setOf("युजिँर्"), A, MEANING, unless = DerivationalEnvironment.YAJNAPATRA),
        UpasargaPadaNiyama("1.3.65", "समः क्ष्णुवः", setOf(SAM), setOf("क्ष्णु"), A, ALWAYS),
        UpasargaPadaNiyama("1.3.73", "अपाद्वदः", setOf(APA), setOf("वदँ"), A, MEANING, DerivationalEnvironment.KARTR_ABHIPRAYA),
        UpasargaPadaNiyama("1.3.75", "समुदाङ्भ्यो यमोऽग्रन्थे", setOf(SAM, UD, ANG), setOf("यमँ"), A, MEANING, DerivationalEnvironment.KARTR_ABHIPRAYA, unless = DerivationalEnvironment.GRANTHA),
        UpasargaPadaNiyama("1.3.79", "अनुपराभ्यां कृञः", setOf(ANU, PARA), setOf("डुकृञ्"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.80", "अभिप्रत्यतिभ्यः क्षिपः", setOf(ABHI, PRATI, ATI), setOf("क्षिपँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.81", "प्राद्वहः", setOf(PRA), setOf("वहँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.82", "परेर्मृषः", setOf(PARI), setOf("मृषँ"), P, ALWAYS),
        UpasargaPadaNiyama("1.3.83", "व्याङ्परिभ्यो रमः", setOf(VI, ANG, PARI), setOf("रमँ", "रमुँ"), P, ALWAYS),
        // 1.3.84 उपाच्च makes उप + रम् parasmaipada; 1.3.85 विभाषाऽकर्मकात् makes it optional when intransitive.
        UpasargaPadaNiyama("1.3.84", "उपाच्च", setOf(UPA), setOf("रमँ", "रमुँ"), P, NiyamaCondition.UNLESS_AKARMAKA),
    )

    /** The niyamas for the upasarga immediately before the root: more than one where their senses differ (1.3.39 and 1.3.42 of उप + क्रम्). */
    fun of(upasargas: List<Upasarga?>, dhatuUpadesha: String): List<UpasargaPadaNiyama> {
        val nearest = upasargas.lastOrNull() ?: return emptyList()
        return all.filter { nearest in it.upasargas && dhatuUpadesha in it.dhatuUpadeshas }
    }

    /** The niyama that speaks for the upasarga: one that fixes the pada before one that only adds to it. */
    fun find(upasargas: List<Upasarga?>, dhatuUpadesha: String): UpasargaPadaNiyama? =
        of(upasargas, dhatuUpadesha).let { found -> found.firstOrNull { it.required } ?: found.firstOrNull { it.dependsOnKarman } ?: found.firstOrNull() }

    /** What all of [niyamas] together allow. */
    fun allowedPadas(niyamas: List<UpasargaPadaNiyama>, lexical: Set<PadaType>, hasKarman: Boolean?): Set<PadaType> {
        val each = niyamas.map { it.allowedPadas(lexical, hasKarman) }
        // One that fixes the pada settles it: आयच्छते without an object by 1.3.28, whatever 1.3.75 would add.
        niyamas.zip(each).firstOrNull { (niyama, allowed) -> allowed.size == 1 && allowed != lexical || niyama.required }?.let { return it.second }
        return each.fold(emptySet()) { all, one -> all + one }
    }
}
