package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.192 श्वेः सम्प्रसारणं च: शवस्. */
object ShvehSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "4.192", text = "श्वेः सम्प्रसारणं च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "संप्रसारण होता है।",
    words = listOf(
        UnadiWord("01.1165", "श्वि", "शवस्", "बल, शव", setOf(Linga.NAPUMSAKA), stem = "शु"),
    ),
)
