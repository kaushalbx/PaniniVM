package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.vyakaranam.lexicon.PratipadikaEntry

/**
 * Ordinary nouns (बाल, नृप, वह्नि, विष्णु) that no kṛt or taddhita sūtra here derives: 8,285 stems with their genders, from the noun list of
 * ashtadhyayi.com (github.com/ashtadhyayi-com/data), taken whole. Only the stem and its genders come from the list; every case form
 * is derived by the sūtras. They are too many to build at once, so they are meant for an [OnDemandParadigms].
 */
object ShabdaPratipadikas {
    private const val RESOURCE = "/lexicon/shabda-stems.tsv"

    private val entries: List<PratipadikaEntry> by lazy {
        val stream = requireNotNull(ShabdaPratipadikas::class.java.getResourceAsStream(RESOURCE)) { "Missing $RESOURCE." }
        stream.bufferedReader(Charsets.UTF_8).useLines { lines ->
            lines.filter { it.isNotBlank() && !it.startsWith("#") }.map { line ->
                val (written, genders) = line.split('\t')
                // The list writes हविस् and धनुस् with the ष् their case forms have (हविषा, 8.3.59).
                val stem = if (genders == "NAPUMSAKA" && (written.endsWith("िष्") || written.endsWith("ुष्"))) written.dropLast(2) + "स्" else written
                genders.split(',').map(Linga::valueOf).filter { declines(stem, it) }.map { linga ->
                    PratipadikaEntry(stem, setOf(linga), stemFormation = if (linga == Linga.STRI && stem.last() == 'ा') NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED)
                }
            }.flatten().toList()
        }
    }

    fun entries(): List<PratipadikaEntry> = entries

    private val gendersByStem: Map<String, Set<Linga>> by lazy {
        requireNotNull(ShabdaPratipadikas::class.java.getResourceAsStream(RESOURCE)) { "Missing $RESOURCE." }.bufferedReader(Charsets.UTF_8).useLines { lines ->
            lines.filter { it.isNotBlank() && !it.startsWith("#") }.associate { line -> line.split('\t').let { (stem, genders) -> stem to genders.split(',').map(Linga::valueOf).toSet() } }
        }
    }

    /** The word with every gender the list gives it, whether or not [entries] takes in its case forms (विद्वस्); null for a word it does not have. */
    fun find(stem: String): PratipadikaEntry? = gendersByStem[stem]?.let { genders ->
        PratipadikaEntry(stem, genders, stemFormation = if (genders == setOf(Linga.STRI) && stem.last() == 'ा') NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED)
    }

    /**
     * The classes whose whole paradigm the engine derives as the published tables have it: stems in अ, in इ and उ, feminines in आ and ई, and stems in
     * अन् and इन्. Neuters in अस्, इस् and उस् and feminines in a stop (सरित्, समिध्) are derived too. Agent nouns in तृ come from their roots; root nouns, other stems in स्, stems in मत्, and the pronouns are left out until their own rules are complete.
     */
    private fun declines(stem: String, linga: Linga): Boolean = stem !in OTHER && when {
        stem.last() in 'क'..'ह' -> linga != Linga.STRI
        stem.last() == 'ि' || stem.last() == 'ु' -> true
        stem.last() == 'ा' || stem.last() == 'ी' -> linga == Linga.STRI
        stem.endsWith("िन्") -> linga == Linga.PUMS
        // सरित्, विपद्, समिध्, ककुभ्.
        linga == Linga.STRI && stem.takeLast(2) in setOf("त्", "द्", "ध्", "भ्") && !stem.endsWith("मत्") && !stem.endsWith("वत्") -> true
        // यशस्, हविस्, धनुस्.
        stem.endsWith("स्") && stem.length > 3 && (stem[stem.length - 3] in 'क'..'ह' || stem.endsWith("िस्") || stem.endsWith("ुस्")) -> linga == Linga.NAPUMSAKA
        stem.endsWith("मन्") || stem.endsWith("वन्") || stem.endsWith("राजन्") || stem.endsWith("मूर्धन्") || stem.endsWith("तक्षन्") -> linga != Linga.STRI
        else -> false
    }

    /** Pronouns, numerals and the stems with declensions of their own (सखि, पति, स्त्री, श्री). */
    private val OTHER = setOf("सखि", "पति", "स्त्री", "श्री", "ह्री", "धी", "भी", "क्रोष्टु", "त्रि", "कति", "यति", "तति", "मघवन्", "युवन्", "अर्वन्",
        "श्वन्", "पथिन्", "मथिन्", "ऋभुक्षिन्", "द्वि", "अष्टन्", "पञ्चन्", "सप्तन्", "नवन्", "दशन्")
}
