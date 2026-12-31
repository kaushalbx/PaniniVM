package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.16 अमितम्योर्दीर्घश्च: आम्र, ताम्र. */
object AmitamyordirghashcaSutra : UnadiShabdaSutra(
    number = "2.16", text = "अमितम्योर्दीर्घश्च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के अकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0536", "अम्", "आम्र", "आम", setOf(Linga.NAPUMSAKA), stem = "आम्"),
        UnadiWord("04.0099", "तम्", "ताम्र", "ताँबा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "ताम्"),
    ),
)
