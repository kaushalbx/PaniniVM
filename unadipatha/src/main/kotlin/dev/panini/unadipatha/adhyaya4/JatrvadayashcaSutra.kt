package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.102 जत्र्वादयश्च: जत्रु, अश्रु. */
object JatrvadayashcaSutra : UnadiShabdaSutra(
    number = "4.102", text = "जत्र्वादयश्च", pratyaya = "रु", surface = "रु",
    nipatita = true,
    words = listOf(
        UnadiWord("04.0044", "जन्", "जत्रु", "हँसली", setOf(Linga.NAPUMSAKA), stem = "जत्"),
        UnadiWord("05.0020", "अश्", "अश्रु", "आँसू", setOf(Linga.NAPUMSAKA)),
    ),
)
