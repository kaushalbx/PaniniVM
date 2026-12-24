package dev.panini.execution

/** Exact scalar ordering; null denotes a nonnumber or an undefined fraction. */
fun compareNumericValues(left: SanskritValue, right: SanskritValue): Int? {
    val (ln, ld) = defined(left) ?: return null
    val (rn, rd) = defined(right) ?: return null
    return (ln * rd).compareTo(rn * ld) * ld.signum() * rd.signum()
}

private fun defined(value: SanskritValue) = Fractions.parts(value)?.takeIf { it.second.signum() != 0 }

fun interface SankhyaResultRenderer {
    fun render(value: Long): String?

    /** The word of a number past the range of Long; null when this renderer has none. */
    fun render(value: java.math.BigInteger): String? = null

    /** The ordinal stem of a number (तृतीय); null when this renderer has none. */
    fun ordinal(value: Long): String? = null

    /** The number counting something masculine (त्रयः); null when this renderer has none. */
    fun masculine(value: Long): String? = null

    companion object {
        var defaultRenderer: SankhyaResultRenderer = SankhyaResultRenderer { null }
    }
}

/**
 * A negative quantity is ऋण, debt, as Brahmagupta names it beside धन (Brāhmasphuṭasiddhānta 18): it is shown
 * as ऋण- before the word for its magnitude (ऋण-त्रीणि), the same compound a program writes (ऋण-त्रि + जस्).
 */
fun renderSankhyaResult(value: Long): String? =
    if (value < 0L && value != Long.MIN_VALUE) renderDefaultSankhyaResult(-value)?.let { NEGATIVE_PREFIX + it } else if (value < 0L) null else renderDefaultSankhyaResult(value)

fun renderSankhyaResult(value: java.math.BigInteger): String? {
    renderSankhyaResult(1L)
    return SankhyaResultRenderer.defaultRenderer.render(value.abs())?.let { if (value.signum() < 0) NEGATIVE_PREFIX + it else it }
}

/** The written prefix of a negative quantity, in source and in output. */
const val NEGATIVE_PREFIX: String = "ऋण-"

/** Number words already derived: a loop names the same few numbers in every round. The word of a number never changes. */
private const val HELD_WORDS = 4096
private val words = java.util.concurrent.ConcurrentHashMap<Long, String>()

private fun renderDefaultSankhyaResult(value: Long): String? {
    if (value < 0L) return null
    val renderer = SankhyaResultRenderer.defaultRenderer
    if (renderer !== wordsBy) { words.clear(); wordsBy = renderer }
    return words[value] ?: deriveSankhyaResult(value)?.also {
        if (words.size >= HELD_WORDS) words.clear()
        if (SankhyaResultRenderer.defaultRenderer === wordsBy) words[value] = it
    }
}

/** The renderer that gave [words]; another one may name numbers otherwise. */
@Volatile private var wordsBy: SankhyaResultRenderer? = null

private fun deriveSankhyaResult(value: Long): String? {
    val result = SankhyaResultRenderer.defaultRenderer.render(value)
    if (result != null) return result

    return try {
        val clazz = Class.forName("dev.panini.sankhya.SankhyaCountingFormRenderer")
        val initMethod = clazz.getMethod("init")
        initMethod.invoke(null)
        SankhyaResultRenderer.defaultRenderer.render(value)
    } catch (_: Throwable) {
        null
    }
}

fun ExecutionContext.renderSankhyaResult(value: Long): String? =
    if (value < 0L) (if (value == Long.MIN_VALUE) null else renderSankhyaResult(-value)?.let { NEGATIVE_PREFIX + it })
    else sankhyaRenderer.render(value) ?: renderDefaultSankhyaResult(value)

fun ExecutionContext.resolveSankhyaValues(expression: ExecutionExpression): List<Long>? {
    val values = resolveValues(expression)
    if (values.any { it !is SanskritValue.Sankhya }) return null
    return values.map { (it as SanskritValue.Sankhya).value }
}

/** Numeric members retain declared collection type and are not recursively flattened. */
fun numericCollectionMembers(value: SanskritValue): List<Long>? {
    val items = when (value) {
        is SanskritValue.Range -> return (value.minimum.value..value.maximum.value).toList()
        is SanskritValue.Suchi -> {
            if (value.memberType == ListMemberType.TEXT) return null
            value.items
        }
        is SanskritValue.Gana -> value.elements
        else -> return null
    }
    if (items.any { it !is SanskritValue.Sankhya }) return null
    return items.map { (it as SanskritValue.Sankhya).value }
}

/** Sums immediate numeric members exactly; never flattens nested collections. */
fun sumNumericCollection(value: SanskritValue, render: (Long) -> String?): SanskritValue? {
    val items = when (value) {
        is SanskritValue.Range -> membersOf(value)?.items ?: return null
        is SanskritValue.Suchi -> if (value.memberType == ListMemberType.TEXT) return null else value.items
        is SanskritValue.Gana -> value.elements
        else -> return null
    }
    if (items.any { !OperationValueType.NUMBER.accepts(it) }) return null
    if (items.isEmpty()) return render(0L)?.let { SanskritValue.Sankhya(0L, it) }
    var top = java.math.BigInteger.ZERO
    var bottom = java.math.BigInteger.ONE
    for (item in items) {
        val (n, d) = Fractions.parts(item) ?: return null
        top = top * d + n * bottom
        bottom *= d
        val gcd = top.gcd(bottom)
        if (gcd.signum() != 0) { top /= gcd; bottom /= gcd }
    }
    if (bottom.signum() < 0) { top = -top; bottom = -bottom }
    if (bottom == java.math.BigInteger.ONE && top.bitLength() <= 63) return top.toLong().let { small -> render(small)?.let { SanskritValue.Sankhya(small, it) } }
    return Fractions.of(top, bottom)
}

fun numericOverflow(operation: DhatuOperation): ExecutionResult.Failure = ExecutionResult.Failure(
    ExecutionError.INVALID_VALUE,
    "सङ्ख्या अतिमहती। (The number is too large.)",
    listOf("Selected operation ${operation.name}."),
)
