package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.98 अब्दादयश्च: अब्द, कुन्द. */
object AbdadayashcaSutra : UnadiShabdaSutra(
    number = "4.98", text = "अब्दादयश्च", pratyaya = "द, दन्", surface = "द",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0684", "अव्", "अब्द", "वर्ष, मेघ", setOf(Linga.PUMS), stem = "अब्"),
        UnadiWord("02.0037", "कु", "कुन्द", "एक फूल", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "कुन्", barred = setOf("7.3.84", "7.3.86")),
    ),
)
