package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.143 क्वणेः संप्रसारणं च: कुणप. */
object KvanehSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "3.143", text = "क्वणेः संप्रसारणं च", pratyaya = "कपन्", surface = "अप",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को संप्रसारण होता है।",
    words = listOf(
        UnadiWord("01.0518", "क्वण्", "कुणप", "शव", setOf(Linga.NAPUMSAKA), stem = "कुण्"),
    ),
)
