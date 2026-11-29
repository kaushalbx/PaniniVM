package dev.panini.execution

/** Lexical predicate identity is grammatical metadata, not a mutable runtime value. */
enum class CopularPredicate {
    EQUAL, LESS_THAN, GREATER_THAN,
    /** पदस्य आदिः रामः अस्ति, पदस्य अन्तः अयनम् अस्ति: the subject begins or ends the genitive word. */
    BEGINS, ENDS;

    companion object {
        fun from(expression: ExecutionExpression?): CopularPredicate? =
            when ((expression as? ExecutionExpression.Pada)?.prakriti) {
                "सम" -> EQUAL
                "न्यून" -> LESS_THAN
                "अधिक" -> GREATER_THAN
                "आदि" -> BEGINS
                "अन्त" -> ENDS
                else -> null
            }
    }
}
