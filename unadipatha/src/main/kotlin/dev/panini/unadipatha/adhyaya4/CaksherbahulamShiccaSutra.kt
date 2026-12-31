package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.232 चक्षेर्बहुलं शिच्च: नृचक्षस्. */
object CaksherbahulamShiccaSutra : UnadiShabdaSutra(
    number = "4.232", text = "चक्षेर्बहुलं शिच्च", pratyaya = "असि", surface = "अस्",
    itMarkers = setOf(ItMarker.SH),
    note = "शित् होने से ख्या आदेश नहीं होता।",
    words = listOf(
        UnadiWord("02.0007", "चक्ष्", "नृचक्षस्", "राक्षस, मनुष्यों को देखने वाला", setOf(Linga.PUMS), before = "नृ"),
    ),
)
