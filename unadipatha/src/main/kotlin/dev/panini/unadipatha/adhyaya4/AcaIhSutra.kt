package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.138 अच इः: रवि, पवि, तरि, कवि. */
object AcaIhSutra : UnadiShabdaSutra(
    number = "4.138", text = "अच इः", pratyaya = "इ", surface = "इ",
    words = listOf(
        UnadiWord("02.0028", "रु", "रवि", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("09.0014", "पू", "पवि", "वज्र", setOf(Linga.PUMS)),
        UnadiWord("01.1124", "तॄ", "तरि", "नाव", setOf(Linga.STRI)),
        UnadiWord("02.0037", "कु", "कवि", "कवि", setOf(Linga.PUMS)),
        UnadiWord("01.1086", "ऋ", "अरि", "शत्रु", setOf(Linga.PUMS)),
        UnadiWord("01.0593", "अल्", "अलि", "भौंरा", setOf(Linga.PUMS)),
    ),
)
