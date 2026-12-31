package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.150 वीपतिभ्यां तनन्: वेतन, पत्तन. */
object VipatibhyamTananSutra : UnadiShabdaSutra(
    number = "3.150", text = "वीपतिभ्यां तनन्", pratyaya = "तनन्", surface = "तन",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("02.0043", "वी", "वेतन", "मजदूरी", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0979", "पत्", "पत्तन", "नगर", setOf(Linga.NAPUMSAKA)),
    ),
)
