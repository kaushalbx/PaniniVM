package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.100 वृह्रोः षुग्दुकौ च: वृषय, हृदय. */
object VrhrohShugdukauCaSutra : UnadiShabdaSutra(
    number = "4.100", text = "वृह्रोः षुग्दुकौ च", pratyaya = "कयन्", surface = "अय",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "वृ को षुक् और हृ को दुक् आगम होता है।",
    words = listOf(
        UnadiWord("05.0008", "वृ", "वृषय", "आश्रय", setOf(Linga.PUMS), stem = "वृष्"),
        UnadiWord("01.1046", "हृ", "हृदय", "हृदय", setOf(Linga.NAPUMSAKA), stem = "हृद्"),
    ),
)
