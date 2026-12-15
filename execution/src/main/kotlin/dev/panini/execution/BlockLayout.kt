package dev.panini.execution

/** Lays a rendered अथ … इति block out over lines, one sentence to a line, with its comments where they were written. */
internal object BlockLayout {
    /** Ends the अथ that opens a block, as against the अथ that joins two actions. */
    const val OPENS: Char = '\u2424'

    private val beforeBlock = setOf("तावत्", "तर्हि", "अन्यथा", "क्त्वा", "ल्यप्", "क्रमशः", "प्रति", "तदा", "चेत्", "।", "॥")

    /** How many blocks the segmented [source] leaves open. */
    fun depth(source: String): Int = events(source).sum()

    /** How many lines of the laid-out block the segmented [source] fills: each ends with a danda or an opening अथ. */
    fun lines(source: String): Int {
        val words = words(source)
        return words.count { it == "।" || it == "॥" } + events(source).count { it > 0 }
    }

    private fun words(source: String) = source.replace("।", " । ").replace("॥", " ॥ ").split(Regex("""[\s+]+""")).filter(String::isNotEmpty)

    private fun events(source: String): List<Int> = words(source).let { words ->
        words.mapIndexedNotNull { index, word ->
            val before = words.getOrNull(index - 1)
            when {
                word == "अथ" && (before == null || before in beforeBlock) -> 1
                word == "इति" && before == "।" -> -1
                else -> null
            }
        }
    }

    /** [comments] are keyed by the number of lines before them. */
    fun layOut(rendered: String, comments: Map<Int, List<String>>): List<String> {
        val lines = mutableListOf<String>()
        val line = mutableListOf<String>()
        fun end() { if (line.isNotEmpty()) lines += line.joinToString(" "); line.clear() }
        rendered.split(' ').filter(String::isNotEmpty).forEach { word ->
            line += word.removeSuffix(OPENS.toString())
            if (word == "।" || word == "॥" || word.endsWith(OPENS)) end()
        }
        end()
        var depth = 0
        return buildList {
            lines.forEachIndexed { index, written ->
                comments[index].orEmpty().forEach { add("    ".repeat(depth) + it) }
                if (written.startsWith("इति")) depth--
                add("    ".repeat(depth.coerceAtLeast(0)) + written)
                if (!written.endsWith("।") && !written.endsWith("॥")) depth++
            }
            comments.filterKeys { it >= lines.size }.values.flatten().forEach(::add)
        }
    }
}
