package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.44 हर्यतेः कन्यन् हिर च: हिरण्य. */
object HaryatehKanyanHiraCaSutra : UnadiShabdaSutra(
    number = "5.44", text = "हर्यतेः कन्यन् हिर च", pratyaya = "कन्यन्", surface = "अन्य",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "हर्य् को हिर् आदेश होता है।",
    words = listOf(
        UnadiWord("01.0592", "हर्य्", "हिरण्य", "सोना", setOf(Linga.NAPUMSAKA), stem = "हिर्"),
    ),
)
