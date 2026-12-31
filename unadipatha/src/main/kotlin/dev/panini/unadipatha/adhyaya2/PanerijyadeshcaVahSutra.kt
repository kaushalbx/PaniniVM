package dev.panini.unadipatha.adhyaya2

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.71 पणेरिज्यादेश्च वः: वणिज्. */
object PanerijyadeshcaVahSutra : UnadiShabdaSutra(
    number = "2.71", text = "पणेरिज्यादेश्च वः", pratyaya = "इजि", surface = "इज्",
    note = "आदि प् को व् होता है।",
    words = listOf(
        UnadiWord("01.0507", "पण्", "वणिज्", "व्यापारी", setOf(Linga.PUMS), stem = "वण्"),
    ),
)
