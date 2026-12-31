package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.119 इगुपधात्कित्: कृषि, ऋषि, शुचि, लिपि. */
object IgupadhatkitSutra : UnadiShabdaSutra(
    number = "4.119", text = "इगुपधात्कित्", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "इक् उपधा वाली धातुओं से।",
    words = listOf(
        UnadiWord("01.1145", "कृष्", "कृषि", "खेती", setOf(Linga.STRI)),
        UnadiWord("06.0007", "ऋष्", "ऋषि", "ऋषि", setOf(Linga.PUMS)),
        UnadiWord("01.0210", "शुच्", "शुचि", "शुद्ध, अग्नि", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("06.0169", "लिप्", "लिपि", "लिपि", setOf(Linga.STRI)),
        UnadiWord("06.0169", "लिप्", "लिबि", "लिपि", setOf(Linga.STRI), stem = "लिब्"),
        UnadiWord("01.0605", "तूल्", "तूलि", "कूची", setOf(Linga.STRI)),
    ),
)
