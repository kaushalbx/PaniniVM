package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.123 नौ सदेः: निषद्वर, निषद्वरी. */
object NauSadehSutra : UnadiShabdaSutra(
    number = "2.123", text = "नौ सदेः", pratyaya = "ष्वरच्", surface = "वर",
    itMarkers = setOf(ItMarker.SH, ItMarker.CIT),
    note = "नि उपपद रहते।",
    words = listOf(
        UnadiWord("01.0990", "सद्", "निषद्वर", "कीचड़", setOf(Linga.PUMS), stem = "षद्", before = "नि"),
        UnadiWord("01.0990", "सद्", "निषद्वरी", "रात", setOf(Linga.STRI), stem = "षद्", before = "नि"),
    ),
)
