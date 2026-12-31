package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.138 कमेः किदुच्चोपधायाः: कुमार. */
object KamehKiduccopadhayahSutra : UnadiShabdaSutra(
    number = "3.138", text = "कमेः किदुच्चोपधायाः", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT, ItMarker.N),
    note = "उपधा को उ होता है।",
    words = listOf(
        UnadiWord("01.0511", "कम्", "कुमार", "कुमार", setOf(Linga.PUMS), stem = "कुम्"),
    ),
)
