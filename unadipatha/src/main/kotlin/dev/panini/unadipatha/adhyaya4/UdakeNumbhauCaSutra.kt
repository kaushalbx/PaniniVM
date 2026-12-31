package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.209 उदके नुम्भौ च: अम्भस्. */
object UdakeNumbhauCaSutra : UnadiShabdaSutra(
    number = "4.209", text = "उदके नुम्भौ च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "जल अर्थ में नुम् आगम और प् को भ् होता है।",
    words = listOf(
        UnadiWord("05.0016", "आप्", "अम्भस्", "जल", setOf(Linga.NAPUMSAKA), stem = "अम्भ्"),
    ),
)
