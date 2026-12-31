package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.223 नञि हन एह च: अनेहस्. */
object NaniHanaEhaCaSutra : UnadiShabdaSutra(
    number = "4.223", text = "नञि हन एह च", pratyaya = "असि", surface = "अस्",
    note = "नञ् उपपद रहते हन् को एह् आदेश होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "अनेहस्", "काल", setOf(Linga.PUMS), stem = "एह्", before = "अन्"),
    ),
)
