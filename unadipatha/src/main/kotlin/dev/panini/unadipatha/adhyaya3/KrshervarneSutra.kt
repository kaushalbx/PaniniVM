package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.4 कृषेर्वर्णे: कृष्ण. */
object KrshervarneSutra : UnadiShabdaSutra(
    number = "3.4", text = "कृषेर्वर्णे", pratyaya = "नक्", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    note = "वर्ण अर्थ में।",
    words = listOf(
        UnadiWord("01.1145", "कृष्", "कृष्ण", "काला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
