package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.26 कलिगलिभ्यां फगस्योच्च: कुल्फ, गुल्फ. */
object KaligalibhyamPhagasyoccaSutra : UnadiShabdaSutra(
    number = "5.26", text = "कलिगलिभ्यां फगस्योच्च", pratyaya = "फक्", surface = "फ",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के अकार को उ होता है।",
    words = listOf(
        UnadiWord("01.0570", "कल्", "कुल्फ", "शरीर का अंग, रोग", setOf(Linga.PUMS), stem = "कुल्"),
        UnadiWord("01.0627", "गल्", "गुल्फ", "टखना", setOf(Linga.PUMS), stem = "गुल्"),
    ),
)
