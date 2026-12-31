package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.86 कुपेर्वा वश्च: कुपिन्द, कुविन्द. */
object KupervaVashcaSutra : UnadiShabdaSutra(
    number = "4.86", text = "कुपेर्वा वश्च", pratyaya = "किन्दच्", surface = "इन्द",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    note = "प् को विकल्प से व् होता है।",
    words = listOf(
        UnadiWord("04.0146", "कुप्", "कुपिन्द", "जुलाहा", setOf(Linga.PUMS)),
        UnadiWord("04.0146", "कुप्", "कुविन्द", "जुलाहा", setOf(Linga.PUMS), stem = "कुव्"),
    ),
)
