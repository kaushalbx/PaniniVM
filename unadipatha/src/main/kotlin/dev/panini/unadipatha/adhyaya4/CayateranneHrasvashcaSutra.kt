package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.199 चायतेरन्ने ह्रस्वश्च: चनस्. */
object CayateranneHrasvashcaSutra : UnadiShabdaSutra(
    number = "4.199", text = "चायतेरन्ने ह्रस्वश्च", pratyaya = "असुन्", surface = "नस्",
    itMarkers = setOf(ItMarker.N),
    note = "अन्न अर्थ में नुट् आगम, ह्रस्व और य् का लोप होता है।",
    words = listOf(
        UnadiWord("01.1023", "चाय्", "चनस्", "भात", setOf(Linga.NAPUMSAKA), stem = "च"),
    ),
)
