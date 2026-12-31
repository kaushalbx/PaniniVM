package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.127 रुहिनन्दिजीविप्राणिभ्यः षिदाशिषि: रोहन्त, नन्दन्त, जीवन्त, प्राणन्त. */
object RuhinandijivipranibhyahShidashishiSutra : UnadiShabdaSutra(
    number = "3.127", text = "रुहिनन्दिजीविप्राणिभ्यः षिदाशिषि", pratyaya = "झच्", surface = "अन्त",
    itMarkers = setOf(ItMarker.CIT, ItMarker.SH),
    note = "आशीर्वाद अर्थ में।",
    words = listOf(
        UnadiWord("01.0995", "रुह्", "रोहन्त", "एक वृक्ष", setOf(Linga.PUMS)),
        UnadiWord("01.0070", "नन्द्", "नन्दन्त", "पुत्र", setOf(Linga.PUMS)),
        UnadiWord("01.0643", "जीव्", "जीवन्त", "औषध", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0065", "अन्", "प्राणन्त", "वायु", setOf(Linga.PUMS), before = "प्र"),
    ),
)
