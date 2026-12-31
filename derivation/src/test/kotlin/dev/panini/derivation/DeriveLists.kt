package dev.panini.derivation

/** Run by the Gradle task `deriveLists`: the lists are on disk, derived by the engine as it stands, before any test reads them. */
object DeriveLists {
    @JvmStatic fun main(args: Array<String>) {
        val start = System.nanoTime()
        val participles = PrefixedKrdantas().participles().size
        println("$participles participles ready in ${(System.nanoTime() - start) / 1_000_000_000} s")
    }
}
