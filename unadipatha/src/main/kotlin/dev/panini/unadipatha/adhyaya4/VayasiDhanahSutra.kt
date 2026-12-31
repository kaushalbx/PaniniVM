package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.228 वयसि धाञः: वयोधस्. */
object VayasiDhanahSutra : UnadiShabdaSutra(
    number = "4.228", text = "वयसि धाञः", pratyaya = "असि", surface = "अस्",
    itMarkers = setOf(ItMarker.DIT),
    note = "वयस् उपपद रहते।",
    words = listOf(
        UnadiWord("03.0011", "धा", "वयोधस्", "युवा", setOf(Linga.PUMS), stem = "ध्", before = "वयस्", udatta = 0),
    ),
)
