package dev.panini.execution

/**
 * An immutable map to which a few entries are added at every turn. Adding copies only the recent entries; they join the
 * older ones when they have become many. Earlier maps keep exactly what they held.
 */
class GrowingMap<K, V : Any> private constructor(private val older: Map<K, V>, private val recent: Map<K, V>) : AbstractMap<K, V>() {
    override fun get(key: K): V? = recent[key] ?: older[key]
    override fun containsKey(key: K): Boolean = key in recent || key in older
    override fun isEmpty(): Boolean = recent.isEmpty() && older.isEmpty()
    override val entries: Set<Map.Entry<K, V>> get() = (older + recent).entries

    fun adding(added: Map<K, V>): GrowingMap<K, V> = when {
        added.isEmpty() -> this
        recent.size + added.size <= RECENT -> GrowingMap(older, recent + added)
        else -> GrowingMap(older + recent + added, emptyMap())
    }

    companion object {
        private const val RECENT = 256
        fun <K, V : Any> of(map: Map<K, V>): GrowingMap<K, V> = map as? GrowingMap<K, V> ?: GrowingMap(map, emptyMap())
    }
}
