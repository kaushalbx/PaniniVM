package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.136 शृङ्गारभृङ्गारौ: शृङ्गार, भृङ्गार. */
object ShrngarabhrngarauSutra : UnadiShabdaSutra(
    number = "3.136", text = "शृङ्गारभृङ्गारौ", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.N),
    note = "नुम्, गुक् और ह्रस्व होते हैं।",
    nipatita = true,
    words = listOf(
        UnadiWord("09.0015", "शॄ", "शृङ्गार", "शृंगार", setOf(Linga.PUMS), stem = "शृङ्ग्"),
        UnadiWord("01.1045", "भृ", "भृङ्गार", "झारी", setOf(Linga.PUMS), stem = "भृङ्ग्"),
    ),
)
