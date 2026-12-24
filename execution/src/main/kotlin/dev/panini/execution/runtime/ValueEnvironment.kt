package dev.panini.execution

import dev.panini.shiksha.Samjna

/** One authoritative map for values carried through planning and execution. */
data class ValueEnvironment(
    val values: Map<String, SanskritValue> = emptyMap(),
    val constraints: Map<String, SemanticValueConstraint> = emptyMap(),
) {
    fun with(name: String, value: SanskritValue): ValueEnvironment =
        mergedWith(ValueEnvironment(mapOf(name to value)))

    fun without(names: Set<String>): ValueEnvironment = if (names.isEmpty()) this else copy(values = when (val held = values) {
        is ValueOverlay -> held.without(names)
        is LiveValueView -> held.without(names)
        else -> held - names
    })

    fun mergedWith(other: ValueEnvironment): ValueEnvironment =
        ValueEnvironment(
            if (values is LiveValueMap || other.values is LiveValueMap)
                ValueOverlay(values, other.values) else values + other.values,
            constraints + other.constraints,
        )

    /** The names held, those of an outer layer possibly more than once. */
    fun names(): Sequence<String> = (values as? ValueOverlay)?.names() ?: values.keys.asSequence()

    /** These values as they are now: a lexical slot changed later does not change them. */
    fun frozen(): ValueEnvironment = (values as? ValueOverlay)?.let { copy(values = it.frozen()) }
        ?: (values as? LiveValueView)?.let { copy(values = it.toMap()) } ?: this

    fun displayValues(): Map<String, String> = values.mapValues { it.value.toDisplayText() }

    fun samjnas(): Map<String, Set<Samjna>> = values.mapValues { it.value.samjnas }

    companion object {
        internal fun live(values: Map<String, SanskritValue>): ValueEnvironment =
            ValueEnvironment(LiveValueView(values))

        fun from(
            displayValues: Map<String, String>,
            samjnas: Map<String, Set<Samjna>> = emptyMap(),
            typedValues: Map<String, SanskritValue> = emptyMap(),
        ): ValueEnvironment = ValueEnvironment(
            displayValues.mapValues { (name, value) ->
                SanskritValue.of(value, samjnas[name].orEmpty())
            } + typedValues,
        )
    }
}

/** Facts known during planning without fabricating a runtime payload. */
data class SemanticValueConstraint(
    val valueType: OperationValueType? = null,
    val samjnas: Set<Samjna> = emptySet(),
)

/** Preserve live lexical slots while allowing inner bindings to shadow them. */
private interface LiveValueMap : Map<String, SanskritValue>

/** The results of past turns by their ids, looked up without copying them: a long run has thousands. Past results do not change. */
internal class PastValues private constructor(private val parts: List<Map<String, SanskritValue?>>) :
    AbstractMap<String, SanskritValue>(), LiveValueMap {
    override fun get(key: String): SanskritValue? = parts.asReversed().firstNotNullOfOrNull { it[key] }
    override fun containsKey(key: String): Boolean = get(key) != null
    override fun isEmpty(): Boolean = parts.all { part -> part.values.all { it == null } }
    /** Whether [key] is a past id, even of an action that gave no value. */
    fun holds(key: String): Boolean = parts.any { key in it }
    override val entries: Set<Map.Entry<String, SanskritValue>> get() = buildMap<String, SanskritValue> {
        parts.forEach { part -> part.forEach { (key, value) -> if (value != null) put(key, value) } }
    }.entries

    companion object {
        /** [index] is always the same for one kind of list (see [PersistentChunkedList.indexes]). */
        fun <T> of(past: List<T>, index: (List<T>) -> Map<String, SanskritValue?>): PastValues =
            PastValues(if (past is PersistentChunkedList<T>) past.indexes(index) else listOf(index(past)))
    }
}
private class LiveValueView(private val source: Map<String, SanskritValue>, private val hidden: Set<String> = emptySet()) :
    AbstractMap<String, SanskritValue>(), LiveValueMap {
    /** The names of a scope are fixed when it is made. */
    val names: Set<String> by lazy(LazyThreadSafetyMode.PUBLICATION) { source.keys - hidden }
    override fun get(key: String): SanskritValue? = if (key in hidden) null else source[key]
    override fun containsKey(key: String): Boolean = key !in hidden && source.containsKey(key)
    override val entries: Set<Map.Entry<String, SanskritValue>> get() = if (hidden.isEmpty()) source.entries else
        source.entries.filterTo(linkedSetOf()) { it.key !in hidden }
    fun without(names: Set<String>) = LiveValueView(source, hidden + names)
}
private class ValueOverlay private constructor(layers: List<Map<String, SanskritValue>>) :
    AbstractMap<String, SanskritValue>(), LiveValueMap {
    constructor(outer: Map<String, SanskritValue>, inner: Map<String, SanskritValue>) : this(
        (if (outer is ValueOverlay) outer.layers else listOf(outer)) + (if (inner is ValueOverlay) inner.layers else listOf(inner)))

    // A procedure that calls itself hides its caller's inputs under its own: a layer hidden whole is not kept.
    private val layers: List<Map<String, SanskritValue>> = (layers.lastOrNull() as? LiveValueView)?.let { last ->
        layers.dropLast(1).filterNot { it is LiveValueView && last.names.containsAll(it.names) } + last } ?: layers
    fun without(names: Set<String>) = ValueOverlay(layers.map { layer -> when (layer) {
        is LiveValueView -> if (names.any { it in layer.names }) layer.without(names) else layer
        else -> if (names.any(layer::containsKey)) layer - names else layer
    } })
    fun names(): Sequence<String> = layers.asSequence().flatMap { if (it is LiveValueView) it.names else it.keys }
    /** The past stays as it is; the layers between are copied, those side by side as one. */
    fun frozen(): Map<String, SanskritValue> {
        val held = mutableListOf<Map<String, SanskritValue>>()
        layers.forEach { layer ->
            if (layer is PastValues) held += layer
            else if (held.lastOrNull().let { it == null || it is PastValues }) held += LinkedHashMap(layer)
            else (held.last() as LinkedHashMap).putAll(layer)
        }
        return if (held.none { it is PastValues }) held.singleOrNull().orEmpty() else ValueOverlay(held)
    }
    override fun containsKey(key: String): Boolean = layers.any { it.containsKey(key) }
    override fun get(key: String): SanskritValue? = layers.asReversed().firstNotNullOfOrNull { it[key] }
    override val entries: Set<Map.Entry<String, SanskritValue>> get() = buildMap {
        layers.forEach { putAll(it) }
    }.entries
}
