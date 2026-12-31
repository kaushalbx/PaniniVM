package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.144 कपश्चाक्रवर्मणस्य: कुणप. */
object KapashcakravarmanasyaSutra : UnadiShabdaSutra(
    number = "3.144", text = "कपश्चाक्रवर्मणस्य", pratyaya = "कप", surface = "अप",
    itMarkers = setOf(ItMarker.KIT),
    note = "चाक्रवर्मण के मत में कप होता है; भेद केवल स्वर का है।",
    words = listOf(
        UnadiWord("01.0518", "क्वण्", "कुणप", "शव", setOf(Linga.NAPUMSAKA), stem = "कुण्"),
    ),
)
