package dev.panini.sankhya

import dev.panini.derivation.DerivationResult

/** Builds and derives a cardinal numeral prātipadika from its numeric value. */
class CardinalSankhyaDeriver(
    private val expressionBuilder: SankhyaExpressionBuilder = SankhyaExpressionBuilder(),
    private val derivationFactory: SankhyaDerivationFactory = SankhyaDerivationFactory(),
    private val derivationEngine: SankhyaDerivationEngine = SankhyaDerivationEngine(),
) {
    fun derive(value: Long): DerivationResult {
        require(value >= 0L) { "Negative numbers are not supported: $value" }
        return derivationEngine.derive(derivationFactory.create(expressionBuilder.build(value)))
    }

    fun derive(expression: SankhyaExpression): DerivationResult = derivationEngine.derive(derivationFactory.create(expression))

    private val pieces = java.util.concurrent.ConcurrentHashMap<List<String>, String>()

    /**
     * The surface [derive] gives, for a number of any length. A join touches only the two members that meet, so the compound is
     * derived in pieces that share an अधिक (त्र्यधिक, अधिकैकाधिक, अधिकशतकोटि) and put together at its धि, which no rule changes. One
     * derivation of the whole takes minutes at a thousand digits.
     */
    fun surface(expression: SankhyaExpression): String {
        val whole = derivationFactory.create(expression)
        val terms = whole.terms
        // कोटि before कोटि joins without change.
        val repeated = terms.asReversed().takeWhile { it.surface == KOTI }.size.minus(2).coerceAtLeast(0)
        val written = terms.dropLast(repeated)
        val cuts = written.indices.filter { written[it].id.endsWith("_adhika") }
        val result = StringBuilder()
        (listOf(0) + cuts).zip(cuts + written.lastIndex).forEachIndexed { index, (from, to) ->
            val members = written.subList(from, to + 1)
            val piece = pieces.getOrPut(members.map { it.surface }) {
                val ids = members.mapTo(HashSet()) { it.id }
                derivationEngine.derive(whole.copy(terms = members, samjnas = whole.samjnas.filterTo(LinkedHashSet()) { it.targetId in ids })).final.surface
            }
            if (index == 0) result.append(piece) else {
                check(result.endsWith(SHARED) && piece.startsWith("अ$SHARED")) { "A numeral does not divide at अधिक: $piece" }
                result.setLength(result.length - SHARED.length)
                result.append(piece, 1, piece.length)
            }
        }
        repeat(repeated) { result.append(KOTI) }
        return result.toString()
    }

    private companion object {
        const val SHARED = "धिक"
        const val KOTI = "कोटि"
    }

    fun deriveVariants(value: Long): List<DerivationResult> {
        require(value >= 0L) { "Negative numbers are not supported: $value" }
        return derivationEngine.deriveAll(derivationFactory.create(expressionBuilder.build(value)))
    }
}
