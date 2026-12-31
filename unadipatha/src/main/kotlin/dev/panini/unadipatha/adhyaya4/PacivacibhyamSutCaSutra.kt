package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.219 पचिवचिभ्यां सुट् च: पक्षस्, वक्षस्. */
object PacivacibhyamSutCaSutra : UnadiShabdaSutra(
    number = "4.219", text = "पचिवचिभ्यां सुट् च", pratyaya = "असुन्", surface = "सस्",
    itMarkers = setOf(ItMarker.N),
    note = "प्रत्यय को सुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.1151", "पच्", "पक्षस्", "पंख", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0058", "वच्", "वक्षस्", "छाती", setOf(Linga.NAPUMSAKA)),
    ),
)
