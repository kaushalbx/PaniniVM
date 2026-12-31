package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.88 तनिमृङ्भ्यां किच्च: तत, मृत. */
object TanimrnbhyamKiccaSutra : UnadiShabdaSutra(
    number = "3.88", text = "तनिमृङ्भ्यां किच्च", pratyaya = "तन्", surface = "त",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("08.0001", "तन्", "तत", "वीणा आदि बाजा", setOf(Linga.NAPUMSAKA), stem = "त"),
        UnadiWord("06.0139", "मृ", "मृत", "मृत्यु", setOf(Linga.NAPUMSAKA)),
    ),
)
