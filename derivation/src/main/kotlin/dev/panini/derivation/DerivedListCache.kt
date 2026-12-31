package dev.panini.derivation

import java.io.File
import java.io.RandomAccessFile
import java.nio.file.Files
import java.nio.file.StandardCopyOption

/**
 * Keeps a derived list on disk, so that a new process reads it instead of deriving it again. It is off unless the system property [PROPERTY] names a folder.
 *
 * A list is kept under a fingerprint of the engines that derive it ([EngineFingerprint]). When a sūtra, a root or anything else they can use changes, the
 * fingerprint does too and the list is derived afresh; a file that cannot be read is derived afresh as well.
 */
internal object DerivedListCache {
    const val PROPERTY = "panini.cacheDir"

    private val fingerprint: String by lazy { EngineFingerprint.of(ownClassPath(), ENGINES, OWN) + if (dev.panini.ashtadhyayi.vartika.VartikaSetting.on) "" else "-sutras-only" }

    /** What [PrefixedKrdantas] derives its lists with. It is digested itself, but not everything it names: the rest only reads the lists. */
    private val ENGINES = listOf("KrdantaEngine", "StriPratyayaEngine").map { "dev/panini/derivation/$it" } + "dev/panini/dhatupatha/DhatuPatha" +
        "dev/panini/linganushasanam/LinganushasanamEngine" + "dev/panini/linganushasanam/LingaRuleContext"
    private val OWN = listOf("", "\$Companion", "\$Source").map { "dev/panini/derivation/PrefixedKrdantas$it" }

    /** The project's own classes on the class path; tests do not change what is derived. */
    private fun ownClassPath() = System.getProperty("java.class.path").split(File.pathSeparator).map(::File)
        .filter { entry -> "test" !in entry.invariantSeparatorsPath.split('/') && "/build/" in entry.invariantSeparatorsPath }

    fun <T> lines(name: String, encode: (T) -> String, decode: (String) -> T, derive: () -> List<T>): List<T> {
        val folder = System.getProperty(PROPERTY)?.takeIf { it.isNotBlank() }?.let(::File) ?: return derive()
        return lines(folder, name, fingerprint, encode, decode, derive)
    }

    fun <T> lines(folder: File, name: String, fingerprint: String, encode: (T) -> String, decode: (String) -> T, derive: () -> List<T>): List<T> {
        folder.mkdirs()
        val file = File(folder, "$name.tsv")
        fun read(): List<T>? = runCatching {
            val lines = file.takeIf { it.isFile }?.readLines(Charsets.UTF_8) ?: return null
            // The first line has the fingerprint and the count, so a file cut short is not taken for the list.
            if (lines.firstOrNull() != "$fingerprint ${lines.size - 1}") null else lines.drop(1).map(decode)
        }.getOrNull()
        read()?.let { return it }
        // Processes started together wait for the first to finish instead of each deriving the list.
        return RandomAccessFile(File(folder, "$name.lock"), "rw").use { lock ->
            lock.channel.lock().use {
                read() ?: derive().also { list ->
                    val written = File(folder, "$name.tmp")
                    written.writeText((listOf("$fingerprint ${list.size}") + list.map(encode)).joinToString("\n"), Charsets.UTF_8)
                    Files.move(written.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING)
                }
            }
        }
    }
}
