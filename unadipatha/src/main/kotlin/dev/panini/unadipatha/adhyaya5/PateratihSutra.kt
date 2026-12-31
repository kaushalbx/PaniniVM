package dev.panini.unadipatha.adhyaya5

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.5 पातेरतिः: पाति, सम्पाति. */
object PateratihSutra : UnadiShabdaSutra(
    number = "5.5", text = "पातेरतिः", pratyaya = "अति", surface = "अति",
    words = listOf(
        UnadiWord("02.0051", "पा", "पाति", "स्वामी", setOf(Linga.PUMS)),
        UnadiWord("01.0979", "पत्", "सम्पाति", "पक्षिराज", setOf(Linga.PUMS), stem = "पात्", surface = "इ", before = "सम्"),
    ),
)
