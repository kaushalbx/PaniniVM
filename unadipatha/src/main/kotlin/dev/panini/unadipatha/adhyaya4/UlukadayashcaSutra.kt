package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.41 उलूकादयश्च: उलूक, वावदूक, भल्लूक, शम्बूक. */
object UlukadayashcaSutra : UnadiShabdaSutra(
    number = "4.41", text = "उलूकादयश्च", pratyaya = "ऊक", surface = "ऊक",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0564", "वल्", "उलूक", "उल्लू", setOf(Linga.PUMS), stem = "उल्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1164", "वद्", "वावदूक", "वक्ता", setOf(Linga.PUMS), stem = "वावद्"),
        UnadiWord("01.0569", "भल्ल्", "भल्लूक", "भालू", setOf(Linga.PUMS)),
        UnadiWord("04.0098", "शम्", "शम्बूक", "सीप", setOf(Linga.PUMS), stem = "शम्ब्"),
    ),
)
