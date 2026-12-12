package dev.panini.execution

/**
 * What a form that visits members (प्रत्येकम्, कश्चित्, एकैकः, यद् … तद्, तदुत्तर) reads from [value]: the members of a list
 * or a group, or the keys of a kośa in the order they were placed. Null when it holds no members.
 */
fun membersOf(value: SanskritValue?): SanskritValue.Suchi? = when (value) {
    is SanskritValue.Suchi -> value.copy(items = value.items.toList())
    is SanskritValue.Gana -> SanskritValue.Suchi(value.elements.toList())
    is SanskritValue.Rupa -> Kosha.keys(value)
    // एकस्मात् दशपर्यन्तम्: a range holds each number from its lower to its upper bound.
    is SanskritValue.Range -> if (value.maximum.value - value.minimum.value > 1_000_000) null else
        SanskritValue.Suchi((value.minimum.value..value.maximum.value).map { SanskritValue.Sankhya(it, renderSankhyaResult(it) ?: it.toString()) })
    else -> null
}

/**
 * यथासङ्ख्यमनुदेशः समानाम् (1.3.10): the [part]th of the [count] parts [value] is taken apart into, the members of a list or a
 * group or the values of a record. Only equal numbers correspond, so [value] must have exactly [count].
 */
fun correspondingPart(value: SanskritValue?, part: Int, count: Int): SanskritValue {
    val parts = if (value is SanskritValue.Rupa) value.fields.values.toList()
        else membersOf(value)?.items ?: throw PersistentListOperationException(CollectionDiagnostics.notACollection())
    if (parts.size != count) throw PersistentListOperationException(CollectionDiagnostics.unequal(parts.size, count))
    return parts[part - 1]
}
