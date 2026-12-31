package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.18 अर्देर्दीर्घश्च: आर्द्र. */
object ArderdirghashcaSutra : UnadiShabdaSutra(
    number = "2.18", text = "अर्देर्दीर्घश्च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के अकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0057", "अर्द्", "आर्द्र", "गीला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "आर्द्"),
    ),
)
