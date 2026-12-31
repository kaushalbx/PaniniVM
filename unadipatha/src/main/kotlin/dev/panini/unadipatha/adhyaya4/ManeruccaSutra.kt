package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.122 मनेरुच्च: मुनि. */
object ManeruccaSutra : UnadiShabdaSutra(
    number = "4.122", text = "मनेरुच्च", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "उपधा को उ होता है।",
    words = listOf(
        UnadiWord("04.0073", "मन्", "मुनि", "मुनि", setOf(Linga.PUMS), stem = "मुन्"),
    ),
)
