package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.5 कलश्च: पुष्कल. */
object KalashcaSutra : UnadiShabdaSutra(
    number = "4.5", text = "कलश्च", pratyaya = "कल", surface = "कल",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "क् की इत्संज्ञा नहीं होती।",
    words = listOf(
        UnadiWord("04.0079", "पुष्", "पुष्कल", "प्रचुर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
