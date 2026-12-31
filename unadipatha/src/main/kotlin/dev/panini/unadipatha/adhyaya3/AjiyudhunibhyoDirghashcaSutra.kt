package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.47 अजियुधुनीभ्यो दीर्घश्च: वीक, यूका, धूक, नीक. */
object AjiyudhunibhyoDirghashcaSutra : UnadiShabdaSutra(
    number = "3.47", text = "अजियुधुनीभ्यो दीर्घश्च", pratyaya = "कन्", surface = "क",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0262", "अज्", "वीक", "वायु, पक्षी", setOf(Linga.PUMS), stem = "वी"),
        UnadiWord("02.0027", "यु", "यूका", "जूँ", setOf(Linga.STRI), stem = "यू"),
        UnadiWord("05.0009", "धु", "धूक", "वायु", setOf(Linga.PUMS), stem = "धू"),
        UnadiWord("01.1049", "नी", "नीक", "एक वृक्ष", setOf(Linga.PUMS)),
    ),
)
