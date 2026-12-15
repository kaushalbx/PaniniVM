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

/**
 * What a यद् clause tests for one [member] of [source]: a kośa is visited by its keys but each is tested by the value
 * placed under it (मूल्यकोशे यः षड्भ्यः अधिकः: the key whose value is more than six); any other member is tested as itself.
 */
fun testedMember(source: SanskritValue?, member: SanskritValue): SanskritValue =
    (source as? SanskritValue.Rupa)?.let { Kosha.of(it) }?.let { Kosha.lookup(it, member) } ?: member

/** यस्य मूल्यं …: the value [member] holds under [key]; a member without it is the error of a missing key. */
fun valueUnderKey(member: SanskritValue, key: String): SanskritValue =
    Kosha.lookup(Kosha.of(member) ?: SanskritValue.Rupa(Kosha.NAME, emptyMap()), SanskritValue.Shabda(key))

/**
 * एकस्मात् दशपर्यन्तम्: a range in any role of a list operation (its object, or the source a member is taken from) (counting, sorting, dividing, taking a member, …) is
 * read as the numbers it holds, as the forms that visit members already read it ([membersOf]). Other actions keep
 * the range itself, so printing or storing it still says एकतः दशपर्यन्तम्, and input and random choice still use it as
 * their bounds.
 */
fun ExecutionContext.withRangeAsMembers(operation: DhatuOperation): ExecutionContext {
    if (!operation.action.javaClass.name.startsWith("dev.panini.actions.collection.")) return this
    var changed = false
    val read = bindings.mapValues { (_, expression) ->
        val range = resolveValues(expression).singleOrNull() as? SanskritValue.Range ?: return@mapValues expression
        val members = membersOf(range) ?: return@mapValues expression
        changed = true
        ExecutionExpression.Pada(range.toDisplayText(), members.samjnas, members)
    }
    return if (changed) copy(bindings = read) else this
}

/** [withRangeAsMembers] for callers outside this package. */
fun withRangeAsMembersOf(context: ExecutionContext, operation: DhatuOperation): ExecutionContext = context.withRangeAsMembers(operation)
