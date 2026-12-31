package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.120 भ्रमेः संप्रसारणं च: भृमि, भ्रमि. */
object BhramehSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "4.120", text = "भ्रमेः संप्रसारणं च", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "संप्रसारण होता है।",
    words = listOf(
        UnadiWord("01.0985", "भ्रम्", "भृमि", "वायु", setOf(Linga.PUMS), stem = "भृम्"),
        UnadiWord("01.0985", "भ्रम्", "भ्रमि", "चक्कर", setOf(Linga.STRI)),
    ),
)
