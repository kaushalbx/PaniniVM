package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.148 जनिमृङ्भ्यामिमनिन्: जनिमन्, मरिमन्. */
object JanimrnbhyamimaninSutra : UnadiShabdaSutra(
    number = "4.148", text = "जनिमृङ्भ्यामिमनिन्", pratyaya = "इमनिन्", surface = "इमन्",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("04.0044", "जन्", "जनिमन्", "जन्म", setOf(Linga.PUMS)),
        UnadiWord("06.0139", "मृ", "मरिमन्", "मृत्यु", setOf(Linga.PUMS)),
    ),
)
