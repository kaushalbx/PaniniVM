package dev.panini.core

/** Canonical grammatical affix identity, independent of its current surface. */
sealed interface TypedAffix {
    val upadesha: String
    val initialSurface: String
    val itMarkers: Set<ItMarker>
    val alternateUpadeshas: Set<String> get() = emptySet()
    val pronunciationOnlyVarnaIndices: Set<Int> get() = emptySet()
}

/** Kit augments whose source vowel is pronunciation-only, not a phonological segment. */
enum class KitAugment(override val upadesha: String, override val pronunciationOnlyVarnaIndices: Set<Int>) : TypedAffix {
    YUK("युक्", setOf(1)),
    MUK("मुक्", setOf(1));
    override val initialSurface: String get() = upadesha
    override val itMarkers: Set<ItMarker> get() = emptySet()
}

/** Mit augments retain pronunciation-only material in their source upadeśa. */
enum class MitAugment(override val upadesha: String, override val pronunciationOnlyVarnaIndices: Set<Int>) : TypedAffix {
    NUM("नुम्", setOf(1));
    override val initialSurface: String get() = upadesha
    override val itMarkers: Set<ItMarker> get() = emptySet()
}

/** Taddhita source identities; recognition does not imply every derivation rule is implemented. */
enum class TaddhitaAffix(override val upadesha: String) : TypedAffix {
    AN("अण्"), INY("इञ्"), YANY("यञ्"), PHAK("फक्"), DHAK("ढक्"),
    VAT("वत्"), TASIL("तसिल्"), TRAL("त्रल्"), ATASUC("अतसुच्"), ASTATI("अस्ताति"), ASI("असि"), RIL("रिल्"), RISTATIL("रिष्टातिल्"), ENAP("एनप्"),
    MATUP("मतुप्"), VATUP("वतुप्"), TVA("त्व"), TAL("तल्"), TARAP("तरप्"), TAMAP("तमप्"),
    /** 5.3.53, 5.2.42. */
    CARAT("चरट्"), TAYAP("तयप्"),
    /** 5.4.45: ग्रामतः. */
    TASI("तसिँ"),
    /** 5.2.112, 5.2.113: रजस्वला, कृषीवल, दन्तावल. */
    VALAC("वलच्"),
    /** 5.3.11–5.3.25: इह, क्व, यदा, तर्हि, अधुना, इदानीम्, यथा, इत्थम्. */
    HA("ह"), AT("अत्"), DA("दा"), RHIL("र्हिल्"), DHUNA("धुना"), DANIM("दानीम्"), THAL("थाल्"), THAMU("थमुँ"),
    /** 5.3.26: कथा. */
    THA("था");

    override val initialSurface: String get() = upadesha
    override val itMarkers: Set<ItMarker> get() = emptySet()

    companion object {
        /** The affixes of 5.3.7–5.3.26, which 5.3.1 प्राग्दिशो विभक्तिः calls vibhakti. */
        val PRAGDISIYA: Set<TaddhitaAffix> = setOf(TASIL, TRAL, HA, AT, DA, RHIL, DHUNA, DANIM, THAL, THAMU, THA)

        fun fromUpadesha(text: String): TaddhitaAffix? = when (val normalized = text.trim()) {
            // Legacy source notation, not an additional original affix.
            "मत्" -> MATUP
            else -> entries.singleOrNull { it.upadesha == normalized }
        }
    }
}

/** Current substitute identities, not additional original taddhita affixes. */
enum class TaddhitaAdesha(override val upadesha: String) : TypedAffix {
    AYAN("आयन्"), EY("एय्"), IN("ईन्"), IY("ईय्"), IYA("इय्");

    override val initialSurface: String get() = upadesha
    override val itMarkers: Set<ItMarker> get() = emptySet()
}

/** Frequency affixes; their pronunciation-only vowels are excluded at term construction. */
enum class FrequencyAffix(
    override val upadesha: String,
    override val pronunciationOnlyVarnaIndices: Set<Int>,
) : TypedAffix {
    KRTVASUC("कृत्वसुच्", setOf(6)),
    SUC("सुच्", setOf(1));

    override val initialSurface: String get() = upadesha
    override val itMarkers: Set<ItMarker> get() = emptySet()
}

enum class SanadiAffix(
    override val upadesha: String,
    override val initialSurface: String = upadesha,
    override val itMarkers: Set<ItMarker> = emptySet(),
    override val alternateUpadeshas: Set<String> = emptySet(),
) : TypedAffix {
    /** णिङ् (3.1.30) is णिच् with a ङ् that only asks for the ātmanepada: कामयते. */
    NIC("णिच्", alternateUpadeshas = setOf("णिङ्")),
    SAN("सन्"),
    YANG("यङ्"),
    IYANG("ईयङ्"),
    AYA("आय"),
    KYAC("क्यच्"),
    KYANG("क्यङ्"),
    KYASH("क्यष्"),
    KAMYAC("काम्यच्"),
    /** The vārttika on 3.1.11: कृष्णति. Nothing of it is heard. */
    KVIP("क्विप्"),
    /** Only that of 3.1.27, which makes the roots of the कण्ड्वादि gaṇa; the यक् of the passive is no part of a root. */
    YAK("यक्");

    companion object {
        fun fromUpadesha(value: String): SanadiAffix? = value.trim().let { said -> entries.singleOrNull { it.upadesha == said || said in it.alternateUpadeshas } }
    }
}

enum class KrtAffix(
    override val upadesha: String,
    override val initialSurface: String = upadesha,
    override val itMarkers: Set<ItMarker> = emptySet(),
    override val alternateUpadeshas: Set<String> = emptySet(),
    override val pronunciationOnlyVarnaIndices: Set<Int> = emptySet(),
) : TypedAffix {
    KTA("क्त"),
    KTAVATU("क्तवतुँ"),
    KTVA("क्त्वा"),
    NAMUL("णमुल्"),
    LYAP("ल्यप्"),
    TUMUN("तुमुँन्"),
    TAVYAT("तव्यत्"),
    ANIYAR("अनीयर्", alternateUpadeshas = setOf("अनीयर")),
    YAT("यत्", alternateUpadeshas = setOf("यत")),
    NYAT("ण्यत्"),
    NVUL("ण्वुल्"),
    NVUC("ण्वुच्"),
    A("अ"),
    KTIN("क्तिन्"),
    TOSUN("तोसुन्"), KASUN("कसुन्"),
    SHATR("शतृँ", alternateUpadeshas = setOf("शतृ")),
    SHANAC("शानच्"),
    KANAC("कानच्"),
    KVASU("क्वसुँ", alternateUpadeshas = setOf("क्वसु")),
    KI("कि"),
    IK("इक्"),
    KIN("किन्"),
    U("उ"),
    UKAN("उकञ्"),
    KHAL("खल्"),
    YUC("युच्"),
    SHANAN("शानन्"),
    CANASH("चानश्"),
    TRN("तृन्"),
    INI("इनि"),
    NINI("णिनिँ", alternateUpadeshas = setOf("णिनि")),
    TRC("तृच्"),
    GHAN("घञ्"),
    AP("अप्"),
    LYUT("ल्युट्"),
    NANG("नङ्"),
    NAN("नन्"),
    /** Of these too nothing is left (6.1.67): स्पृश्, भाज्, अद्. */
    KVIN("क्विन्", pronunciationOnlyVarnaIndices = setOf(2)),
    NVI("ण्वि", pronunciationOnlyVarnaIndices = setOf(2)),
    VIT("विट्", pronunciationOnlyVarnaIndices = setOf(1)),
    VIC("विच्", pronunciationOnlyVarnaIndices = setOf(1)),
    NVIN("ण्विन्", pronunciationOnlyVarnaIndices = setOf(2)),
    KVIP("क्विप्", pronunciationOnlyVarnaIndices = setOf(2));

    companion object {
        fun fromUpadesha(value: String): KrtAffix? = when (val normalized = value.trim()) {
            "अन" -> LYUT
            else -> entries.singleOrNull { it.upadesha == normalized || normalized in it.alternateUpadeshas }
        }
    }
}
