package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.15 पिनाकादयश्च: पिनाक, तडाक. */
object PinakadayashcaSutra : UnadiShabdaSutra(
    number = "4.15", text = "पिनाकादयश्च", pratyaya = "आक", surface = "आक",
    nipatita = true,
    words = listOf(
        UnadiWord("02.0051", "पा", "पिनाक", "शिव का धनुष, त्रिशूल", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "पिन्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("10.0064", "तड्", "तडाक", "तालाब", setOf(Linga.PUMS), stem = "तड्"),
    ),
)
