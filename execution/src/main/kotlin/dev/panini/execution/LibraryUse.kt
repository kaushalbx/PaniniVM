package dev.panini.execution

import java.io.File

/**
 * Which files of a folder a program uses, told from their text alone, since parsing is what makes a folder of programs
 * slow. A word in common with a procedure's name is enough to load its file, so this may load too much but never too little.
 */
internal object LibraryUse {
    fun called(libraries: List<File>, entrySource: String, read: (File) -> String): List<File> {
        val sources = libraries.associateWith(read)
        val declared = sources.mapValues { declaredWords(it.value) }
        val loaded = linkedSetOf<File>()
        var reading = words(entrySource)
        while (true) {
            val next = libraries.filter { it !in loaded && declared.getValue(it)?.any { name -> name.split('-').all(reading::contains) } != false }
            if (next.isEmpty()) return libraries.filter(loaded::contains)
            loaded += next
            reading = reading + next.flatMap { words(sources.getValue(it)) }
        }
    }

    /** The words that name a file's procedures: none when it has no procedure, null when the text alone cannot tell. */
    private fun declaredWords(source: String): Set<String>? {
        val text = withoutComments(source)
        // An अधिकार may govern or be inherited by other files.
        if (GOVERNING.containsMatchIn(text)) return null
        val headers = HEADER.findAll(text).map { it.groupValues[1] }.toList()
        if (headers.size < text.split("प्रक्रिया").size - 1) return null
        return headers.flatMapTo(mutableSetOf()) { header ->
            header.replace(PLUS, "+").trim().split(SPACE).map { it.substringBefore('+') }
        }
    }

    private fun words(source: String): Set<String> = withoutComments(source).split(SEPARATOR).toSet()

    private fun withoutComments(source: String) = source.lines().joinToString("\n") { it.substringBefore('#') }

    private val HEADER = Regex("""([^।॥]*)\sनाम\s[^।॥]*प्रक्रिया""")
    private val GOVERNING = Regex("""अधिकार|अधि\s*\+\s*(डु)?कृ""")
    private val PLUS = Regex("""\s*\+\s*""")
    private val SPACE = Regex("""\s+""")
    // A compound names each of its members: वृद्धि-द्विगुण uses वृद्धि and द्विगुण, and may itself be the name of one procedure (सारणी-करण).
    private val SEPARATOR = Regex("""[\s+।॥-]+""")
}
