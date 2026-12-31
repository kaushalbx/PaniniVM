package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.12 पतस्थ च: पथिन्. */
object PatasthaCaSutra : UnadiShabdaSutra(
    number = "4.12", text = "पतस्थ च", pratyaya = "इनि", surface = "इन्",
    itMarkers = setOf(ItMarker.KIT),
    note = "त् को थ् होता है।",
    words = listOf(
        UnadiWord("01.0979", "पत्", "पथिन्", "मार्ग", setOf(Linga.PUMS), stem = "पथ्"),
    ),
)
