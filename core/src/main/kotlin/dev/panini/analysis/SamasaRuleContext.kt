package dev.panini.analysis

import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.KrtAffix
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toVarnas

/**
 * A single member (pada) of a compound, carrying its base stem, upadesha, vibhakti, and saṃjñās.
 *
 * @param upadesha  Canonical base form of the stem (e.g. "राज", "पुरुष", "उप").
 * @param vibhakti  The grammatical case this pada carries in the laukika vigraha.
 * @param samjnas   Saṃjñās assigned to this pada (e.g. PRATIPADIKA, AVYAYA, UPASARGA).
 */
data class SamasaPada(
    val upadesha: String,
    val vibhakti: Vibhakti = Vibhakti.PRATHAMA,
    val samjnas: Set<Samjna> = emptySet(),
    val linga: Linga? = null,
    val vacana: Vacana? = null,
    /** Explicit masculine counterpart used by puṃvadbhāva rules; never guessed lexically. */
    val masculineCounterpart: String? = null,
    val morphologicalFeatures: Set<SamasaMorphologicalFeature> = emptySet(),
    /** Affix that actually produced this member; never inferred from its final spelling. */
    val krtAffix: KrtAffix? = null,
    /** The affixes licensed together by the prescription establishing this member as upapada. */
    val upapadaAffixPrescription: UpapadaAffixPrescription? = null,
    /** Base explicitly qualified by nañ; not inferred from an initial अ/अन or surface spelling. */
    val nanjBase: SamasaPada? = null,
    /** Declared formation of this member (आप् for a टाप्-formed head), never read from its spelling. */
    val stemFormation: dev.panini.derivation.NominalStemFormation = dev.panini.derivation.NominalStemFormation.UNSPECIFIED,
) {
    val varnas: List<Varna> by lazy(LazyThreadSafetyMode.PUBLICATION) { upadesha.toVarnas() }
}

data class UpapadaAffixPrescription(val sutra: String, val affixes: Set<KrtAffix>) {
    init {
        require(sutra.isNotBlank()) { "An upapada affix prescription requires its source sūtra." }
        require(affixes.isNotEmpty()) { "An upapada affix prescription must license at least one affix." }
    }
}

/** Phonological lexical domain of 8.2.72, kept outside the sūtra implementation. */
object PadaFinalDIdentity {
    private val vas = "वस्".toVarnas()
    private val lexicalMembers = setOf("स्रंस्", "ध्वंस्", "अनडुह्").mapTo(mutableSetOf()) { it.toVarnas() }

    fun contains(varnas: List<Varna>): Boolean =
        varnas in lexicalMembers || (varnas.size >= vas.size && varnas.takeLast(vas.size) == vas)
}

enum class SamasaMorphologicalFeature {
    /** The member is a feminine in ष्यङ् (4.1.78): कारीषगन्ध्या. */
    SHYANG,
    FEMININE_UUNG,
    ORDINAL,
    PRIYADI,
    K_UPADHA,
    VRDDHI_CAUSING_TADDHITA,
    COLOR_OR_MODIFICATION_TADDHITA,
    BODY_PART_I_ENDING,
    JATI,
    FEMININE_NGI,
    FEMININE_AAP,
    NADI,
    UGIT_DERIVED,
    MONOSYLLABIC,
    KHIT_DERIVED,
    KRIT_DERIVED,
    TRC_AKA_DERIVED,
    PRONOUN,
    INDECLINABLE,
    KVI_DERIVED,
    GHAN_DERIVED,
    KAP_DERIVED,
    KOTARADI,
    KIMSULAKADI,
    SAMPRASARANA_FINAL,
    TADDHITA_LUK,
    IYAS_ENDING,
    /** The member means a quality (2.2.7, 2.2.11). */
    QUALITY,
}

/** Semantic facts supplied by the vigraha, rather than guessed from its words. */
enum class SamasaSemanticRelation {
    /** Ṛṇa in 2.1.43: a debt or prescribed obligation, not merely a payable object. */
    DEBT_OR_OBLIGATION,
    SAMARTHYA,
    CASE_RELATION,
    QUALIFIER_QUALIFIED,
    EXTERNAL_REFERENT,
    COORDINATION,
    COLLECTIVE,
    INDECLINABLE_RELATION,
    UPAPADA_RELATION,
    NUMERAL_GROUP,
    /** The derivation belongs to the Vedic/chandas register. */
    VEDIC_REGISTER,
    /** A numeral denotes the external referent, not merely a lexical numeral. */
    NUMERICAL_REFERENT,
    /** The vigraha expresses praise or honour. */
    PRAISE,
    /** The vigraha uses a member in censure/reproach (kṣepa). */
    CENSURE,
    /** The vigraha expresses a measure or spatial dimension. */
    MEASURE_DIMENSION,
    /** 5.4.84: an altar twice or thrice the size of the corresponding original altar. */
    ALTAR_RELATIVE_DIMENSION,
    /** The members are related through teaching or study (vidyā-sambandha). */
    STUDY_RELATION,
    /** The members are related by descent or blood (yoni-sambandha). */
    BLOOD_RELATION,
    /** The coordinated members are names of deities. */
    DEVATA_COORDINATION,
    /** The members are enemies by nature (2.4.9): अहिनकुलम्. */
    PERPETUAL_ENMITY,
    /** The compound is used as a proper name (saṃjñā). */
    PROPER_NAME,
    /** Saha denotes extension through the end of a text. */
    TEXT_COMPLETION,
    /** Saha denotes excess or addition. */
    EXCESS,
    /** Saha accompanies an indirectly apprehended second object. */
    INDIRECT_SECOND,
    /** The uttarapada denotes time. */
    TIME_REFERENCE,
    /** The uttarapada denotes something that is to be filled with water. */
    WATER_FILLED,
    /** The compound is a benedictive expression. */
    BENEDICTION,
    /** The relevant referent is explicitly non-animate. */
    NON_ANIMATE_REFERENT,
    /** The members share a Vedic course or observance. */
    COMMON_VEDIC_OBSERVANCE,
    /** The expression denotes a locality or spatial destination. */
    LOCALITY,
    /** The uttarapada denotes a species (jāti). */
    SPECIES,
    /** Ku has the attenuative sense of īṣat, “slightly”. */
    SLIGHT_DEGREE,
    /** Selects the explicitly attributed opinion of Galava in 6.3.61. */
    GALAVA_OPINION,
    /** The compound denotes an ownership/identification mark. */
    OWNERSHIP_MARK,
    /** The resulting proper name is specifically that of a ṛṣi. */
    RISHI_NAME,
    NOT_LITERAL_EYE,
    COUNTRY_PERSON,
    BODY_PART,
    WOODEN_OBJECT,
    RECIPROCAL_ACTION,
    HUNTER_ASSOCIATION,
    SMALL_QUANTITY,
    AGE_STAGE,
    ANIMAL_CONDITION,
    PRAISED_REFERENT,
    /** Explicitly requests the residual optional kap branch of 5.4.154. */
    RESIDUAL_KAP_OPTION,
    /** Applicability depends on membership in a named lexical gaṇa. */
    LEXICAL_GANA_MEMBERSHIP,
    /** Genitive relation specifies one member selected from a group. */
    NIRDHARANA,
    /** A kta expression carries the sense of worship or reverence. */
    WORSHIP,
    /** A kta expression denotes its locus rather than an ordinary possessor. */
    LOCATIVE_RELATION,
    /** The genitive member is construed as the object of a derivative. */
    OBJECT_RELATION,
    /** The genitive member is construed as the agent of a derivative. */
    AGENT_RELATION,
    /** The compound names a sport/play activity, as required by 2.2.17. */
    SPORT_OR_PLAY,
    /** The compound names the activity by which someone earns a livelihood (2.2.17). */
    LIVELIHOOD,
    /** Two Vedic schools whose appearance is restated (2.4.3): कठकालापम्. */
    CARANA_RESTATED,
    /** The members are Soma rites of the अध्वर्यु's Veda (2.4.4). */
    SOMA_RITES,
    /** The members are near one another in the course of study (2.4.5): पदकक्रमकम्. */
    NEAR_IN_STUDY,
    /** The members are rivers (2.4.7), or the second is (2.1.20). */
    RIVERS,
    /** The members are countries, not villages (2.4.7). */
    COUNTRIES,
    /** The members are small creatures (2.4.8). */
    SMALL_CREATURES,
    /** The members are craftsmen not shut out from the vessels (2.4.10). */
    CRAFTSMEN,
    /** The classes of 2.4.12. */
    TREES, DEER, GRASSES, GRAINS, CONDIMENTS, CATTLE, BIRDS,
    /** The members are opposites and not substances (2.4.13): शीतोष्णम्. */
    OPPOSITES,
    /** The things the members name are counted (2.4.15): दश दन्तोष्ठाः. */
    COUNTED_MEMBERS,
    /** They are about so many (2.4.16): उपदशं दन्तोष्ठम्. */
    NEARLY_COUNTED,
    /** Each member means many things of its kind. */
    MANY_OF_EACH,
    /** The place is among the उशीनर (2.4.20). */
    USHINARA,
    /** The first beginning of a thing is told (2.4.21). */
    FIRST_ORIGIN,
    /** What the first member means is plentiful (2.4.22). */
    ABUNDANCE,
    /** सभा is a gathering and not a hall (2.4.24). */
    GATHERING,
    /** Overstatement in praise or blame (2.1.33): काकपेया नदी. */
    OVERSTATEMENT,
    /** यावत् sets the limit (2.1.8). */
    LIMITATION,
    /** The quarter between two quarters (2.2.26). */
    BETWEEN_QUARTERS,
    /** The word is one the grammarians use as a name (6.3.7): आत्मनेपदम्. */
    GRAMMARIANS_TERM,
    /** A tax or gift of the eastern people (6.3.10). */
    EASTERN_DUE,
    /** An offering in a rite (अष्टाकपाल, vārttika on 6.3.46). */
    OBLATION,
    /** Harnessed to it (अष्टागव, vārttika on 6.3.46). */
    YOKED,
}

/**
 * The input context provided to every Samāsa Sūtra (Adhyāyas 2.1–2.2).
 * Carries all information needed for principled Pāṇinian matching
 * without surface-string heuristics.
 *
 * @param padas       Ordered list of compound members (pūrvapada first).
 * @param samasaType  The macro compound type declared by the caller.
 */
data class SamasaRuleContext(
    val padas: List<SamasaPada>,
    val samasaType: SamasaType,
    val outputLinga: Linga? = null,
    val outputVacana: Vacana? = null,
    val semanticRelations: Set<SamasaSemanticRelation> = emptySet(),
    val strictSemantics: Boolean = false,
) {
    val purvaPada: SamasaPada get() = padas.first()
    val uttaraPada: SamasaPada get() = padas.last()
    val purvaPadaVibhakti: Vibhakti get() = purvaPada.vibhakti
}
