package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.30 कृहनिभ्यां क्त्नुः: कृत्नु, हत्नु. */
object KrhanibhyamKtnuhSutra : UnadiShabdaSutra(
    number = "3.30", text = "कृहनिभ्यां क्त्नुः", pratyaya = "क्त्नु", surface = "त्नु",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("08.0010", "कृ", "कृत्नु", "शिल्पी", setOf(Linga.PUMS)),
        UnadiWord("02.0002", "हन्", "हत्नु", "रोग, शस्त्र", setOf(Linga.PUMS), stem = "ह"),
    ),
)
