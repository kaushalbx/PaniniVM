package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.51 द्रुदक्षिभ्यामिनन्: द्रविण, दक्षिण. */
object DrudakshibhyaminanSutra : UnadiShabdaSutra(
    number = "2.51", text = "द्रुदक्षिभ्यामिनन्", pratyaya = "इनन्", surface = "इन",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1095", "द्रु", "द्रविण", "धन", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0692", "दक्ष्", "दक्षिण", "दाहिना, दक्षिण", setOf(Linga.PUMS)),
    ),
)
