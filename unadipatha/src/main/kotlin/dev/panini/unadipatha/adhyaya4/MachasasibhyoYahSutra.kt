package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.109 माछाससिभ्यो यः: माया, छाया, सस्य, सव्य. */
object MachasasibhyoYahSutra : UnadiShabdaSutra(
    number = "4.109", text = "माछाससिभ्यो यः", pratyaya = "य", surface = "य",
    words = listOf(
        UnadiWord("02.0057", "मा", "माया", "माया", setOf(Linga.STRI)),
        UnadiWord("04.0041", "छो", "छाया", "छाया", setOf(Linga.STRI), stem = "छा"),
        UnadiWord("02.0073", "सस्", "सस्य", "धान्य", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0001", "सु", "सव्य", "बायाँ", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "सव्"),
    ),
)
