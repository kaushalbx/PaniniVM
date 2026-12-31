package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.149 वेञः सर्वत्र: वेमन्. */
object VenahSarvatraSutra : UnadiShabdaSutra(
    number = "4.149", text = "वेञः सर्वत्र", pratyaya = "इमनिन्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    note = "वेद और लोक दोनों में।",
    words = listOf(
        UnadiWord("01.1161", "वे", "वेमन्", "करघे का दण्ड", setOf(Linga.PUMS, Linga.NAPUMSAKA), barred = setOf("6.1.45"), inferred = true),
    ),
)
