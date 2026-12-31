package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.77 कटिकुषिभ्यां काकुः: कटाकु, कुषाकु. */
object KatikushibhyamKakuhSutra : UnadiShabdaSutra(
    number = "3.77", text = "कटिकुषिभ्यां काकुः", pratyaya = "काकु", surface = "आकु",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.0331", "कट्", "कटाकु", "पक्षी", setOf(Linga.PUMS)),
        UnadiWord("09.0054", "कुष्", "कुषाकु", "अग्नि, सूर्य", setOf(Linga.PUMS)),
    ),
)
