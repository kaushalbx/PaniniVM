package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.14 बलाकादयश्च: बलाका, शलाका, पताका. */
object BalakadayashcaSutra : UnadiShabdaSutra(
    number = "4.14", text = "बलाकादयश्च", pratyaya = "आक", surface = "आक",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0974", "बल्", "बलाका", "बगुली", setOf(Linga.STRI)),
        UnadiWord("01.0563", "शल्", "शलाका", "सलाई", setOf(Linga.STRI)),
        UnadiWord("01.0979", "पत्", "पताका", "झंडा", setOf(Linga.STRI)),
    ),
)
