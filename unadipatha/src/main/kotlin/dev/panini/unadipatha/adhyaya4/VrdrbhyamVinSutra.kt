package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.53 वृदृभ्यां विन्: वर्वि, दर्वि. */
object VrdrbhyamVinSutra : UnadiShabdaSutra(
    number = "4.53", text = "वृदृभ्यां विन्", pratyaya = "विन्", surface = "वि",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("05.0008", "वृ", "वर्वि", "पेटू", setOf(Linga.PUMS)),
        UnadiWord("09.0026", "दॄ", "दर्वि", "कलछी", setOf(Linga.STRI)),
    ),
)
