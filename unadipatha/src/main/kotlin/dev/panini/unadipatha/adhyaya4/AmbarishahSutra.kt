package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.29 अम्बरीषः: अम्बरीष. */
object AmbarishahSutra : UnadiShabdaSutra(
    number = "4.29", text = "अम्बरीषः", pratyaya = "ईषन्", surface = "ईष",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0438", "अम्ब्", "अम्बरीष", "भाड़, एक राजा", setOf(Linga.PUMS), stem = "अम्बर्"),
    ),
)
