package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.52 अर्तेः किदिच्च: इरिण. */
object ArtehKidiccaSutra : UnadiShabdaSutra(
    number = "2.52", text = "अर्तेः किदिच्च", pratyaya = "इनन्", surface = "इन",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को इ आदेश होता है।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "इरिण", "ऊसर भूमि", setOf(Linga.NAPUMSAKA), stem = "इर्"),
    ),
)
