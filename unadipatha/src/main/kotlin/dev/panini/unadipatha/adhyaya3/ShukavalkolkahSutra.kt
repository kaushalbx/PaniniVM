package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.42 शुकवल्कोल्काः: शुक, वल्क, उल्का. */
object ShukavalkolkahSutra : UnadiShabdaSutra(
    number = "3.42", text = "शुकवल्कोल्काः", pratyaya = "कक्", surface = "क",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0500", "शुभ्", "शुक", "तोता", setOf(Linga.PUMS), stem = "शु"),
        UnadiWord("01.0564", "वल्", "वल्क", "छाल", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.0792", "उष्", "उल्का", "उल्का", setOf(Linga.STRI), stem = "उल्"),
    ),
)
