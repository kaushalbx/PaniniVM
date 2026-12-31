package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.26 कॄतॄभ्यामीषन्: करीष, तरीष. */
object KrtrbhyamishanSutra : UnadiShabdaSutra(
    number = "4.26", text = "कॄतॄभ्यामीषन्", pratyaya = "ईषन्", surface = "ईष",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "करीष", "सूखा गोबर", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.1124", "तॄ", "तरीष", "तैरने वाला", setOf(Linga.PUMS)),
    ),
)
