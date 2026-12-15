package dev.panini.execution

import dev.panini.shiksha.Samjna
import dev.panini.core.SupAffix

/**
 * An executable argument. Leaves remain Sanskrit strings; composition is
 * represented structurally so an action need not parse punctuation.
 */
sealed interface ExecutionExpression {
    data class Pada(
        val prakriti: String,
        val samjnas: Set<Samjna> = emptySet(),
        val value: SanskritValue? = null,
        val memberSelection: CollectionMemberSelection? = null,
    ) : ExecutionExpression {
        init {
            require(prakriti.isNotBlank()) { "An execution prakriti cannot be blank." }
        }
    }

    companion object {
        fun sankhya(value: Long, prakriti: String): Pada = Pada(
            prakriti = prakriti,
            samjnas = setOf(Samjna.SANKHYA, Samjna.SHABDA),
            value = SanskritValue.Sankhya(value, prakriti),
        )
    }

    data class Coordination(val members: List<ExecutionExpression>) : ExecutionExpression {
        init {
            require(members.isNotEmpty()) { "A coordination requires at least one member." }
        }

        constructor(vararg members: ExecutionExpression) : this(members.toList())
    }

    data class Reference(val name: String) : ExecutionExpression {
        init {
            require(name.isNotBlank()) { "An execution reference requires a name." }
        }
    }

    /**
     * उत्तरेषु न्यूनतमः (5.3.55 अतिशायने तमबिष्ठनौ, 2.3.41 यतश्च निर्धारणम्): the one member of [group]
     * that exceeds all others in [predicate]'s order. An empty group has no such member.
     * With [key] the members are kośas compared by their value under it: मूल्येन अधिकतमः, greatest in price.
     */
    data class Superlative(
        val group: ExecutionExpression,
        val predicate: CopularPredicate,
        val key: String? = null,
    ) : ExecutionExpression {
        init {
            require(predicate != CopularPredicate.EQUAL) { "A superlative selects by न्यून or अधिक order." }
        }
    }

    /**
     * A resolved value retaining its source-written sup slot and, for named operands,
     * its referent. Literal text is never evidence of reference identity.
     */
    data class TypedOperand(
        val value: SanskritValue,
        val sup: SupAffix,
        val referenceName: String? = null,
    ) : ExecutionExpression {
        init {
            require(referenceName == null || referenceName.isNotBlank()) {
                "A typed operand referent cannot be blank."
            }
        }
    }
}

/** Meaning of a morphologically licensed member noun, not a reserved variable name. */
enum class CollectionMemberSelection { NUMBERS, FINAL, ORDINAL }

/** A literal name suitable for a local result binding. */
fun ExecutionExpression.bindingName(): String? = when (this) {
    is ExecutionExpression.Pada -> prakriti.trim().takeIf { it.isNotEmpty() }
    is ExecutionExpression.Reference -> name
    is ExecutionExpression.TypedOperand -> referenceName
    is ExecutionExpression.Coordination -> null
    is ExecutionExpression.Superlative -> null
}
