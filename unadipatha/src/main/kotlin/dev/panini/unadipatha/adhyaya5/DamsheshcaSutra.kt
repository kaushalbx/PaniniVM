package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.11 दंशेश्च: दाश. */
object DamsheshcaSutra : UnadiShabdaSutra(
    number = "5.11", text = "दंशेश्च", pratyaya = "ट, टन्", surface = "अ",
    itMarkers = setOf(ItMarker.T),
    note = "न् को आ होता है।",
    words = listOf(
        UnadiWord("01.1144", "दंश्", "दाश", "मछुआरा", setOf(Linga.PUMS), stem = "दाश्"),
    ),
)
