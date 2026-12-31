package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.20 दुरीणो लोपश्च: दूर. */
object DurinoLopashcaSutra : UnadiShabdaSutra(
    number = "2.20", text = "दुरीणो लोपश्च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "दुर् उपपद रहते इण् धातु का लोप होता है।",
    words = listOf(
        UnadiWord("02.0040", "इ", "दूर", "दूर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "", before = "दुर्"),
    ),
)
