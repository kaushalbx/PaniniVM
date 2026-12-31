package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.129 जनिघसिभ्यामिण्: जनि, घासि. */
object JanighasibhyaminSutra : UnadiShabdaSutra(
    number = "4.129", text = "जनिघसिभ्यामिण्", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT),
    note = "जन् को वृद्धि ७.३.३५ से नहीं होती।",
    words = listOf(
        UnadiWord("04.0044", "जन्", "जनि", "जन्म", setOf(Linga.STRI)),
        UnadiWord("01.0812", "घस्", "घासि", "भोजन, अग्नि", setOf(Linga.PUMS)),
    ),
)
