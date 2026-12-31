package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.68 अदेस्त्रिनिश्च: अत्त्रिन्, अत्त्रि. */
object AdestrinishcaSutra : UnadiShabdaSutra(
    number = "4.68", text = "अदेस्त्रिनिश्च", pratyaya = "त्रिन्", surface = "त्रिन्",
    note = "चकार से त्रिप् भी होता है।",
    words = listOf(
        UnadiWord("02.0001", "अद्", "अत्त्रिन्", "खाने वाला", setOf(Linga.PUMS)),
        UnadiWord("02.0001", "अद्", "अत्त्रि", "खाने वाला", setOf(Linga.PUMS), affix = UnadiRootPratyaya("त्रिप्", "त्रि", setOf(ItMarker.P))),
    ),
)
