package dev.panini.execution

import java.io.File

/**
 * लेख: a document is a text file in the program's own folder, named by one word. दत्त-लेखं पठ reads दत्त (or दत्त.txt);
 * the name may not hold a folder, so a program reads and writes only beside itself. Both backends use this.
 */
object Documents {
    private val folder = ThreadLocal<File?>()

    /** Runs [block] with documents resolved in [directory], the folder of the program being run. */
    fun <T> within(directory: File?, block: () -> T): T {
        val previous = folder.get()
        folder.set(directory?.absoluteFile)
        try { return block() } finally { folder.set(previous) }
    }

    /** The folder [within] set on this thread, for a thread that carries on its work. */
    fun current(): File? = folder.get()

    @Volatile private var programFolder: File? = null

    /** A compiled program's main: documents are beside its source file, as when the interpreter runs that file. */
    @JvmStatic fun useProgramFolder(directory: String) { programFolder = File(directory).absoluteFile }

    private fun root(): File = folder.get() ?: programFolder ?: File(System.getProperty("user.dir")).absoluteFile

    /** The document a name denotes: the word, without the लेख member of a compound (दत्त-लेख is दत्त). */
    fun file(name: SanskritValue): File {
        val word = (name as? SanskritValue.Shabda)?.text?.removeSuffix("-लेख")?.takeIf { it.isNotBlank() }
            ?: throw HostException(HostDiagnostics.documentNameNotWord(name.toDisplayText()))
        if (word.any { it == '/' || it == '\\' || it == ':' } || word == "." || word == "..")
            throw HostException(HostDiagnostics.documentNameIsPath(word))
        val root = root()
        val exact = File(root, word)
        return if (exact.isFile) exact else File(root, "$word.txt")
    }

    /** पठ: the document's lines, in order. */
    fun read(name: SanskritValue): SanskritValue.Suchi {
        val file = file(name)
        if (!file.isFile) throw HostException(HostDiagnostics.documentNotFound(file))
        val lines = try { file.readLines(Charsets.UTF_8) } catch (failure: java.io.IOException) {
            throw HostException(HostDiagnostics.documentUnreadable(file), failure)
        }
        return SanskritValue.Suchi(lines.map { SanskritValue.Shabda(it) }, ListMemberType.TEXT)
    }

    /** लिख, or अनु + लिख with [append]: a list as one line per member, anything else as one line. Returns the document's name. */
    fun write(name: SanskritValue, content: SanskritValue, append: Boolean): SanskritValue.Shabda {
        val file = file(name)
        val lines = when (content) {
            is SanskritValue.Suchi -> content.items.map { it.toDisplayText() }
            is SanskritValue.Gana -> content.elements.map { it.toDisplayText() }
            // A kośa: one line for each key, which `कोश + क्यङ्` reads back.
            is SanskritValue.Rupa -> content.fields.map { (key, value) -> "$key: ${value.toDisplayText()}" }
            else -> listOf(content.toDisplayText())
        }
        val text = lines.joinToString("") { it + "\n" }
        try {
            if (append) file.appendText(text, Charsets.UTF_8) else file.writeText(text, Charsets.UTF_8)
        } catch (failure: java.io.IOException) { throw HostException(HostDiagnostics.documentUnwritable(file), failure) }
        return SanskritValue.Shabda(file.name)
    }
}
