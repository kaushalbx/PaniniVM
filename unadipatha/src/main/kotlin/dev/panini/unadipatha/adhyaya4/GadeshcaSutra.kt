package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.78 गडेश्च: गण्डूष. */
object GadeshcaSutra : UnadiShabdaSutra(
    number = "4.78", text = "गडेश्च", pratyaya = "ऊषन्", surface = "ऊष",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को नुम् आगम होता है।",
    words = listOf(
        UnadiWord("01.0886", "गड्", "गण्डूष", "कुल्ला", setOf(Linga.PUMS), stem = "गण्ड्"),
    ),
)
