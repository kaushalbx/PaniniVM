package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.72 वेञो डिच्च: वीचि. */
object VenoDiccaSutra : UnadiShabdaSutra(
    number = "4.72", text = "वेञो डिच्च", pratyaya = "ईचि", surface = "ईचि",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.1161", "वे", "वीचि", "लहर", setOf(Linga.PUMS, Linga.STRI), stem = "व्"),
    ),
)
