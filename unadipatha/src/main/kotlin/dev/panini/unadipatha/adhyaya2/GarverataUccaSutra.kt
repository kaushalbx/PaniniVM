package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.55 गर्वेरत उच्च: गुर्विणी, गर्भिणी. */
object GarverataUccaSutra : UnadiShabdaSutra(
    number = "2.55", text = "गर्वेरत उच्च", pratyaya = "इनन्", surface = "इन",
    itMarkers = setOf(ItMarker.N),
    note = "धातु के अकार को विकल्प से उ होता है।",
    words = listOf(
        UnadiWord("01.0666", "गर्व्", "गुर्विणी", "गर्भवती", setOf(Linga.STRI), stem = "गुर्व्"),
        UnadiWord("01.0666", "गर्व्", "गर्भिणी", "गर्भवती", setOf(Linga.STRI), stem = "गर्भ्"),
    ),
)
