package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.44 नौ हः: निहाका. */
object NauHahSutra : UnadiShabdaSutra(
    number = "3.44", text = "नौ हः", pratyaya = "कन्", surface = "क",
    itMarkers = setOf(ItMarker.N),
    note = "नि उपपद रहते।",
    words = listOf(
        UnadiWord("03.0009", "हा", "निहाका", "गोह", setOf(Linga.STRI), before = "नि"),
    ),
)
