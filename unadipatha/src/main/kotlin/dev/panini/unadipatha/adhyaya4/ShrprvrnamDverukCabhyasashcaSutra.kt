package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.19 शॄपॄवृञां द्वेरुक् चाभ्यासश्च: शर्शरीक, पर्परीक, वर्वरीक. */
object ShrprvrnamDverukCabhyasashcaSutra : UnadiShabdaSutra(
    number = "4.19", text = "शॄपॄवृञां द्वेरुक् चाभ्यासश्च", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.N),
    note = "धातु को द्वित्व और अभ्यास को रुक् आगम होता है।",
    words = listOf(
        UnadiWord("09.0015", "शॄ", "शर्शरीक", "हिंसक", setOf(Linga.PUMS), stem = "शर्शॄ"),
        UnadiWord("03.0004", "पॄ", "पर्परीक", "सूर्य", setOf(Linga.PUMS), stem = "पर्पॄ"),
        UnadiWord("05.0008", "वृ", "वर्वरीक", "घुँघराले बालों वाला", setOf(Linga.PUMS), stem = "वर्वृ"),
    ),
)
