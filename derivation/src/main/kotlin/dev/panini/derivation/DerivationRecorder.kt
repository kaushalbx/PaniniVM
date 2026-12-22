package dev.panini.derivation

/**
 * Collects every derivation run on this thread while [recording] is active, in the order the engines ran them. A
 * derivation certificate uses it to show the sūtras behind a word without changing how any engine is called.
 */
object DerivationRecorder {
    private val active = ThreadLocal<MutableList<DerivationResult>?>()

    fun <T> recording(body: () -> T): Pair<T, List<DerivationResult>> {
        val outer = active.get()
        val collected = mutableListOf<DerivationResult>()
        active.set(collected)
        try {
            return body() to collected.toList()
        } finally {
            active.set(outer)
            outer?.addAll(collected)
        }
    }

    internal val isRecording: Boolean get() = active.get() != null

    internal fun record(result: DerivationResult) {
        active.get()?.add(result)
    }
}
