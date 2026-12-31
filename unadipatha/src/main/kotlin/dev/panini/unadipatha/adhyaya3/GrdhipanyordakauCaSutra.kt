package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.69 गृधिपण्योर्दकौ च: गृत्स, पक्ष. */
object GrdhipanyordakauCaSutra : UnadiShabdaSutra(
    number = "3.69", text = "गृधिपण्योर्दकौ च", pratyaya = "स", surface = "स",
    itMarkers = setOf(ItMarker.KIT),
    note = "गृध् के अन्त्य को द् और पण् के अन्त्य को क् होता है।",
    words = listOf(
        UnadiWord("04.0161", "गृध्", "गृत्स", "कामदेव", setOf(Linga.PUMS), stem = "गृद्"),
        UnadiWord("01.0507", "पण्", "पक्ष", "पंख", setOf(Linga.PUMS), stem = "पक्"),
    ),
)
