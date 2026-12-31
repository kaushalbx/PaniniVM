package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.114 पिबतेस्थुक्: पाथिस्. */
object PibatesthukSutra : UnadiShabdaSutra(
    number = "2.114", text = "पिबतेस्थुक्", pratyaya = "इसिन्", surface = "इस्",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को थुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.1074", "पा", "पाथिस्", "आँख, समुद्र", setOf(Linga.PUMS), stem = "पाथ्"),
    ),
)
