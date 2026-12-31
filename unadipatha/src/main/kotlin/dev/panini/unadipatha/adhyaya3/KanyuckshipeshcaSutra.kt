package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.51 कन्युच्क्षिपेश्च: क्षिपण्यु, भवन्यु. */
object KanyuckshipeshcaSutra : UnadiShabdaSutra(
    number = "3.51", text = "कन्युच्क्षिपेश्च", pratyaya = "कन्युच्", surface = "अन्यु",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("06.0005", "क्षिप्", "क्षिपण्यु", "वसन्त", setOf(Linga.PUMS), surface = "अण्यु"),
        UnadiWord("01.0001", "भू", "भवन्यु", "स्वामी, सूर्य", setOf(Linga.PUMS), stem = "भव्"),
    ),
)
