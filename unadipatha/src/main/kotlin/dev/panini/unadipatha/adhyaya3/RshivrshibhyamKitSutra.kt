package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.123 ऋषिवृषिभ्यां कित्: ऋषभ, वृषभ. */
object RshivrshibhyamKitSutra : UnadiShabdaSutra(
    number = "3.123", text = "ऋषिवृषिभ्यां कित्", pratyaya = "अभच्", surface = "अभ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("06.0007", "ऋष्", "ऋषभ", "बैल", setOf(Linga.PUMS)),
        UnadiWord("01.0803", "वृष्", "वृषभ", "बैल", setOf(Linga.PUMS)),
    ),
)
