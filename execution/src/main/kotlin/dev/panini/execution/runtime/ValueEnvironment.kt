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
private class LiveValueView(private val source: Map<String, SanskritValue>, private val hidden: Set<String> = emptySet()) :
    AbstractMap<String, SanskritValue>(), LiveValueMap {
    /** The names of a scope are fixed when it is made. */
    val names: Set<String> by lazy(LazyThreadSafetyMode.PUBLICATION) { source.keys - hidden }
    override fun get(key: String): SanskritValue? = if (key in hidden) null else source[key]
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
    override fun get(key: String): SanskritValue? = layers.asReversed().firstNotNullOfOrNull { it[key] }
    override val entries: Set<Map.Entry<String, SanskritValue>> get() = buildMap {
        layers.forEach { putAll(it) }
    }.entries
}
