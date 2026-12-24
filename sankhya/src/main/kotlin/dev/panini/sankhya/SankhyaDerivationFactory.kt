package dev.panini.sankhya

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermCompositionDomain
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna

class SankhyaDerivationFactory {

    fun create(expression: SankhyaExpression): DerivationState {
        val terms = createTerms(expression, "root").map {
            it.copy(compositionDomain = TermCompositionDomain.SANKHYA)
        }

        val samjnas = terms.flatMap { term ->
            buildList {
                add(SamjnaAssignment(term.id, Samjna.PRATIPADIKA))
                if (!term.id.endsWith("_adhika")) add(SamjnaAssignment(term.id, Samjna.SANKHYA))
                if (terms.size > 1) add(SamjnaAssignment(term.id, Samjna.SAMASA))
            }
        }.toSet()

        return DerivationState(
            terms = terms,
            samjnas = samjnas,
        )
    }

    private fun createTerms(
        expression: SankhyaExpression,
        path: String,
    ): List<DerivationTerm> =
        when (expression) {
            is SankhyaExpression.Primitive -> listOf(
                DerivationTerm(
                id = "sankhya_$path",
                surface = expression.sankhya.pratipadika,
                kind = TermKind.PRATIPADIKA,
                upadesha = expression.sankhya.pratipadika
                )
            )
            is SankhyaExpression.Add ->
                createTerms(expression.lower, "${path}_add_lower") +
                    createTerms(expression.higher, "${path}_add_higher")
            is SankhyaExpression.Adhika ->
                createTerms(expression.remainder, "${path}_adhika_remainder") +
                    DerivationTerm(
                        id = "sankhya_${path}_adhika",
                        surface = "अधिक",
                        kind = TermKind.PRATIPADIKA,
                        upadesha = "अधिक",
                    ) + createTerms(expression.base, "${path}_adhika_base")
            is SankhyaExpression.Multiply ->
                createTerms(expression.coefficient, "${path}_multiply_coefficient") +
                    createTerms(expression.magnitude, "${path}_multiply_magnitude")
            is SankhyaExpression.Una ->
                createTerms(expression.subtrahend, "${path}_una_subtrahend") +
                    DerivationTerm(
                        id = "sankhya_${path}_una",
                        surface = "ऊन",
                        kind = TermKind.PRATIPADIKA,
                        upadesha = "ऊन",
                    ) + createTerms(expression.base, "${path}_una_base")
            is SankhyaExpression.Purana ->
                createTerms(expression.base, "${path}_purana")
            is SankhyaExpression.Frequency ->
                createTerms(expression.count, "${path}_frequency")
            is SankhyaExpression.Distribution ->
                createTerms(expression.parts, "${path}_distribution")
            is SankhyaExpression.RationalFraction ->
                listOf(
                    DerivationTerm(
                        id = "sankhya_${path}_fraction",
                        surface = "${expression.numerator}/${expression.denominator}",
                        kind = TermKind.PRATIPADIKA,
                        upadesha = "${expression.numerator}/${expression.denominator}",
                    )
                )
            is SankhyaExpression.Square -> createTerms(expression.operand, "${path}_square")
            is SankhyaExpression.Cube -> createTerms(expression.operand, "${path}_cube")
            is SankhyaExpression.SquareRoot -> createTerms(expression.operand, "${path}_squareroot")
            is SankhyaExpression.Sin -> createTerms(expression.degrees, "${path}_sin")
            is SankhyaExpression.Cos -> createTerms(expression.degrees, "${path}_cos")
            is SankhyaExpression.Tan -> createTerms(expression.degrees, "${path}_tan")
            is SankhyaExpression.Versin -> createTerms(expression.degrees, "${path}_versin")
            is SankhyaExpression.Hypotenuse -> createTerms(expression.bhuja, "${path}_hypotenuse_bhuja") + createTerms(expression.koti, "${path}_hypotenuse_koti")
            is SankhyaExpression.CircleArea -> createTerms(expression.radius, "${path}_circle_area")
            is SankhyaExpression.CircleCircumference -> createTerms(expression.radius, "${path}_circle_circumference")
        }


}
