package dev.panini.execution

/**
 * A kośa holds values under word keys, in the order the keys were first placed. The bare noun
 * कोश denotes an empty kośa, as a pratyāhāra name denotes its varṇas, so it cannot name a value.
 * It is read with the frame of indexed retrieval (कोश + ङसिँ राम + ङि मूल्य + अम् ग्रहँ) and filled
 * with the frame of indexed replacement (कोश + ङस् राम + ङि दशन् + शस् स्था + णिच्): the key stands
 * where a position stands in a list.
 */
object Kosha {
    const val NAME: String = "कोश"

    val EMPTY: SanskritValue.Rupa = SanskritValue.Rupa(NAME, emptyMap())

    /** [value] as a kośa: any record, or the unstored word कोश. */
    fun of(value: SanskritValue?): SanskritValue.Rupa? = when (value) {
        is SanskritValue.Rupa -> value
        is SanskritValue.Shabda -> EMPTY.takeIf { value.text == NAME }
        else -> null
    }

    private fun key(key: SanskritValue): String = key.toDisplayText()

    fun lookup(kosha: SanskritValue.Rupa, key: SanskritValue): SanskritValue =
        kosha.fields[key(key)] ?: throw PersistentListOperationException(CollectionDiagnostics.keyNotFound(kosha, key(key)))

    fun place(kosha: SanskritValue.Rupa, key: SanskritValue, value: SanskritValue): SanskritValue.Rupa =
        kosha.copy(fields = kosha.fields + (key(key) to value))

    /** [kosha] without [key], which it must hold. */
    fun without(kosha: SanskritValue.Rupa, key: SanskritValue): SanskritValue.Rupa {
        lookup(kosha, key)
        return kosha.copy(fields = kosha.fields - key(key))
    }

    /** The keys in the order they were first placed: what a kośa holds, as membership and iteration read it. */
    fun keys(kosha: SanskritValue.Rupa): SanskritValue.Suchi =
        SanskritValue.Suchi(kosha.fields.keys.map { SanskritValue.Shabda(it) })

    fun hasKey(kosha: SanskritValue.Rupa, key: SanskritValue): Boolean = key(key) in kosha.fields
}

/** Whether a genitive of [value] may own a key: a kośa or record, or a list or group of nothing else. */
fun hasFields(value: SanskritValue?): Boolean = value is SanskritValue.Rupa ||
    (value is SanskritValue.Suchi || value is SanskritValue.Gana) && membersOf(value)?.items.orEmpty().let { items ->
        items.isNotEmpty() && items.all { it is SanskritValue.Rupa } }

/** आम्रस्य अर्घः, what [owner] holds under [key]; वस्तूनाम् अर्घाः ([many]), what each of several holds under it. */
fun fieldOf(owner: SanskritValue, key: SanskritValue, many: Boolean): SanskritValue {
    if (owner is SanskritValue.Rupa) return Kosha.lookup(owner, key)
    val owners = membersOf(owner)?.items ?: throw PersistentListOperationException(CollectionDiagnostics.notACollection())
    if (!hasFields(owner)) throw PersistentListOperationException(CollectionDiagnostics.notACollection())
    if (!many) throw PersistentListOperationException(CollectionDiagnostics.memberNotChosen(owners.size, key.toDisplayText()))
    return SanskritValue.Suchi(owners.map { Kosha.lookup(it as SanskritValue.Rupa, key) })
}
