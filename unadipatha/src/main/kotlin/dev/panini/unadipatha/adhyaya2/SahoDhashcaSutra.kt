package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.113 सहो धश्च: सिधिस्. */
object SahoDhashcaSutra : UnadiShabdaSutra(
    number = "2.113", text = "सहो धश्च", pratyaya = "इसिन्", surface = "इस्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "ह् को ध् और अकार को इ होता है।",
    words = listOf(
        UnadiWord("01.0988", "सह्", "सिधिस्", "बैल", setOf(Linga.PUMS), stem = "सिध्"),
    ),
)
