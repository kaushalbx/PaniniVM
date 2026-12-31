package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.155 प्लुषिकुषिशुषिभ्यः क्सिः: प्लुक्षि, कुक्षि, शुक्षि. */
object PlushikushishushibhyahKsihSutra : UnadiShabdaSutra(
    number = "3.155", text = "प्लुषिकुषिशुषिभ्यः क्सिः", pratyaya = "क्सि", surface = "सि",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.0801", "प्लुष्", "प्लुक्षि", "अग्नि", setOf(Linga.PUMS)),
        UnadiWord("09.0054", "कुष्", "कुक्षि", "पेट", setOf(Linga.PUMS)),
        UnadiWord("04.0080", "शुष्", "शुक्षि", "वायु", setOf(Linga.PUMS)),
    ),
)
