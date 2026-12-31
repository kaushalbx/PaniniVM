package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.12 तृषिशुषिरसिभ्यः कित्: तृष्णा, शुष्ण, रस्न. */
object TrshishushirasibhyahKitSutra : UnadiShabdaSutra(
    number = "3.12", text = "तृषिशुषिरसिभ्यः कित्", pratyaya = "न", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("04.0141", "तृष्", "तृष्णा", "प्यास", setOf(Linga.STRI)),
        UnadiWord("04.0080", "शुष्", "शुष्ण", "सूर्य, अग्नि", setOf(Linga.PUMS)),
        UnadiWord("01.0810", "रस्", "रस्न", "द्रव्य", setOf(Linga.NAPUMSAKA)),
    ),
)
