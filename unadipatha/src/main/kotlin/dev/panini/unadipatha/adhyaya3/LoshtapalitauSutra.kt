package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.92 लोष्टपलितौ: लोष्ट, पलित. */
object LoshtapalitauSutra : UnadiShabdaSutra(
    number = "3.92", text = "लोष्टपलितौ", pratyaya = "क्त", surface = "त",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("09.0016", "लू", "लोष्ट", "ढेला", setOf(Linga.NAPUMSAKA), stem = "लो", surface = "ष्ट"),
        UnadiWord("01.0973", "पल्", "पलित", "सफेद बाल", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), surface = "इत"),
    ),
)
