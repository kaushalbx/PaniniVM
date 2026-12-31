package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.46 स्यमेरीट् च: स्यमीक, स्यमिक. */
object SyameritCaSutra : UnadiShabdaSutra(
    number = "3.46", text = "स्यमेरीट् च", pratyaya = "कन्", surface = "ईक",
    itMarkers = setOf(ItMarker.N),
    note = "प्रत्यय को ईट् आगम होता है; कुछ के मत में इट्।",
    words = listOf(
        UnadiWord("01.0960", "स्यम्", "स्यमीक", "बाँबी, एक वृक्ष", setOf(Linga.PUMS)),
        UnadiWord("01.0960", "स्यम्", "स्यमिक", "बाँबी, एक वृक्ष", setOf(Linga.PUMS), surface = "इक"),
    ),
)
