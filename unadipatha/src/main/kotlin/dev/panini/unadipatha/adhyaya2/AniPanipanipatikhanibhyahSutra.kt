package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.46 आङि पणिपनिपतिखनिभ्यः: आपणिक, आपनिक, आपतिक, आखनिक. */
object AniPanipanipatikhanibhyahSutra : UnadiShabdaSutra(
    number = "2.46", text = "आङि पणिपनिपतिखनिभ्यः", pratyaya = "इकन्", surface = "इक",
    itMarkers = setOf(ItMarker.N),
    note = "आङ् उपपद रहते।",
    words = listOf(
        UnadiWord("01.0507", "पण्", "आपणिक", "व्यापारी", setOf(Linga.PUMS), before = "आ"),
        UnadiWord("01.0508", "पन्", "आपनिक", "इन्द्रनील, किरात", setOf(Linga.PUMS), before = "आ"),
        UnadiWord("01.0979", "पत्", "आपतिक", "बाज", setOf(Linga.PUMS), before = "आ"),
        UnadiWord("01.1020", "खन्", "आखनिक", "चूहा, सूअर", setOf(Linga.PUMS), before = "आ"),
    ),
)
