package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.188 सर्वधातुभ्योऽसुन्: चेतस्, सरस्, पयस्, सदस्. */
object SarvadhatubhyosunSutra : UnadiShabdaSutra(
    number = "4.188", text = "सर्वधातुभ्योऽसुन्", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.0039", "चित्", "चेतस्", "चित्त", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1085", "सृ", "सरस्", "तालाब", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1074", "पा", "पयस्", "दूध, जल", setOf(Linga.NAPUMSAKA), stem = "पय्"),
        UnadiWord("01.0990", "सद्", "सदस्", "सभा", setOf(Linga.NAPUMSAKA)),
    ),
)
