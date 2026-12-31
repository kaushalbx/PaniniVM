package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.57 पातेर्डतिः: पति. */
object PaterdatihSutra : UnadiShabdaSutra(
    number = "4.57", text = "पातेर्डतिः", pratyaya = "डति", surface = "अति",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("02.0051", "पा", "पति", "स्वामी", setOf(Linga.PUMS), stem = "प्"),
    ),
)
