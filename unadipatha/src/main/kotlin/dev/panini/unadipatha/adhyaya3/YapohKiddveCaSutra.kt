package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.159 यापोः किद्द्वे च: ययी, पपी. */
object YapohKiddveCaSutra : UnadiShabdaSutra(
    number = "3.159", text = "यापोः किद्द्वे च", pratyaya = "ई", surface = "ई",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु को द्वित्व होता है।",
    words = listOf(
        UnadiWord("02.0044", "या", "ययी", "घोड़ा", setOf(Linga.PUMS), stem = "यय्"),
        UnadiWord("01.1074", "पा", "पपी", "चन्द्र, सूर्य", setOf(Linga.PUMS), stem = "पप्"),
    ),
)
