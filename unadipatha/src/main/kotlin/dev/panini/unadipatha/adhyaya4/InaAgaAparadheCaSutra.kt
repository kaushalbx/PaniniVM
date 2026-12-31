package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.211 इण आग अपराधे च: आगस्. */
object InaAgaAparadheCaSutra : UnadiShabdaSutra(
    number = "4.211", text = "इण आग अपराधे च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "इण् को आग् आदेश होता है, अपराध अर्थ में।",
    words = listOf(
        UnadiWord("02.0040", "इ", "आगस्", "पाप, अपराध", setOf(Linga.NAPUMSAKA), stem = "आग्"),
    ),
)
