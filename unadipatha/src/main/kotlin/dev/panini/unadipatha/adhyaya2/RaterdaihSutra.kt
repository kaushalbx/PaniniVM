package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.67 रातेर्डैः: रै. */
object RaterdaihSutra : UnadiShabdaSutra(
    number = "2.67", text = "रातेर्डैः", pratyaya = "डै", surface = "ऐ",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("02.0052", "रा", "रै", "धन", setOf(Linga.PUMS), stem = "र्"),
    ),
)
