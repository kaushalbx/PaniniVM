package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.119 वहियुभ्यां णित्: वाहस, यावस. */
object VahiyubhyamNitSutra : UnadiShabdaSutra(
    number = "3.119", text = "वहियुभ्यां णित्", pratyaya = "असच्", surface = "अस",
    itMarkers = setOf(ItMarker.NIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("01.1159", "वह्", "वाहस", "अजगर", setOf(Linga.PUMS)),
        UnadiWord("02.0027", "यु", "यावस", "घास का ढेर", setOf(Linga.PUMS)),
    ),
)
