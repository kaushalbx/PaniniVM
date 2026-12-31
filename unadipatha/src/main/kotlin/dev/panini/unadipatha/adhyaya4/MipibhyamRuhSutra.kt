package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.101 मिपीभ्यां रुः: मेरु, पेरु, पारु. */
object MipibhyamRuhSutra : UnadiShabdaSutra(
    number = "4.101", text = "मिपीभ्यां रुः", pratyaya = "रु", surface = "रु",
    words = listOf(
        UnadiWord("05.0004", "मि", "मेरु", "मेरु", setOf(Linga.PUMS)),
        UnadiWord("04.0036", "पी", "पेरु", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("01.1074", "पा", "पारु", "सूर्य", setOf(Linga.PUMS)),
    ),
)
