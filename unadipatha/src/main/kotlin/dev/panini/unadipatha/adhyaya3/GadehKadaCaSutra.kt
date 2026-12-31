package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.135 गडेः कड च: कडार. */
object GadehKadaCaSutra : UnadiShabdaSutra(
    number = "3.135", text = "गडेः कड च", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.N),
    note = "गड् को कड् आदेश होता है।",
    words = listOf(
        UnadiWord("01.0886", "गड्", "कडार", "भूरा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "कड्"),
    ),
)
