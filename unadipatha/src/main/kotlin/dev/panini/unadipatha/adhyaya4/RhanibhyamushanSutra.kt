package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.73 ऋहनिभ्यामूषन्: अरूष, हनूष. */
object RhanibhyamushanSutra : UnadiShabdaSutra(
    number = "4.73", text = "ऋहनिभ्यामूषन्", pratyaya = "ऊषन्", surface = "ऊष",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1086", "ऋ", "अरूष", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("02.0002", "हन्", "हनूष", "राक्षस", setOf(Linga.PUMS)),
    ),
)
