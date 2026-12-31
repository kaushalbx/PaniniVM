package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.133 कुवः क्ररन्: कुरर. */
object KuvahKraranSutra : UnadiShabdaSutra(
    number = "3.133", text = "कुवः क्ररन्", pratyaya = "क्ररन्", surface = "उर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "क्ररन् का र् और धातु का उ मिलकर रूप बनता है।",
    words = listOf(
        UnadiWord("02.0037", "कु", "कुरर", "एक पक्षी", setOf(Linga.PUMS), surface = "रर"),
    ),
)
