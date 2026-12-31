package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.75 पॄनहिकलिभ्य उषच्: परुष, नहुष, कलुष. */
object PrnahikalibhyaUshacSutra : UnadiShabdaSutra(
    number = "4.75", text = "पॄनहिकलिभ्य उषच्", pratyaya = "उषच्", surface = "उष",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("03.0004", "पॄ", "परुष", "कठोर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("04.0062", "नह्", "नहुष", "नहुष", setOf(Linga.PUMS)),
        UnadiWord("01.0570", "कल्", "कलुष", "मैला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
