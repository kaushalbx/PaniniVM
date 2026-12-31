package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.119 चक्षेः शिच्च: चक्षुस्. */
object CakshehShiccaSutra : UnadiShabdaSutra(
    number = "2.119", text = "चक्षेः शिच्च", pratyaya = "उसि", surface = "उस्",
    itMarkers = setOf(ItMarker.SH, ItMarker.N),
    note = "शित् होने से सार्वधातुक है, अतः चक्ष् को ख्या आदेश नहीं होता।",
    words = listOf(
        UnadiWord("02.0007", "चक्ष्", "चक्षुस्", "आँख", setOf(Linga.NAPUMSAKA)),
    ),
)
