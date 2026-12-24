package dev.panini.execution

import java.util.RandomAccess

/**
 * Immutable append-oriented list used for chronological discourse state.
 *
 * Appending copies at most one bounded tail chunk plus the short chunk index;
 * older snapshots continue to observe exactly their original elements.
 */
class PersistentChunkedList<out T> private constructor(
    private val chunks: List<Chunk<T>>,
    override val size: Int,
) : AbstractList<T>(), RandomAccess {

    override fun get(index: Int): T {
        checkElementIndex(index, size)
        return chunks[index / CHUNK_SIZE].items[index % CHUNK_SIZE]
    }

    fun appended(values: Collection<@UnsafeVariance T>): PersistentChunkedList<T> {
        if (values.isEmpty()) return this
        val updated = chunks.toMutableList()
        var remaining = values.toList()
        if (updated.isNotEmpty() && updated.last().items.size < CHUNK_SIZE) {
            val available = CHUNK_SIZE - updated.last().items.size
            val tail = remaining.take(available)
            updated[updated.lastIndex] = Chunk(updated.last().items + tail)
            remaining = remaining.drop(tail.size)
        }
        remaining.chunked(CHUNK_SIZE).forEach { updated.add(Chunk(it)) }
        return PersistentChunkedList(updated, size + values.size)
    }

    /**
     * What [make] gives for each chunk, in order. A chunk never changes, so its index is made once and shared by every
     * later list. A list has one kind of index: always the same [make].
     */
    fun <R : Any> indexes(make: (List<T>) -> R): List<R> = chunks.map { it.index(make) }

    private class Chunk<out T>(val items: List<T>) {
        @Volatile private var held: Any? = null
        fun <R : Any> index(make: (List<T>) -> R): R = held as R? ?: make(items).also { held = it }
    }

    companion object {
        private const val CHUNK_SIZE = 128

        fun <T> from(values: Collection<T>): PersistentChunkedList<T> =
            PersistentChunkedList(values.chunked(CHUNK_SIZE).map { Chunk(it) }, values.size)

        private fun checkElementIndex(index: Int, size: Int) {
            if (index < 0 || index >= size) {
                throw IndexOutOfBoundsException("Index $index is outside list size $size.")
            }
        }
    }
}

/** Appends without repeatedly copying an already accumulated chronological list. */
fun <T> List<T>.appendedPersistently(values: Collection<T>): List<T> = when {
    values.isEmpty() -> this
    this is PersistentChunkedList<T> -> appended(values)
    else -> PersistentChunkedList.from(this).appended(values)
}
