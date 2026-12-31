package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.53 वेपितुह्योर्ह्रस्वश्च: विपिन, तुहिन. */
object VepituhyorhrasvashcaSutra : UnadiShabdaSutra(
    number = "2.53", text = "वेपितुह्योर्ह्रस्वश्च", pratyaya = "इनन्", surface = "इन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के स्वर को ह्रस्व होता है।",
    words = listOf(
        UnadiWord("01.0425", "वेप्", "विपिन", "वन", setOf(Linga.NAPUMSAKA), stem = "विप्"),
        UnadiWord("01.0838", "तुह्", "तुहिन", "पाला", setOf(Linga.NAPUMSAKA)),
    ),
)
