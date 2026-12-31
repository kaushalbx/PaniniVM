package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.4 पुषः कित्: पुष्कर. */
object PushahKitSutra : UnadiShabdaSutra(
    number = "4.4", text = "पुषः कित्", pratyaya = "करन्", surface = "कर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "क् की इत्संज्ञा नहीं होती।",
    words = listOf(
        UnadiWord("04.0079", "पुष्", "पुष्कर", "कमल", setOf(Linga.NAPUMSAKA)),
    ),
)
