package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.9 वुञ्लुठितनिताडिभ्य उलच् तण्डश्च: तण्डुल. */
object VunluthitanitadibhyaUlacTandashcaSutra : UnadiShabdaSutra(
    number = "5.9", text = "वुञ्लुठितनिताडिभ्य उलच् तण्डश्च", pratyaya = "उलच्", surface = "उल",
    itMarkers = setOf(ItMarker.CIT),
    note = "धातु को तण्ड् आदेश होता है।",
    words = listOf(
        UnadiWord("05.0008", "वृ", "तण्डुल", "चावल", setOf(Linga.PUMS), stem = "तण्ड्"),
        UnadiWord("06.0110", "लुठ्", "तण्डुल", "चावल", setOf(Linga.PUMS), stem = "तण्ड्"),
        UnadiWord("08.0001", "तन्", "तण्डुल", "चावल", setOf(Linga.PUMS), stem = "तण्ड्"),
        UnadiWord("10.0064", "तड्", "तण्डुल", "चावल", setOf(Linga.PUMS), stem = "तण्ड्"),
    ),
)
