package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.143 कुडिकम्प्योर्नलोपश्च: कुडि, कपि. */
object KudikampyornalopashcaSutra : UnadiShabdaSutra(
    number = "4.143", text = "कुडिकम्प्योर्नलोपश्च", pratyaya = "इ", surface = "इ",
    note = "धातु के न् का लोप होता है।",
    words = listOf(
        UnadiWord("01.0303", "कुण्ड्", "कुडि", "शरीर", setOf(Linga.PUMS), stem = "कुड्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("01.0435", "कम्प्", "कपि", "बन्दर", setOf(Linga.PUMS), stem = "कप्"),
    ),
)
