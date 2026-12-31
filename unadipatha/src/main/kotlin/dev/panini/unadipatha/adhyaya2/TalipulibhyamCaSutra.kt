package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.54 तलिपुलिभ्यां च: तलिन, पुलिन. */
object TalipulibhyamCaSutra : UnadiShabdaSutra(
    number = "2.54", text = "तलिपुलिभ्यां च", pratyaya = "इनन्", surface = "इन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("10.0087", "तल्", "तलिन", "विरल, स्वच्छ", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0975", "पुल्", "पुलिन", "नदी का तट", setOf(Linga.NAPUMSAKA)),
    ),
)
