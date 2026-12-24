package dev.panini.execution

import dev.panini.shiksha.Samjna

/** An explicit constraint on list members, independent of their rendered words. */
enum class ListMemberType {
    NUMBER, TEXT, KOSHA, LIST;

    fun accepts(value: SanskritValue): Boolean = when (this) {
        NUMBER -> OperationValueType.NUMBER.accepts(value)
        TEXT -> value is SanskritValue.Shabda
        KOSHA -> value is SanskritValue.Rupa
        LIST -> value is SanskritValue.Suchi
    }
}

/** Strongly-typed value hierarchy for the Pāṇinian execution runtime. */
sealed interface SanskritValue {
    val samjnas: Set<Samjna>
    fun toDisplayText(): String

    /** A one-based ordinal (पूरण), distinct from a cardinal count of the same magnitude. */
    data class Purana(val value: Long, val word: String) : SanskritValue {
        init { require(value > 0L) { "An ordinal position must be positive and one-based." } }
        override val samjnas: Set<Samjna> = setOf(Samjna.PURANA, Samjna.SANKHYA, Samjna.SHABDA)
        override fun toDisplayText(): String = word
    }

    data class Sankhya(
        val value: Long,
        val word: String,
    ) : SanskritValue {
        override val samjnas: Set<Samjna> = setOf(Samjna.SANKHYA, Samjna.SHABDA)
        override fun toDisplayText(): String = word
    }

    /** A whole number past the range of [Sankhya]. Arithmetic gives one only there, so a number has one form. */
    data class MahaSankhya(val value: java.math.BigInteger) : SanskritValue {
        init { require(value.bitLength() > 63) { "A number in the ordinary range is a Sankhya." } }
        override val samjnas: Set<Samjna> get() = setOf(Samjna.SANKHYA, Samjna.SHABDA)
        val word: String by lazy(LazyThreadSafetyMode.PUBLICATION) { renderSankhyaResult(value) ?: value.toString() }
        override fun toDisplayText(): String = word
    }

    /** An inclusive numeric interval carried as one semantic value. */
    data class Range(
        val minimum: Sankhya,
        val maximum: Sankhya,
    ) : SanskritValue {
        init {
            require(minimum.value <= maximum.value) { "A range must be ordered." }
        }

        override val samjnas: Set<Samjna> = setOf(Samjna.SANKHYA, Samjna.GANA, Samjna.SHABDA)
        override fun toDisplayText(): String = "${minimum.word}तः ${maximum.word}पर्यन्तम्"
    }

    data class Rational(
        val numerator: java.math.BigInteger,
        val denominator: java.math.BigInteger,
        val word: String,
    ) : SanskritValue {
        constructor(numerator: Long, denominator: Long, word: String) :
            this(java.math.BigInteger.valueOf(numerator), java.math.BigInteger.valueOf(denominator), word)
        /** Whether both parts are in the ordinary range. */
        val isSmall: Boolean get() = numerator.bitLength() <= 63 && denominator.bitLength() <= 63
        override val samjnas: Set<Samjna> = setOf(Samjna.SANKHYA, Samjna.SHABDA)
        override fun toDisplayText(): String {
            val fraction = "$numerator/$denominator"
            // A fraction said in words by Fractions.words is shown as said; any other word keeps its numeric label.
            if (denominator.signum() != 0 && word == Fractions.words(numerator, denominator)) return word
            return if (word.isBlank() || word == fraction) fraction else "$fraction ($word)"
        }
    }

    data class Shabda(
        val text: String,
        override val samjnas: Set<Samjna> = setOf(Samjna.SHABDA),
    ) : SanskritValue {
        override fun toDisplayText(): String = text
    }

    data class Gana(
        val elements: List<SanskritValue>,
    ) : SanskritValue {
        override val samjnas: Set<Samjna> = elements.flatMap { it.samjnas }.toSet() + Samjna.GANA
        override fun toDisplayText(): String = elements.joinToString(" ") { it.toDisplayText() }
    }

    data class Suchi(
        val items: List<SanskritValue>,
        val memberType: ListMemberType? = null,
    ) : SanskritValue {
        init {
            require(memberType == null || items.all(memberType::accepts)) {
                "List members must satisfy the declared $memberType type."
            }
        }
        override val samjnas: Set<Samjna> = items.flatMap { it.samjnas }.toSet() + Samjna.GANA
        override fun toDisplayText(): String = "[${items.joinToString(", ") { it.toDisplayText() }}]"
    }

    /** A named structured value whose fields remain typed across calls and pipelines. */
    data class Rupa(
        val schema: String,
        val fields: Map<String, SanskritValue>,
    ) : SanskritValue {
        override val samjnas: Set<Samjna> = fields.values.flatMap { it.samjnas }.toSet() + Samjna.SHABDA
        override fun toDisplayText(): String = if (fields.isEmpty()) schema else
            schema + "(" + fields.entries.joinToString(", ") { (name, value) -> name + ": " + value.toDisplayText() } + ")"
    }

    data class Satya(
        val boolean: Boolean,
        val surface: String? = null,
    ) : SanskritValue {
        override val samjnas: Set<Samjna> = setOf(Samjna.SATYA, Samjna.SHABDA)
        override fun toDisplayText(): String = surface ?: if (boolean) "सत्यम्" else "असत्यम्"
    }

    data object Lopa : SanskritValue {
        override val samjnas: Set<Samjna> = setOf(Samjna.LOPA, Samjna.SHABDA)
        override fun toDisplayText(): String = "लोपः"
    }

    companion object {
        fun of(text: String, samjnas: Set<Samjna> = emptySet()): SanskritValue {
            return if (text == "सत्यम्" || text == "असत्यम्") {
                Satya(text == "सत्यम्")
            } else {
                Shabda(text, if (samjnas.isEmpty()) setOf(Samjna.SHABDA) else samjnas)
            }
        }
    }
}
