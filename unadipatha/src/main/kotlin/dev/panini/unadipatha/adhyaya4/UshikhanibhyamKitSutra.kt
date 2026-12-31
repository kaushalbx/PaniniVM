package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.161 उषिखनिभ्यां कित्: उष्ट्र, खात्र. */
object UshikhanibhyamKitSutra : UnadiShabdaSutra(
    number = "4.161", text = "उषिखनिभ्यां कित्", pratyaya = "ष्ट्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.KIT, ItMarker.SH, ItMarker.N),
    words = listOf(
        UnadiWord("01.0792", "उष्", "उष्ट्र", "ऊँट", setOf(Linga.PUMS)),
        UnadiWord("01.1020", "खन्", "खात्र", "फावड़ा, जलाशय", setOf(Linga.NAPUMSAKA)),
    ),
)
