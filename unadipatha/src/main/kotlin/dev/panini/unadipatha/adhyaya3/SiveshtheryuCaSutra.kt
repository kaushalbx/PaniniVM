package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.9 सिवेष्ठेर्यू च: स्यून, स्योन. */
object SiveshtheryuCaSutra : UnadiShabdaSutra(
    number = "3.9", text = "सिवेष्ठेर्यू च", pratyaya = "न", surface = "न",
    note = "टि को यू आदेश होता है; केवल न प्रत्यय में ऊठ् और गुण होता है।",
    words = listOf(
        UnadiWord("04.0002", "सिव्", "स्यून", "सूर्य", setOf(Linga.PUMS), stem = "स्यू", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("04.0002", "सिव्", "स्योन", "सुखद", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "स्यो"),
    ),
)
