package dev.panini.execution

/**
 * The names a program puts values in: every locus of स्थापय (`X + ङि स्था + णिच्`). Such a name is a variable, so
 * reading it before anything has been put in it is a mistake, not the text of the name. A word the program never
 * stores into (कोण-अन्त as a bracket token) stays a word. Both backends read the program's names from here.
 */
object StoredNames {
    fun of(source: String): Set<String> = storeSites(tokens(source)).map { it.second }.toSet()

    /**
     * The stored-into names that the program text mentions before its first store into them (प्रथम-शब्दं मुद्रय, then
     * प्रथम-शब्दे स्थापय). The compiler, which cannot tell a store's own locus from a read when it loads a name, is
     * strict only for these.
     */
    fun readBeforeStored(source: String): Set<String> {
        val tokens = tokens(source)
        val firstStore = storeSites(tokens).groupBy({ it.second }, { it.first }).mapValues { (_, sites) -> sites.min() }
        return firstStore.filter { (name, store) -> tokens.indexOf(name) < store }.keys
    }

    private fun tokens(source: String) = source.split(' ', '\t', '\n', '\r').filter { it.isNotEmpty() }

    /** (index of the name, name) for every `X + ङि स्था + णिच्`. */
    private fun storeSites(tokens: List<String>) = tokens.indices.filter { index ->
        index >= 3 && tokens[index] == "स्था" && tokens.getOrNull(index + 2) == "णिच्" &&
            tokens[index - 1] == "ङि" && tokens[index - 2] == "+"
    }.map { (it - 3) to tokens[it - 3] }

    /** The error for a stored name read before any value was put in it. */
    fun unset(name: String) =
        "'$name' नाम्नि अद्यापि किमपि मूल्यं न स्थापितम्। (Nothing has been put in '$name' yet: it is read before the " +
            "sentence that stores into it.)"
}
