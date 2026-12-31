package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.32 भियः क्रुकन्: भीरुक. */
object BhiyahKrukanSutra : UnadiShabdaSutra(
    number = "2.32", text = "भियः क्रुकन्", pratyaya = "क्रुकन्", surface = "रुक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("03.0002", "भी", "भीरुक", "डरपोक", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
