package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.38 अजिवृरीभ्यो निच्च: वेणु, वर्णु, रेणु. */
object AjivrribhyoNiccaSutra : UnadiShabdaSutra(
    number = "3.38", text = "अजिवृरीभ्यो निच्च", pratyaya = "णु", surface = "नु",
    itMarkers = setOf(ItMarker.N),
    note = "णु का ण् बना रहता है।",
    words = listOf(
        UnadiWord("01.0262", "अज्", "वेणु", "बाँस", setOf(Linga.PUMS), stem = "वी", surface = "णु"),
        UnadiWord("05.0008", "वृ", "वर्णु", "एक नद, एक देश", setOf(Linga.PUMS), surface = "णु"),
        UnadiWord("09.0035", "री", "रेणु", "धूल", setOf(Linga.PUMS, Linga.STRI), surface = "णु"),
    ),
)
