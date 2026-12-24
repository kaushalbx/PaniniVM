package dev.panini.sankhya

/**
 * One-word compound cardinals (एकादशन्, त्रयोदशन्, पञ्चविंशति), recognized so that they can be rewritten.
 *
 * PVM writes compound numbers segmented (`एक + दशन्`, `पञ्चन् + विंशति`); the numeral engine then derives
 * the compound itself. A one-word stem is identified only when [SankhyaGenerator.pratipadika] derives exactly that
 * prātipadika for some n, with its final member in the form a primitive numeral is written in
 * (दश → दशन्, षोडश → षोडशन्). Nothing is matched by spelling alone.
 */
object DerivedCompoundCardinal {
    /** Below eleven every cardinal is primitive; from one hundred, PVM writes अधिक constructions. */
    val range: LongRange = 11L..99L

    private val byStem: Map<String, Long> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        val generator = SankhyaGenerator()
        val expressions = SankhyaExpressionBuilder()
        buildMap {
            for (value in range) {
                val expression = expressions.build(value)
                if (expression is SankhyaExpression.Primitive) continue
                val stem = generator.pratipadika(expression)
                check(putIfAbsent(stem, value) == null) { "Two cardinals derive the same stem $stem." }
            }
        }
    }

    /** How a compound below a hundred ends: दशन्, विंशति and the other tens, less the first sound, which sandhi may change (षोडशन्, षण्णवति). */
    private val tens: List<String> by lazy { PrimitiveSankhya.entries.filter { it.value in 10L..90L }.map { it.pratipadika.drop(1) } }

    /** The value a derived one-word compound stem denotes, or null for any other spelling. */
    fun valueOf(stem: String): Long? =
        // Deriving every compound takes a second, so a word that ends in no ten is not looked up at all.
        if (tens.none { stem.length > it.length && stem.endsWith(it) }) null else byStem[stem]

    /**
     * The segmented spelling of a derived one-word compound: units before their ten, as the compound itself is
     * formed (एकादशन् → `एक + दशन्`, षोडशन् → `षष् + दशन्`, पञ्चविंशति → `पञ्चन् + विंशति`).
     */
    fun segmented(stem: String): String? {
        val value = valueOf(stem) ?: return null
        val unit = value % 10
        val ten = if (value < 20) 10L else value - unit
        if (unit == 0L) return null
        val unitStem = PrimitiveSankhya.fromValue(unit)?.pratipadika ?: return null
        val tenStem = PrimitiveSankhya.fromValue(ten)?.pratipadika ?: return null
        return "$unitStem + $tenStem"
    }
}
