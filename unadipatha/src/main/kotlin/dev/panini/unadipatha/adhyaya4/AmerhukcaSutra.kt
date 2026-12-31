package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.212 अमेर्हुक्च: अंहस्. */
object AmerhukcaSutra : UnadiShabdaSutra(
    number = "4.212", text = "अमेर्हुक्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को हुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.0536", "अम्", "अंहस्", "पाप", setOf(Linga.NAPUMSAKA), stem = "अंह्"),
    ),
)
