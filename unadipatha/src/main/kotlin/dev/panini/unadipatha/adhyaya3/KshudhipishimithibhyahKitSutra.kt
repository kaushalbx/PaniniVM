package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.55 क्षुधिपिशिमिथिभ्यः कित्: क्षुधुन, पिशुन, मिथुन. */
object KshudhipishimithibhyahKitSutra : UnadiShabdaSutra(
    number = "3.55", text = "क्षुधिपिशिमिथिभ्यः कित्", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("04.0087", "क्षुध्", "क्षुधुन", "म्लेच्छ जाति", setOf(Linga.PUMS)),
        UnadiWord("06.0173", "पिश्", "पिशुन", "चुगलखोर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.1008", "मिथ्", "मिथुन", "जोड़ा", setOf(Linga.NAPUMSAKA)),
    ),
)
