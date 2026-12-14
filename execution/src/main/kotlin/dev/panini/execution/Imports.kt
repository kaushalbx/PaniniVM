package dev.panini.execution

/**
 * A file names another by bringing a procedure from it: `गणित + ङसिँ योजन + अम् आङ् + णीञ् + लोट् + सिप्` (गणितात् योजनम्
 * आनय, "bring योजन from गणित"). The file is the ablative, the point of departure (1.4.24 ध्रुवमपायेऽपादानम्, 2.3.28
 * अपादाने पञ्चमी); the procedures are the accusatives. Files are found by use without it (guide §13); with it, the named
 * procedure comes from that file even where another file has one of the same name, and a file or procedure that is not
 * there is `IMPORT_NOT_FOUND` before anything runs.
 *
 * A file is named by its stem: `गणित` is `गणित.pvm`, or in Latin letters `ganita.pvm` (also `ganita_lib.pvm`).
 */
object Imports {
    const val CODE: String = "IMPORT_NOT_FOUND"

    data class Import(val file: String, val procedures: List<String>, val text: String)

    private fun words(sentence: String): List<String> =
        sentence.trim().replace(Regex("\\s*\\+\\s*"), "+").split(Regex("\\s+")).filter(String::isNotBlank)

    /** The sentence as an import, if it is one. */
    fun of(sentence: String): Import? {
        val words = words(sentence.trim().removeSuffix("।").trim())
        if (words.size < 3 || words.last() != "आङ्+णीञ्+लोट्+सिप्" || !words.first().endsWith("+ङसिँ")) return null
        val procedures = words.drop(1).dropLast(1).filter { it != "च" }
        if (procedures.isEmpty() || procedures.any { !it.endsWith("+अम्") || it.count { c -> c == '+' } != 1 }) return null
        return Import(words.first().removeSuffix("+ङसिँ"), procedures.map { it.removeSuffix("+अम्") }, sentence.trim())
    }

    /** The imports of a program, read from its text. */
    fun all(source: String): List<Import> = source.lines().map { it.substringBefore('#') }.joinToString("\n")
        .split('।').mapNotNull { of(it) }

    /** The statements without their imports: an import runs nothing. */
    fun strip(statements: List<PvmScriptStatement>): List<PvmScriptStatement> =
        statements.filterNot { it is PvmScriptStatement.Sentence && of(it.text) != null }

    fun failure(import: Import, reason: String): ExecutionDiagnostic = ExecutionDiagnostic(CODE,
        "${import.file} इत्यस्मात् ${import.procedures.joinToString(", ")} इति आनेतुं न शक्यते। ($reason)",
        offendingText = import.text)

    /** Whether [fileName] (without its extension) is the file the stem [stem] names. */
    fun names(stem: String, fileName: String): Boolean {
        if (fileName == stem) return true
        val latin = latin(stem)
        return fileName.lowercase() == latin || fileName.lowercase().startsWith(latin + "_")
    }

    private val vowels = mapOf('अ' to "a", 'आ' to "a", 'इ' to "i", 'ई' to "i", 'उ' to "u", 'ऊ' to "u", 'ऋ' to "r", 'ॠ' to "r",
        'ऌ' to "l", 'ए' to "e", 'ऐ' to "ai", 'ओ' to "o", 'औ' to "au")
    private val signs = mapOf('ा' to "a", 'ि' to "i", 'ी' to "i", 'ु' to "u", 'ू' to "u", 'ृ' to "r", 'ॄ' to "r", 'ॢ' to "l",
        'े' to "e", 'ै' to "ai", 'ो' to "o", 'ौ' to "au")
    private val consonants = mapOf('क' to "k", 'ख' to "kh", 'ग' to "g", 'घ' to "gh", 'ङ' to "n", 'च' to "c", 'छ' to "ch",
        'ज' to "j", 'झ' to "jh", 'ञ' to "n", 'ट' to "t", 'ठ' to "th", 'ड' to "d", 'ढ' to "dh", 'ण' to "n", 'त' to "t",
        'थ' to "th", 'द' to "d", 'ध' to "dh", 'न' to "n", 'प' to "p", 'फ' to "ph", 'ब' to "b", 'भ' to "bh", 'म' to "m",
        'य' to "y", 'र' to "r", 'ल' to "l", 'व' to "v", 'श' to "s", 'ष' to "s", 'स' to "s", 'ह' to "h")

    /** Devanagari in plain Latin letters, as file names are written: गणित is ganita. */
    fun latin(text: String): String = buildString {
        text.forEachIndexed { index, c ->
            when {
                c in consonants -> {
                    append(consonants.getValue(c))
                    val next = text.getOrNull(index + 1)
                    if (next == null || (next !in signs && next != '्')) append('a')
                }
                c in vowels -> append(vowels.getValue(c))
                c in signs -> append(signs.getValue(c))
                c == 'ं' || c == 'ँ' -> append('m')
                c == 'ः' -> append('h')
                c == '्' -> Unit
                else -> append(c)
            }
        }
    }
}
