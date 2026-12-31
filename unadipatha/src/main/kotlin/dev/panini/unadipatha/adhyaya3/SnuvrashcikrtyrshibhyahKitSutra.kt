package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.66 स्नुव्रश्चिकृत्यृषिभ्यः कित्: स्नुषा, वृक्ष, कृत्स, ऋक्ष. */
object SnuvrashcikrtyrshibhyahKitSutra : UnadiShabdaSutra(
    number = "3.66", text = "स्नुव्रश्चिकृत्यृषिभ्यः कित्", pratyaya = "स", surface = "स",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("02.0033", "स्नु", "स्नुषा", "पुत्रवधू", setOf(Linga.STRI)),
        UnadiWord("06.0012", "व्रस्च्", "वृक्ष", "पेड़", setOf(Linga.PUMS)),
        UnadiWord("06.0171", "कृत्", "कृत्स", "जल", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0007", "ऋष्", "ऋक्ष", "नक्षत्र", setOf(Linga.NAPUMSAKA)),
    ),
)
