package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.79 वृतेर्वृद्धिश्च: वार्ताकु, वार्ताक. */
object VrtervrddhishcaSutra : UnadiShabdaSutra(
    number = "3.79", text = "वृतेर्वृद्धिश्च", pratyaya = "काकु", surface = "आकु",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु को वृद्धि होती है।",
    words = listOf(
        UnadiWord("01.0862", "वृत्", "वार्ताकु", "बैंगन", setOf(Linga.STRI), stem = "वार्त्"),
        UnadiWord("01.0862", "वृत्", "वार्ताक", "बैंगन", setOf(Linga.NAPUMSAKA), stem = "वार्त्", surface = "आक"),
    ),
)
