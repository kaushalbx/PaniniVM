package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.34 घसेः किश्च: क्षीर. */
object GhasehKishcaSutra : UnadiShabdaSutra(
    number = "4.34", text = "घसेः किश्च", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "उपधा का लोप होता है।",
    words = listOf(
        UnadiWord("01.0812", "घस्", "क्षीर", "दूध", setOf(Linga.NAPUMSAKA), stem = "क्ष्"),
    ),
)
