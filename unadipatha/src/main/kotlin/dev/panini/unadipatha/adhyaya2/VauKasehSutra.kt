package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.15 वौ कसेः: विकुस्र. */
object VauKasehSutra : UnadiShabdaSutra(
    number = "2.15", text = "वौ कसेः", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "वि उपपद रहते, उपधा को उ आदेश होता है।",
    words = listOf(
        UnadiWord("01.0996", "कस्", "विकुस्र", "चन्द्र", setOf(Linga.PUMS), stem = "कुस्", before = "वि"),
    ),
)
