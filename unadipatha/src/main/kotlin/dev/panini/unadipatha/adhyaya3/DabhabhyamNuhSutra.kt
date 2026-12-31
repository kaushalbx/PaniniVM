package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.32 दाभाभ्यां नुः: दानु, भानु. */
object DabhabhyamNuhSutra : UnadiShabdaSutra(
    number = "3.32", text = "दाभाभ्यां नुः", pratyaya = "नु", surface = "नु",
    words = listOf(
        UnadiWord("03.0010", "दा", "दानु", "दाता", setOf(Linga.PUMS)),
        UnadiWord("02.0046", "भा", "भानु", "सूर्य", setOf(Linga.PUMS)),
    ),
)
