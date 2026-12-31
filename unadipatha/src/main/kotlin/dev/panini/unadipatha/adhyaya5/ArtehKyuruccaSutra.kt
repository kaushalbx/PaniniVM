package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.17 अर्तेः क्युरुच्च: उरण. */
object ArtehKyuruccaSutra : UnadiShabdaSutra(
    number = "5.17", text = "अर्तेः क्युरुच्च", pratyaya = "क्यु", surface = "अन",
    itMarkers = setOf(ItMarker.KIT),
    note = "ऋ को उर् आदेश होता है।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "उरण", "मेढ़ा", setOf(Linga.PUMS), stem = "उर्"),
    ),
)
