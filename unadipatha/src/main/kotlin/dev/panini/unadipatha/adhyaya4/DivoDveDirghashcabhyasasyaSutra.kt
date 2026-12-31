package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.55 दिवो द्वे दीर्घश्चाभ्यासस्य: दीदिवि. */
object DivoDveDirghashcabhyasasyaSutra : UnadiShabdaSutra(
    number = "4.55", text = "दिवो द्वे दीर्घश्चाभ्यासस्य", pratyaya = "क्विन्", surface = "वि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "द्वित्व और अभ्यास को दीर्घ होता है।",
    words = listOf(
        UnadiWord("04.0001", "दिव्", "दीदिवि", "स्वर्ग, मोक्ष", setOf(Linga.PUMS), stem = "दीदि"),
    ),
)
