package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.44 स्यमेः संप्रसारणं च: सीमिक. */
object SyamehSamprasaranamCaSutra : UnadiShabdaSutra(
    number = "2.44", text = "स्यमेः संप्रसारणं च", pratyaya = "किकन्", surface = "इक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को संप्रसारण और दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0960", "स्यम्", "सीमिक", "एक वृक्ष", setOf(Linga.PUMS), stem = "सीम्"),
    ),
)
