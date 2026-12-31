package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.125 रासिवल्लिभ्यां च: रासभ, वल्लभ. */
object RasivallibhyamCaSutra : UnadiShabdaSutra(
    number = "3.125", text = "रासिवल्लिभ्यां च", pratyaya = "अभच्", surface = "अभ",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.0713", "रास्", "रासभ", "गधा", setOf(Linga.PUMS)),
        UnadiWord("01.0565", "वल्ल्", "वल्लभ", "प्रिय", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
