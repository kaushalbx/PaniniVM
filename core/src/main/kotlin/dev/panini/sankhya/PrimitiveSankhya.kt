package dev.panini.sankhya

import dev.panini.shiksha.Varna
import dev.panini.shiksha.toVarnas

/** The numerals that are given, not derived: the units, दशन्, the tens (5.1.59) and the names of the powers of ten. */
enum class PrimitiveSankhya(
    val value: Long,
    val pratipadika: String,
    val inflectionClass: SankhyaInflectionClass = SankhyaInflectionClass.SPECIAL,
) {
    SHUNYA(0L, "शून्य"),

    EKA(1L, "एक"),
    DVI(2L, "द्वि"),
    TRI(3L, "त्रि"),
    CHATUR(4L, "चतुर्"),
    PANCHAN(5L, "पञ्चन्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),
    SHASH(6L, "षष्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),
    SAPTAN(7L, "सप्तन्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),
    ASHTAN(8L, "अष्टन्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),
    NAVAN(9L, "नवन्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),

    DASHAN(10L, "दशन्", inflectionClass = SankhyaInflectionClass.COUNT_FIVE_TO_NINETEEN),

    VIMSHATI(20L, "विंशति", inflectionClass = SankhyaInflectionClass.FEMININE_I),
    TRIMSHAT(30L, "त्रिंशत्", inflectionClass = SankhyaInflectionClass.FEMININE_T),
    CHATVARIMSHAT(40L, "चत्वारिंशत्", inflectionClass = SankhyaInflectionClass.FEMININE_T),
    PANCHASHAT(50L, "पञ्चाशत्", inflectionClass = SankhyaInflectionClass.FEMININE_T),
    SHASHTI(60L, "षष्टि", inflectionClass = SankhyaInflectionClass.FEMININE_I),
    SAPTATI(70L, "सप्तति", inflectionClass = SankhyaInflectionClass.FEMININE_I),
    ASHITI(80L, "अशीति", inflectionClass = SankhyaInflectionClass.FEMININE_I),
    NAVATI(90L, "नवति", inflectionClass = SankhyaInflectionClass.FEMININE_I),

    SHATA(100L, "शत", inflectionClass = SankhyaInflectionClass.NEUTER_A),
    SAHASRA(1_000L, "सहस्र", inflectionClass = SankhyaInflectionClass.NEUTER_A),
    AYUTA(10_000L, "अयुत", inflectionClass = SankhyaInflectionClass.NEUTER_A),
    LAKSHA(100_000L, "लक्ष", inflectionClass = SankhyaInflectionClass.NEUTER_A),
    PRAYUTA(1_000_000L, "प्रयुत", inflectionClass = SankhyaInflectionClass.NEUTER_A),
    KOTI(10_000_000L, "कोटि", inflectionClass = SankhyaInflectionClass.FEMININE_I);

    companion object {
        private val byValue = entries.associateBy(PrimitiveSankhya::value)
        private val byPratipadika = entries.associateBy(PrimitiveSankhya::pratipadika)
        /** A numeral may be written without the न् that 8.2.7 drops (पञ्च), and षष् as षट्. */
        private val annotatedPratipadikas = (entries.flatMap { sankhya ->
            setOf(sankhya.pratipadika, sankhya.pratipadika.removeSuffix("न्")).map { it to sankhya }
        } + ("षट्" to SHASH)).toMap()

        fun fromValue(value: Long): PrimitiveSankhya? = byValue[value]

        fun fromPratipadika(text: String): PrimitiveSankhya? = byPratipadika[text]

        /** Resolves only an explicitly annotated numeral prātipadika, never a surface subanta. */
        fun fromAnnotatedPratipadika(text: String): PrimitiveSankhya? = annotatedPratipadikas[text]
    }

    /** Parsed once at the lexical boundary, never from a changing term surface. */
    val pratipadikaVarnas: List<Varna> by lazy(LazyThreadSafetyMode.PUBLICATION) { pratipadika.toVarnas() }
}

enum class SankhyaInflectionClass {
    SPECIAL, COUNT_FIVE_TO_NINETEEN, FEMININE_I, FEMININE_T, NEUTER_A;

    /** Nominal quantities keep their lexical gender rather than referent gender. */
    val intrinsicLinga: dev.panini.core.Linga?
        get() = when (this) {
            FEMININE_I, FEMININE_T -> dev.panini.core.Linga.STRI
            NEUTER_A -> dev.panini.core.Linga.NAPUMSAKA
            else -> null
        }
}
