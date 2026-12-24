package dev.panini.execution

import java.math.BigInteger

/**
 * भिन्न, exact fractions (Brahmagupta, Śrīdhara, Mahāvīra, Bhāskara): an अंश over a हर, kept in lowest terms. A whole
 * result is a plain number again.
 */
object Fractions {
    /** The अंश and हर of a number, or null for anything else. */
    fun parts(value: SanskritValue?): Pair<BigInteger, BigInteger>? = when (value) {
        is SanskritValue.Sankhya -> BigInteger.valueOf(value.value) to BigInteger.ONE
        is SanskritValue.MahaSankhya -> value.value to BigInteger.ONE
        is SanskritValue.Rational -> BigInteger.valueOf(value.numerator) to BigInteger.valueOf(value.denominator)
        else -> null
    }

    /** [numerator] over [denominator], reduced; null when it does not fit or the हर is zero. */
    fun of(numerator: BigInteger, denominator: BigInteger): SanskritValue? {
        if (denominator.signum() == 0) return null
        val gcd = numerator.gcd(denominator).takeIf { it.signum() != 0 } ?: BigInteger.ONE
        var n = numerator / gcd
        var d = denominator / gcd
        if (d.signum() < 0) { n = -n; d = -d }
        if (d == BigInteger.ONE) return whole(n)
        val top = runCatching { n.longValueExact() }.getOrNull() ?: return null
        val bottom = runCatching { d.longValueExact() }.getOrNull() ?: return null
        return SanskritValue.Rational(top, bottom, words(top, bottom))
    }

    /** The most digits a number may have; past them a program would sooner run out of time than of numbers. */
    const val MAX_DIGITS: Int = 1000
    private val bound = BigInteger.TEN.pow(MAX_DIGITS)

    /** A whole number of any size, or null past [MAX_DIGITS]. */
    fun whole(value: BigInteger): SanskritValue? = when {
        value.bitLength() <= 63 && value != BigInteger.valueOf(Long.MIN_VALUE) -> value.toLong().let { small ->
            renderSankhyaResult(small)?.let { SanskritValue.Sankhya(small, it) } }
        value.abs() >= bound || value.bitLength() <= 63 -> null
        else -> SanskritValue.MahaSankhya(value)
    }

    /** The whole number [value] is, or null for a fraction or another kind. */
    fun wholeOf(value: SanskritValue?): BigInteger? = when (value) {
        is SanskritValue.Sankhya -> BigInteger.valueOf(value.value)
        is SanskritValue.MahaSankhya -> value.value
        else -> null
    }

    /** The whole quotient, or with [remainder] what is left; null when either is not whole or the divisor is zero. */
    fun divide(left: SanskritValue?, right: SanskritValue?, remainder: Boolean): SanskritValue? {
        val a = wholeOf(left) ?: return null
        val b = wholeOf(right)?.takeIf { it.signum() != 0 } ?: return null
        return whole(if (remainder) a.rem(b) else a.divide(b))
    }

    /** [base] taken [exponent] times, or null when it is not whole or too large. */
    fun power(base: SanskritValue?, exponent: Long): SanskritValue? {
        val number = wholeOf(base) ?: return null
        // The size is known before the work is done.
        if (number.abs() > BigInteger.ONE && exponent * (number.bitLength() - 1).toDouble() > bound.bitLength()) return null
        return whole(when {
            number.abs() <= BigInteger.ONE -> if (number.signum() < 0 && exponent % 2 != 0L) number else if (exponent == 0L) BigInteger.ONE else number.abs()
            else -> number.pow(exponent.toInt())
        })
    }

    fun of(numerator: Long, denominator: Long): SanskritValue? = of(BigInteger.valueOf(numerator), BigInteger.valueOf(denominator))

    enum class Operation { ADD, SUBTRACT, MULTIPLY, DIVIDE }

    /** [left] and [right] combined exactly, or null when either is no number, the हर is zero or the result does not fit. */
    fun combine(operation: Operation, left: SanskritValue?, right: SanskritValue?): SanskritValue? {
        val (a, b) = parts(left) ?: return null
        val (c, d) = parts(right) ?: return null
        return when (operation) {
            Operation.ADD -> of(a * d + c * b, b * d)
            Operation.SUBTRACT -> of(a * d - c * b, b * d)
            Operation.MULTIPLY -> of(a * c, b * d)
            Operation.DIVIDE -> if (c.signum() == 0) null else of(a * d, b * c)
        }
    }

    /**
     * The fraction said in words. अर्धम् is ½ and पादः ¼; otherwise the हर names the part by its ordinal with भाग, and the अंश counts the parts in
     * agreement with it, as two words: तृतीयः भागः (⅓), त्रयः चतुर्थाः भागाः (¾). A whole number before it is joined with च: त्रीणि अर्धं च (3½).
     */
    fun words(numerator: Long, denominator: Long): String {
        if (numerator < 0) return NEGATIVE_PREFIX + words(-numerator, denominator)
        val whole = numerator / denominator
        val rest = numerator % denominator
        val part = when {
            rest == 1L && denominator == 2L -> "अर्धम्"
            rest == 1L && denominator == 4L -> "पादः"
            else -> ordinal(denominator)?.let { stem ->
                when (rest) { 1L -> "${stem}ः भागः"; 2L -> "द्वौ ${stem}ौ भागौ"; else -> "${count(rest)} ${stem}ाः भागाः" }
            } ?: "अंशाः ${renderSankhyaResult(rest) ?: rest} हरः ${renderSankhyaResult(denominator) ?: denominator}"
        }
        return if (whole == 0L) part else "${renderSankhyaResult(whole) ?: whole} $part च"
    }

    /** The ordinal that names the part, agreeing with भाग: तृतीयः भागः. */
    private fun ordinal(denominator: Long): String? = when (denominator) {
        2L -> "द्वितीय"; 3L -> "तृतीय"; 4L -> "चतुर्थ"; 5L -> "पञ्चम"; 6L -> "षष्ठ"; 7L -> "सप्तम"; 8L -> "अष्टम"; 9L -> "नवम"; 10L -> "दशम"
        else -> null
    }

    /** The count of parts, masculine with भाग. */
    private fun count(value: Long): String = when (value) {
        2L -> "द्वौ"; 3L -> "त्रयः"; 4L -> "चत्वारः"
        else -> renderSankhyaResult(value) ?: value.toString()
    }
}
