package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.83 धृषेर्धिष् च संज्ञायाम्: धिषण, धिषणा. */
object DhrsherdhishCaSamjnayamSutra : UnadiShabdaSutra(
    number = "2.83", text = "धृषेर्धिष् च संज्ञायाम्", pratyaya = "क्यु", surface = "अन",
    itMarkers = setOf(ItMarker.KIT),
    note = "धृष् को धिष् आदेश होता है।",
    words = listOf(
        UnadiWord("05.0025", "धृष्", "धिषण", "बृहस्पति", setOf(Linga.PUMS), stem = "धिष्"),
        UnadiWord("05.0025", "धृष्", "धिषणा", "बुद्धि", setOf(Linga.STRI), stem = "धिष्"),
    ),
)
