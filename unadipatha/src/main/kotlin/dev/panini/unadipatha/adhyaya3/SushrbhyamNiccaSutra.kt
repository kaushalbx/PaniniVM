package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.26 सुशॄभ्यां निच्च: सूप, शूर्प. */
object SushrbhyamNiccaSutra : UnadiShabdaSutra(
    number = "3.26", text = "सुशॄभ्यां निच्च", pratyaya = "प", surface = "प",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "सु को दीर्घ होता है।",
    words = listOf(
        UnadiWord("05.0001", "सु", "सूप", "दाल", setOf(Linga.PUMS), stem = "सू"),
        UnadiWord("09.0015", "शॄ", "शूर्प", "सूप, छाज", setOf(Linga.NAPUMSAKA), stem = "शूर्"),
    ),
)
