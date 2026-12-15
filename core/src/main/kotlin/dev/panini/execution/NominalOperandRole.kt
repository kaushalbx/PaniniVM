package dev.panini.execution

/** An execution operand supplied by an established nominal relation, not a kāraka. */
enum class NominalOperandRole {
    COMPARISON_STANDARD,
    /** धा (5.3.42): into how many parts a whole is divided. */
    PARTS,
    /** शस् (5.4.43): how many members go together. */
    GROUP_SIZE,
}

/** Each named relational slot supplies exactly one semantic value. */
data class NominalOperandRequirement(
    val role: NominalOperandRole,
    val valueType: OperationValueType? = null,
)
