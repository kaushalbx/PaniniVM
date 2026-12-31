package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.109 कृतेर्नुम् च: कृन्तत्र. */
object KrternumCaSutra : UnadiShabdaSutra(
    number = "3.109", text = "कृतेर्नुम् च", pratyaya = "कत्र", surface = "अत्र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु को नुम् आगम होता है।",
    words = listOf(
        UnadiWord("06.0171", "कृत्", "कृन्तत्र", "हल", setOf(Linga.NAPUMSAKA), stem = "कृन्त्"),
    ),
)
