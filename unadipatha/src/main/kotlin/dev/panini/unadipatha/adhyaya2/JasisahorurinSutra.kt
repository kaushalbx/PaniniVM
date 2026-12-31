package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.74 जसिसहोरुरिन्: जसुरि, सहुरि. */
object JasisahorurinSutra : UnadiShabdaSutra(
    number = "2.74", text = "जसिसहोरुरिन्", pratyaya = "उरिन्", surface = "उरि",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("04.0108", "जस्", "जसुरि", "वज्र", setOf(Linga.PUMS)),
        UnadiWord("01.0988", "सह्", "सहुरि", "सूर्य", setOf(Linga.PUMS)),
    ),
)
