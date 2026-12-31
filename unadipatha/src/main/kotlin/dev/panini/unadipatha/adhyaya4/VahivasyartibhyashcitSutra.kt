package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.60 वहिवस्यर्तिभ्यश्चित्: वहति, वसति, अरति. */
object VahivasyartibhyashcitSutra : UnadiShabdaSutra(
    number = "4.60", text = "वहिवस्यर्तिभ्यश्चित्", pratyaya = "अति", surface = "अति",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.1159", "वह्", "वहति", "वायु", setOf(Linga.PUMS)),
        UnadiWord("01.1160", "वस्", "वसति", "घर, रात", setOf(Linga.STRI)),
        UnadiWord("01.1086", "ऋ", "अरति", "क्रोध", setOf(Linga.PUMS)),
    ),
)
