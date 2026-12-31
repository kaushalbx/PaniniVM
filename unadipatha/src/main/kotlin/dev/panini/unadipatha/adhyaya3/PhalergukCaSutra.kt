package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.56 फलेर्गुक् च: फल्गुन. */
object PhalergukCaSutra : UnadiShabdaSutra(
    number = "3.56", text = "फलेर्गुक् च", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को गुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.0594", "फल्", "फल्गुन", "अर्जुन", setOf(Linga.PUMS), stem = "फल्ग्"),
    ),
)
