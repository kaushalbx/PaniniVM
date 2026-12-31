package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.1 अदि भुवो डुतच्: अद्भुत. */
object AdiBhuvoDutacSutra : UnadiShabdaSutra(
    number = "5.1", text = "अदि भुवो डुतच्", pratyaya = "डुतच्", surface = "उत",
    itMarkers = setOf(ItMarker.DIT, ItMarker.CIT),
    note = "अद् उपपद रहते; डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.0001", "भू", "अद्भुत", "आश्चर्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "भ्", before = "अद्"),
    ),
)
