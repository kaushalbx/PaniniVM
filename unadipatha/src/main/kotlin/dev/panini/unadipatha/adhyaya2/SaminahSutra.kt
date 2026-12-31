package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.11 समीणः: समिथ. */
object SaminahSutra : UnadiShabdaSutra(
    number = "2.11", text = "समीणः", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    note = "सम् उपपद रहते।",
    words = listOf(
        UnadiWord("02.0040", "इ", "समिथ", "अग्नि, युद्ध", setOf(Linga.PUMS), before = "सम्"),
    ),
)
