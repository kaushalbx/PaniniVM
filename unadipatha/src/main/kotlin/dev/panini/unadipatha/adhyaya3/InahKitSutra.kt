package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.153 इणः कित्: इभ. */
object InahKitSutra : UnadiShabdaSutra(
    number = "3.153", text = "इणः कित्", pratyaya = "भन्", surface = "भ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("02.0040", "इ", "इभ", "हाथी", setOf(Linga.PUMS)),
    ),
)
