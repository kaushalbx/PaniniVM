package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.231 पुरूरवाः: पुरूरवस्. */
object PururavahSutra : UnadiShabdaSutra(
    number = "4.231", text = "पुरूरवाः", pratyaya = "असि", surface = "अस्",
    note = "पुरु शब्द को दीर्घ होता है।",
    nipatita = true,
    words = listOf(
        UnadiWord("02.0028", "रु", "पुरूरवस्", "पुरूरवा", setOf(Linga.PUMS), before = "पुरू"),
    ),
)
