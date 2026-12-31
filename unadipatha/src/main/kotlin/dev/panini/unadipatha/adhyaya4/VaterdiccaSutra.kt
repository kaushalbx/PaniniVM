package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.133 वातेर्डिच्च: वि. */
object VaterdiccaSutra : UnadiShabdaSutra(
    number = "4.133", text = "वातेर्डिच्च", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT, ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("02.0045", "वा", "वि", "पक्षी", setOf(Linga.PUMS), stem = "व्"),
    ),
)
