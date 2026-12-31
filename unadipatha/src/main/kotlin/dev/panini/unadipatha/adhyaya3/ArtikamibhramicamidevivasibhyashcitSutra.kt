package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.132 अर्तिकमिभ्रमिचमिदेविवासिभ्यश्चित्: अरर, कमर, भ्रमर, चमर. */
object ArtikamibhramicamidevivasibhyashcitSutra : UnadiShabdaSutra(
    number = "3.132", text = "अर्तिकमिभ्रमिचमिदेविवासिभ्यश्चित्", pratyaya = "अर", surface = "अर",
    itMarkers = setOf(ItMarker.CIT),
    note = "णिच् का लोप ६.४.५१ से होता है।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "अरर", "किवाड़", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0511", "कम्", "कमर", "कामुक", setOf(Linga.PUMS)),
        UnadiWord("01.0985", "भ्रम्", "भ्रमर", "भौंरा", setOf(Linga.PUMS)),
        UnadiWord("01.0540", "चम्", "चमर", "चँवरी गाय", setOf(Linga.PUMS)),
        UnadiWord("01.0573", "देव्", "देवर", "देवर", setOf(Linga.PUMS)),
        UnadiWord("10.0426", "वास", "वासर", "दिन", setOf(Linga.PUMS), stem = "वास्"),
    ),
)
