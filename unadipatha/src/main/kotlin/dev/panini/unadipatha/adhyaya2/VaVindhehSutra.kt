package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.27 वा विन्धेः: वीध्र. */
object VaVindhehSutra : UnadiShabdaSutra(
    number = "2.27", text = "वा विन्धेः", pratyaya = "क्रन्", surface = "र",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "वि पूर्वक इन्ध् से; न् का लोप अष्टाध्यायी से होता है।",
    words = listOf(
        UnadiWord("07.0011", "इन्ध्", "वीध्र", "निर्मल", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "इध्", before = "वि"),
    ),
)
