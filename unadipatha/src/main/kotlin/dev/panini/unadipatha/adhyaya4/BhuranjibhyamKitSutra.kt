package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.216 भूरञ्जिभ्यां कित्: भुवस्, रजस्. */
object BhuranjibhyamKitSutra : UnadiShabdaSutra(
    number = "4.216", text = "भूरञ्जिभ्यां कित्", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0001", "भू", "भुवस्", "अन्तरिक्ष", setOf(Linga.NAPUMSAKA), stem = "भुव्"),
        UnadiWord("01.1154", "रञ्ज्", "रजस्", "धूल", setOf(Linga.NAPUMSAKA), stem = "रज्"),
    ),
)
