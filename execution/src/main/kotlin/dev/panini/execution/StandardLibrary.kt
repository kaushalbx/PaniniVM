package dev.panini.execution

import java.io.File

/**
 * Library files that ship with PVM (resources under `pvm-stdlib/`). An import whose file the project does not have is
 * looked for here: `गणित + ङसिँ मध्यमान + अम् आङ् + णीञ् + लोट् + सिप्` brings मध्यमान from the library's `ganita.pvm`.
 * A project file of the same name comes first.
 */
object StandardLibrary {
    /** The library's files, by name without the extension. */
    val names: List<String> = listOf("ganita", "suci")

    /** Shown as the path of a library file in messages and registries. */
    const val PREFIX: String = "pvm-stdlib/"

    private val extracted: File by lazy {
        java.nio.file.Files.createTempDirectory("pvm-stdlib").toFile().also { directory ->
            directory.deleteOnExit()
            names.forEach { name ->
                val text = StandardLibrary::class.java.getResource("/$PREFIX$name.pvm")?.readText() ?: return@forEach
                File(directory, "$name.pvm").apply { writeText(text); deleteOnExit() }
            }
        }
    }

    /** The library file the stem [stem] names, or null. */
    fun file(stem: String): File? = names.firstOrNull { Imports.names(stem, it) }
        ?.let { File(extracted, "$it.pvm") }?.takeIf(File::isFile)

    /** Whether [file] is one of the library's. */
    fun holds(file: File): Boolean = file.absoluteFile.parentFile?.canonicalPath == extracted.canonicalPath

    /** The library file's source text. */
    fun source(stem: String): String? = file(stem)?.readText()
}
