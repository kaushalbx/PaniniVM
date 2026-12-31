package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.73 कृधूमधिभ्यः कित्: कृसर, धूसर, मत्सर. */
object KrdhumadhibhyahKitSutra : UnadiShabdaSutra(
    number = "3.73", text = "कृधूमधिभ्यः कित्", pratyaya = "सर", surface = "सर",
    itMarkers = setOf(ItMarker.KIT),
    note = "बहुल होने से षत्व नहीं होता।",
    words = listOf(
        UnadiWord("08.0010", "कृ", "कृसर", "खिचड़ी", setOf(Linga.PUMS), barred = setOf("8.3.59")),
        UnadiWord("05.0010", "धू", "धूसर", "धूसर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), barred = setOf("8.3.59")),
        UnadiWord("04.0105", "मद्", "मत्सर", "ईर्ष्या", setOf(Linga.PUMS)),
    ),
)
