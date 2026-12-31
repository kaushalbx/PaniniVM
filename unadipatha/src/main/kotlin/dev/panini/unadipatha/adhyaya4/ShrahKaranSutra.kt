package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.3 श्रः करन्: शर्करा. */
object ShrahKaranSutra : UnadiShabdaSutra(
    number = "4.3", text = "श्रः करन्", pratyaya = "करन्", surface = "कर",
    itMarkers = setOf(ItMarker.N),
    note = "क् की इत्संज्ञा नहीं होती।",
    words = listOf(
        UnadiWord("09.0015", "शॄ", "शर्करा", "शक्कर, कंकड़", setOf(Linga.STRI)),
    ),
)
