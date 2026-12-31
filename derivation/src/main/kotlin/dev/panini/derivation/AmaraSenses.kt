package dev.panini.derivation

/** What a word means, as far as a rule of case or gender asks for it. */
enum class AmaraSense {
    /** Taken up to do something with (1.4.42 साधकतमं करणम्). */
    TOOL,
    /** A part of the body, with which its owner acts. */
    LIMB,
    /** A state one is in; what is done in it is done because of it (2.3.23 हेतौ). */
    STATE,
    /** A place one goes to. */
    PLACE,
    /** A word that takes the gender of what it describes (विशेष्यनिघ्न). */
    QUALITY,
}

/** One line of the kośa and the words read there; [line] is counted as on sa.wikisource.org. */
data class AmaraLine(val sense: AmaraSense, val line: String, val text: String, val words: List<String>)

/** The words of the Amarakośa whose sense a rule asks for, each with the line that gives it. */
object AmaraSenses {
    private const val RESOURCE = "/lexicon/amarakosha-senses.tsv"

    val lines: List<AmaraLine> by lazy {
        val stream = requireNotNull(AmaraSenses::class.java.getResourceAsStream(RESOURCE)) { "Missing $RESOURCE." }
        stream.bufferedReader(Charsets.UTF_8).useLines { rows ->
            rows.filter { it.isNotBlank() && !it.startsWith("#") }.map { row ->
                val (sense, line, text, words) = row.split('\t')
                AmaraLine(AmaraSense.valueOf(sense), line, text, words.split(' '))
            }.toList()
        }
    }

    private val bySense: Map<AmaraSense, Map<String, AmaraLine>> by lazy {
        lines.groupBy { it.sense }.mapValues { (_, found) -> found.flatMap { line -> line.words.map { it to line } }.toMap() }
    }

    fun find(stem: String?, sense: AmaraSense): AmaraLine? = stem?.let { bySense[sense]?.get(it) }

    fun means(stem: String?, sense: AmaraSense): Boolean = find(stem, sense) != null

    /** Words for a house, a town or a wood that close a compound with their sense unchanged: पाठशाला, विद्यालय. ग्राम and पुर are not here for सङ्ग्राम and नूपुर. */
    private val closing = setOf("शाला", "गृह", "ालय", "निलय", "मन्दिर", "नगर", "ाश्रम", "भवन", "ारण्य", "सदन", "ागार", "क्षेत्र")

    fun isPlace(stem: String?): Boolean = stem != null && (means(stem, AmaraSense.PLACE) || closing.any { stem.length > it.length && stem.endsWith(it) })
}
