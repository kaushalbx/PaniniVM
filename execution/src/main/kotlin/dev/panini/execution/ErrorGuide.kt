package dev.panini.execution

/**
 * The error reference (docs/reference/error-codes.md), read from the copy that ships with the runtime: what each code
 * means and which section of the language reference explains it. Messages point there, and `cli --explain` prints it.
 */
object ErrorGuide {
    /** One row of the reference: the codes it names, what they mean, and the sections that explain them. */
    data class Entry(val codes: List<String>, val meaning: String, val sections: List<String>)

    private fun resource(name: String): String? = ErrorGuide::class.java.getResource("/pvm-docs/$name")?.readText()

    private val entries: List<Entry> by lazy {
        resource("error-codes.md").orEmpty().lines().filter { it.startsWith("| `") }.map { row ->
            val cells = row.trim().trim('|').split(" | ").map(String::trim)
            Entry(Regex("`([A-Z_…]+)`").findAll(cells[0]).map { it.groupValues[1] }.toList(),
                cells.getOrElse(1) { "" }, Regex("§(\\d+(?:\\.\\d+)*)").findAll(cells.getOrElse(2) { "" }).map { it.groupValues[1] }.toList())
        }
    }

    /** The page of the language reference that holds section [section]. */
    private val pages: Map<String, String> by lazy {
        Regex("\"(\\d+)\":\"([^\"]+)\"").findAll(resource("sections.json").orEmpty()).associate { it.groupValues[1] to it.groupValues[2] }
    }

    /** The entry for [code]; a row that names a family (`LIST_DECLARATION_…`) covers each of its codes. */
    fun entry(code: String): Entry? = entries.firstOrNull { code in it.codes }
        ?: entries.firstOrNull { entry -> entry.codes.any { it.endsWith("…") && code.startsWith(it.removeSuffix("…")) } }

    /** The guide section for [code], or null when the reference names none. */
    fun section(code: String): String? = entry(code)?.sections?.firstOrNull()

    /** Where section [section] is, relative to the repository. */
    fun page(section: String): String = "docs/reference/language/" + (pages[section.substringBefore('.')] ?: "README.md")

    /** One line pointing at the explanation, for a message with [code]. */
    fun hint(code: String?): String? = code?.let { c ->
        entry(c)?.let { "($c: cli --explain $c" + (section(c)?.let { s -> "; §$s in ${page(s)}" } ?: "") + ")" }
    }

    /** The full explanation of [code], as `cli --explain` prints it. */
    fun explain(code: String): String? = entry(code)?.let { found ->
        buildString {
            appendLine(code)
            appendLine(found.meaning.replace("*", ""))
            found.sections.forEach { appendLine("  §$it: ${page(it)}") }
        }.trimEnd()
    }
}
