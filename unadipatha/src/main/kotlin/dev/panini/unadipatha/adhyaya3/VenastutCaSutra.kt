package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.118 वेञस्तुट् च: वेतस. */
object VenastutCaSutra : UnadiShabdaSutra(
    number = "3.118", text = "वेञस्तुट् च", pratyaya = "असच्", surface = "अस",
    itMarkers = setOf(ItMarker.CIT),
    note = "प्रत्यय को तुट् आगम होता है और आत्व नहीं होता।",
    words = listOf(
        UnadiWord("01.1161", "वे", "वेतस", "बेंत", setOf(Linga.PUMS), stem = "वे", surface = "तस", barred = setOf("6.1.45")),
    ),
)
