package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.88 अर्तेर्गुणः शुट् च: अर्शसान. */
object ArtergunahShutCaSutra : UnadiShabdaSutra(
    number = "2.88", text = "अर्तेर्गुणः शुट् च", pratyaya = "असानच्", surface = "शसान",
    itMarkers = setOf(ItMarker.CIT),
    note = "धातु को गुण और प्रत्यय को शुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "अर्शसान", "अग्नि", setOf(Linga.PUMS)),
    ),
)
