package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.50 भुवो झिच्: भवन्ति, अवन्ति, वदन्ति. */
object BhuvoJhicSutra : UnadiShabdaSutra(
    number = "3.50", text = "भुवो झिच्", pratyaya = "झिच्", surface = "अन्ति",
    itMarkers = setOf(ItMarker.CIT),
    note = "झ् को अन्त् आदेश ७.१.३ से होता है।",
    words = listOf(
        UnadiWord("01.0001", "भू", "भवन्ति", "वर्तमान काल", setOf(Linga.PUMS)),
        UnadiWord("01.0684", "अव्", "अवन्ति", "एक देश", setOf(Linga.PUMS)),
        UnadiWord("01.1164", "वद्", "वदन्ति", "कथा", setOf(Linga.STRI)),
    ),
)
