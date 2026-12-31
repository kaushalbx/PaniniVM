package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.78 सर्तेर्दुक् च: सृदाकु. */
object SarterdukCaSutra : UnadiShabdaSutra(
    number = "3.78", text = "सर्तेर्दुक् च", pratyaya = "काकु", surface = "आकु",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु को दुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सृदाकु", "वायु, नदी", setOf(Linga.PUMS, Linga.STRI), stem = "सृद्"),
    ),
)
