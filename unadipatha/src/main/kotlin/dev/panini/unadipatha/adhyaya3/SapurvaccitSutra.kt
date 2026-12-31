package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.72 सपूर्वाच्चित्: संवत्सर. */
object SapurvaccitSutra : UnadiShabdaSutra(
    number = "3.72", text = "सपूर्वाच्चित्", pratyaya = "सर", surface = "सर",
    itMarkers = setOf(ItMarker.CIT),
    note = "उपसर्ग उपपद रहते।",
    words = listOf(
        UnadiWord("01.1160", "वस्", "संवत्सर", "वर्ष", setOf(Linga.PUMS), before = "सम्"),
    ),
)
