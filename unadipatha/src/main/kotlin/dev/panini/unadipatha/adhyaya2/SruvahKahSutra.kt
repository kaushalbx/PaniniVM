package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.62 स्रुवः कः: स्रुव. */
object SruvahKahSutra : UnadiShabdaSutra(
    number = "2.62", text = "स्रुवः कः", pratyaya = "क", surface = "अ",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.1090", "स्रु", "स्रुव", "यज्ञ का चमचा", setOf(Linga.PUMS), stem = "स्रुव्"),
    ),
)
