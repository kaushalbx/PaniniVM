package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.25 स्तुवो दीर्घश्च: स्तूप. */
object StuvoDirghashcaSutra : UnadiShabdaSutra(
    number = "3.25", text = "स्तुवो दीर्घश्च", pratyaya = "प", surface = "प",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के उकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("02.0038", "स्तु", "स्तूप", "ढेर, स्तूप", setOf(Linga.PUMS), stem = "स्तू"),
    ),
)
