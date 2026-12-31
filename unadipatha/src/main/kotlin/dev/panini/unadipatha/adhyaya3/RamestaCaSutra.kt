package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.14 रमेस्त च: रत्न. */
object RamestaCaSutra : UnadiShabdaSutra(
    number = "3.14", text = "रमेस्त च", pratyaya = "न", surface = "न",
    note = "धातु के म् को त् होता है।",
    words = listOf(
        UnadiWord("01.0953", "रम्", "रत्न", "रत्न", setOf(Linga.NAPUMSAKA), stem = "रत्"),
    ),
)
