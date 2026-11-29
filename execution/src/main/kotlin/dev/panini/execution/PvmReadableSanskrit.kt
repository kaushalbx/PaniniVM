package dev.panini.execution

import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption

/** Explicit generator for readable Sanskrit companions to segmented `.pvm` sources. */
object PvmReadableSanskrit {
    fun renderFile(
        source: File,
        target: File = source.resolveSibling(source.nameWithoutExtension + ".txt"),
        /** Receives the stems whose gender had no source and fell back to masculine (PvmUktiSadhaka.unsourcedGenders). */
        reportUnsourced: (Set<String>) -> Unit = {},
    ): File {
        require(source.isFile && source.extension == "pvm") {
            "Readable Sanskrit generation requires a .pvm source file: ${source.path}"
        }
        val renderer = PvmUktiSadhaka()
        val rendered = renderer.sadhayaScript(source.readText()).trimEnd()
        reportUnsourced(renderer.unsourcedGenders)
        target.parentFile?.mkdirs()
        val temporary = File.createTempFile(".${target.name}.", ".tmp", target.parentFile)
        try {
            temporary.writeText("$rendered\n")
            Files.move(
                temporary.toPath(),
                target.toPath(),
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE,
            )
        } finally {
            temporary.delete()
        }
        return target
    }

    fun renderPath(path: File, reportUnsourced: (File, Set<String>) -> Unit = { _, _ -> }): List<File> = when {
        path.isFile -> listOf(renderFile(path) { reportUnsourced(path, it) })
        path.isDirectory -> path.walkTopDown()
            .filter { it.isFile && it.extension == "pvm" }
            .sortedBy(File::getPath)
            .map { source -> renderFile(source) { reportUnsourced(source, it) } }
            .toList()
        else -> error("PVM source path does not exist: ${path.path}")
    }

    private fun File.resolveSibling(name: String): File = File(parentFile, name)
}
