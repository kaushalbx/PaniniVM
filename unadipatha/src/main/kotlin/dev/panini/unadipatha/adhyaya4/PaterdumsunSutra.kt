package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.177 पातेर्डुम्सुन्: पुंस्. */
object PaterdumsunSutra : UnadiShabdaSutra(
    number = "4.177", text = "पातेर्डुम्सुन्", pratyaya = "डुम्सुन्", surface = "उम्स्",
    itMarkers = setOf(ItMarker.DIT, ItMarker.N),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("02.0051", "पा", "पुंस्", "पुरुष", setOf(Linga.PUMS), stem = "प्"),
    ),
)
