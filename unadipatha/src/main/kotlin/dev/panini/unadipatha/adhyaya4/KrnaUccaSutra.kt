package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.33 कृञ उच्च: कुरीर. */
object KrnaUccaSutra : UnadiShabdaSutra(
    number = "4.33", text = "कृञ उच्च", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के ऋ को उ होता है।",
    words = listOf(
        UnadiWord("08.0010", "कृ", "कुरीर", "मैथुन", setOf(Linga.NAPUMSAKA), stem = "कुर्"),
    ),
)
