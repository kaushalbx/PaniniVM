package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.114 ध्याप्योः संप्रसारणं च: धीवन्, पीवन्. */
object DhyapyohSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "4.114", text = "ध्याप्योः संप्रसारणं च", pratyaya = "क्वनिप्", surface = "वन्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.P),
    note = "संप्रसारण होता है।",
    words = listOf(
        UnadiWord("01.1056", "ध्यै", "धीवन्", "कारीगर", setOf(Linga.PUMS), stem = "धी"),
        UnadiWord("01.1119", "प्यै", "पीवन्", "मोटा", setOf(Linga.PUMS), stem = "पी"),
    ),
)
