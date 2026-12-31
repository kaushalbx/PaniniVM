package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.45 नौ सदेर्डिच्च: निष्क. */
object NauSaderdiccaSutra : UnadiShabdaSutra(
    number = "3.45", text = "नौ सदेर्डिच्च", pratyaya = "कन्", surface = "क",
    itMarkers = setOf(ItMarker.N, ItMarker.DIT),
    note = "नि उपपद रहते; डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.0990", "सद्", "निष्क", "सोने का सिक्का", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "ष्", before = "नि"),
    ),
)
