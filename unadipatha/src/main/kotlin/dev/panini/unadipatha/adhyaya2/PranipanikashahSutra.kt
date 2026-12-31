package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.42 प्राङिपणिकषः: प्रापणिक, प्राकषिक. */
object PranipanikashahSutra : UnadiShabdaSutra(
    number = "2.42", text = "प्राङिपणिकषः", pratyaya = "किकन्", surface = "इक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "प्र और प्राङ् उपपद रहते।",
    words = listOf(
        UnadiWord("01.0507", "पण्", "प्रापणिक", "व्यापारी", setOf(Linga.PUMS), before = "प्रा"),
        UnadiWord("01.0781", "कष्", "प्राकषिक", "परस्त्रीगामी", setOf(Linga.PUMS), before = "प्रा"),
    ),
)
