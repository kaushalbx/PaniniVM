package dev.panini.actions.collection

import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.Kosha
import dev.panini.execution.SanskritValue

/**
 * The instrumental of a collection operation as a key the members hold (वस्तूनि वर्णेन विभज, "divide the things
 * by colour"): grouping, partition and ordering read it alike. A registered operation or procedure of that name
 * is preferred, as 1.4.42 साधकतमं करणम् names the means; only when there is none is the name read as a key.
 */
internal object MemberKey {
    sealed interface Reading {
        data class Values(val values: List<SanskritValue>) : Reading
        data class Lacking(val failure: ExecutionResult.Failure) : Reading
    }

    /** Null when the members are not kośas or records, or none holds [key]: the name is then no key of theirs. */
    fun read(members: List<SanskritValue>, key: String, what: String): Reading? {
        val records = members.map { it as? SanskritValue.Rupa ?: return null }
        val keyValue = SanskritValue.Shabda(key)
        if (records.isEmpty() || records.none { Kosha.hasKey(it, keyValue) }) return null
        records.withIndex().firstOrNull { !Kosha.hasKey(it.value, keyValue) }?.let { (index, lacking) ->
            return Reading.Lacking(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                "$what by '$key' requires every member to hold that key; member ${index + 1} " +
                    "(${lacking.toDisplayText()}) does not."))
        }
        return Reading.Values(records.map { Kosha.lookup(it, keyValue) })
    }
}
