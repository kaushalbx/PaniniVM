package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.13 सुञो दीर्घश्च: सूना. */
object SunoDirghashcaSutra : UnadiShabdaSutra(
    number = "3.13", text = "सुञो दीर्घश्च", pratyaya = "न", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के उकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("05.0001", "सु", "सूना", "वधस्थान", setOf(Linga.STRI), stem = "सू"),
    ),
)
