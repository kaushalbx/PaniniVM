package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.65 ग्लानुदिभ्यां डौः: ग्लौ, नौ. */
object GlanudibhyamDauhSutra : UnadiShabdaSutra(
    number = "2.65", text = "ग्लानुदिभ्यां डौः", pratyaya = "डौ", surface = "औ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.1051", "ग्लै", "ग्लौ", "चन्द्रमा", setOf(Linga.PUMS), stem = "ग्ल्"),
        UnadiWord("06.0002", "नुद्", "नौ", "नाव", setOf(Linga.STRI), stem = "न्"),
    ),
)
