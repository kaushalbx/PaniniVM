package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.3 फेनमीनौ: फेन, मीन. */
object PhenaminauSutra : UnadiShabdaSutra(
    number = "3.3", text = "फेनमीनौ", pratyaya = "नक्", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0560", "स्फाय्", "फेन", "झाग", setOf(Linga.PUMS), stem = "फे"),
        UnadiWord("09.0004", "मी", "मीन", "मछली", setOf(Linga.PUMS), stem = "मी"),
    ),
)
