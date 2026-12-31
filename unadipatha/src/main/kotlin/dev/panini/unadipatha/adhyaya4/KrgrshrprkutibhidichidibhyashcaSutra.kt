package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.142 कॄगॄशॄपॄकुटिभिदिछिदिभ्यश्च: किरि, गिरि, शिरि, पुरि. */
object KrgrshrprkutibhidichidibhyashcaSutra : UnadiShabdaSutra(
    number = "4.142", text = "कॄगॄशॄपॄकुटिभिदिछिदिभ्यश्च", pratyaya = "इ", surface = "इ",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "किरि", "सूअर", setOf(Linga.PUMS), stem = "किर्"),
        UnadiWord("06.0146", "गॄ", "गिरि", "पर्वत", setOf(Linga.PUMS), stem = "गिर्"),
        UnadiWord("09.0015", "शॄ", "शिरि", "पतंगा, मारने वाला", setOf(Linga.PUMS), stem = "शिर्"),
        UnadiWord("03.0004", "पॄ", "पुरि", "नगर, नदी", setOf(Linga.STRI), stem = "पुर्"),
        UnadiWord("06.0093", "कुट्", "कुटि", "झोंपड़ी, शरीर", setOf(Linga.STRI)),
        UnadiWord("07.0002", "भिद्", "भिदि", "वज्र", setOf(Linga.PUMS)),
        UnadiWord("07.0003", "छिद्", "छिदि", "कुल्हाड़ी", setOf(Linga.STRI)),
    ),
)
