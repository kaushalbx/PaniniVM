package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.92 समीणः: समीच, समीची. */
object SaminahSutra : UnadiShabdaSutra(
    number = "4.92", text = "समीणः", pratyaya = "चट्", surface = "च",
    itMarkers = setOf(ItMarker.T),
    note = "सम् उपपद रहते, इण् को दीर्घ होता है।",
    words = listOf(
        UnadiWord("02.0040", "इ", "समीच", "समुद्र", setOf(Linga.PUMS), stem = "ई", before = "सम्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("02.0040", "इ", "समीची", "हरिणी", setOf(Linga.STRI), stem = "ई", before = "सम्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
