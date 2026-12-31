package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.98 नञि च नन्देः: ननान्दृ, ननन्दृ. */
object NaniCaNandehSutra : UnadiShabdaSutra(
    number = "2.98", text = "नञि च नन्देः", pratyaya = "ऋन्", surface = "ऋ",
    itMarkers = setOf(ItMarker.N),
    note = "नञ् उपपद रहते वृद्धि भी होती है।",
    words = listOf(
        UnadiWord("01.0070", "नन्द्", "ननान्दृ", "ननद", setOf(Linga.STRI), stem = "नान्द्", before = "न"),
        UnadiWord("01.0070", "नन्द्", "ननन्दृ", "ननद", setOf(Linga.STRI), before = "न"),
    ),
)
