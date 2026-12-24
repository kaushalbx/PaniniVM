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
        is SanskritValue.Rational -> value.numerator to value.denominator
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
        if (n.abs() >= bound || d >= bound) return null
        return SanskritValue.Rational(n, d, words(n, d))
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
    fun words(numerator: BigInteger, denominator: BigInteger): String {
        if (numerator.signum() < 0) return NEGATIVE_PREFIX + words(-numerator, denominator)
        val whole = numerator / denominator
        val rest = numerator % denominator
        val part = when {
            rest == BigInteger.ONE && denominator == BigInteger.TWO -> "अर्धम्"
            rest == BigInteger.ONE && denominator == BigInteger.valueOf(4) -> "पादः"
            else -> ordinal(denominator)?.let { stem ->
                when (val counted = rest.toLong()) { 1L -> "${stem}ः भागः"; 2L -> "${count(counted)} ${stem}ौ भागौ"; else -> "${count(counted)} ${stem}ाः भागाः" }
            } ?: "अंशाः ${renderSankhyaResult(rest) ?: rest} हरः ${renderSankhyaResult(denominator) ?: denominator}"
        }
        return if (whole.signum() == 0) part else "${renderSankhyaResult(whole) ?: whole} $part च"
    }

    private val ordinals = java.util.concurrent.ConcurrentHashMap<Long, String>()

    /** The ordinal that names the part, agreeing with भाग: तृतीयः भागः. A हर above ten is said as अंशाः … हरः …. */
    private fun ordinal(whole: BigInteger): String? = whole.takeIf { it.bitLength() < 32 }?.toLong()?.takeIf { it in 2L..10L }?.let { denominator -> ordinals[denominator] ?: run {
        renderSankhyaResult(1L) // sets the renderer
        SankhyaResultRenderer.defaultRenderer.ordinal(denominator)?.also { ordinals[denominator] = it }
    } }

    /** The count of parts, masculine with भाग. */
    private fun count(value: Long): String = SankhyaResultRenderer.defaultRenderer.masculine(value) ?: renderSankhyaResult(value) ?: value.toString()
}
