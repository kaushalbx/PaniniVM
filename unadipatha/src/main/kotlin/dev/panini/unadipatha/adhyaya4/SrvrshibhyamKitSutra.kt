package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.49 सृवृषिभ्यां कित्: सृणि, वृष्णि. */
object SrvrshibhyamKitSutra : UnadiShabdaSutra(
    number = "4.49", text = "सृवृषिभ्यां कित्", pratyaya = "नि", surface = "नि",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.1085", "सृ", "सृणि", "अंकुश", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.0803", "वृष्", "वृष्णि", "क्षत्रिय, मेढ़ा", setOf(Linga.PUMS)),
    ),
)
