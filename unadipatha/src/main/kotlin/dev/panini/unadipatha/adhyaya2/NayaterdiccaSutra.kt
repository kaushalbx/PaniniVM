package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.100 नयतेर्डिच्च: नृ. */
object NayaterdiccaSutra : UnadiShabdaSutra(
    number = "2.100", text = "नयतेर्डिच्च", pratyaya = "ऋ", surface = "ऋ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.1049", "नी", "नृ", "मनुष्य", setOf(Linga.PUMS), stem = "न्"),
    ),
)
