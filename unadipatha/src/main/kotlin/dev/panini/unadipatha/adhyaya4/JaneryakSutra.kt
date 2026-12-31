package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.110 जनेर्यक्: जन्य, जाया. */
object JaneryakSutra : UnadiShabdaSutra(
    number = "4.110", text = "जनेर्यक्", pratyaya = "यक्", surface = "य",
    itMarkers = setOf(ItMarker.KIT),
    note = "६.४.४३ से विकल्प से आत्व होता है।",
    words = listOf(
        UnadiWord("04.0044", "जन्", "जन्य", "युद्ध", setOf(Linga.NAPUMSAKA)),
        UnadiWord("04.0044", "जन्", "जाया", "पत्नी", setOf(Linga.STRI), stem = "जा"),
    ),
)
