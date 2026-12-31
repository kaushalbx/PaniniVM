package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.27 शॄपॄभ्यां किच्च: शिरीष, पुरीष. */
object ShrprbhyamKiccaSutra : UnadiShabdaSutra(
    number = "4.27", text = "शॄपॄभ्यां किच्च", pratyaya = "ईषन्", surface = "ईष",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("09.0015", "शॄ", "शिरीष", "सिरस", setOf(Linga.PUMS), stem = "शिर्"),
        UnadiWord("03.0004", "पॄ", "पुरीष", "विष्ठा", setOf(Linga.NAPUMSAKA), stem = "पुर्"),
    ),
)
