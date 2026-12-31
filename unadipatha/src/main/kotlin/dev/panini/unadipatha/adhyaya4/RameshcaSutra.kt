package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.213 रमेश्च: रंहस्. */
object RameshcaSutra : UnadiShabdaSutra(
    number = "4.213", text = "रमेश्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को हुक् आगम होता है।",
    words = listOf(
        UnadiWord("01.0953", "रम्", "रंहस्", "वेग", setOf(Linga.NAPUMSAKA), stem = "रंह्"),
    ),
)
