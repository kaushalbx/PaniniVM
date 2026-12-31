package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.207 आपः कर्माख्यायाम्: अप्नस्, अपस्, आपस्. */
object ApahKarmakhyayamSutra : UnadiShabdaSutra(
    number = "4.207", text = "आपः कर्माख्यायाम्", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "कर्म अर्थ में विकल्प से ह्रस्व और नुट् होते हैं।",
    words = listOf(
        UnadiWord("05.0016", "आप्", "अप्नस्", "कर्म", setOf(Linga.NAPUMSAKA), stem = "अप्", surface = "नस्"),
        UnadiWord("05.0016", "आप्", "अपस्", "कर्म", setOf(Linga.NAPUMSAKA), stem = "अप्"),
        UnadiWord("05.0016", "आप्", "आपस्", "कर्म", setOf(Linga.NAPUMSAKA)),
    ),
)
