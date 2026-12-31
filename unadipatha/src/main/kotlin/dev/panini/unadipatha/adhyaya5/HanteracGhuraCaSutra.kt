package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.64 हन्तेरच् घुर च: घोर. */
object HanteracGhuraCaSutra : UnadiShabdaSutra(
    number = "5.64", text = "हन्तेरच् घुर च", pratyaya = "अच्", surface = "अ",
    itMarkers = setOf(ItMarker.CIT),
    note = "हन् को घुर् आदेश होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "घोर", "भयंकर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "घुर्"),
    ),
)
