package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.76 पीयेरूषन्: पीयूष, पेयूष. */
object PiyerushanSutra : UnadiShabdaSutra(
    number = "4.76", text = "पीयेरूषन्", pratyaya = "ऊषन्", surface = "ऊष",
    itMarkers = setOf(ItMarker.N),
    note = "बहुल होने से गुण भी होता है।",
    words = listOf(
        UnadiWord(null, "पीय्", "पीयूष", "अमृत", setOf(Linga.NAPUMSAKA)),
        UnadiWord(null, "पीय्", "पेयूष", "नया दूध", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "पेय्"),
    ),
)
