package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.194 अर्तेरुच्च: उरस्. */
object Arterucca194Sutra : UnadiShabdaSutra(
    number = "4.194", text = "अर्तेरुच्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "ऋ को उर् आदेश होता है।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "उरस्", "छाती", setOf(Linga.NAPUMSAKA), stem = "उर्"),
    ),
)
