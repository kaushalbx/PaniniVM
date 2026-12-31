package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.168 गमेरा च: गात्र. */
object GameraCaSutra : UnadiShabdaSutra(
    number = "4.168", text = "गमेरा च", pratyaya = "त्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.N),
    note = "म् को आ होता है।",
    words = listOf(
        UnadiWord("01.1137", "गम्", "गात्र", "शरीर", setOf(Linga.NAPUMSAKA), stem = "गा"),
    ),
)
