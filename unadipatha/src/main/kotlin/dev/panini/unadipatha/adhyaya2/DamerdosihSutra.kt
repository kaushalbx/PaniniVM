package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.70 दमेर्डोसिः: दोस्. */
object DamerdosihSutra : UnadiShabdaSutra(
    number = "2.70", text = "दमेर्डोसिः", pratyaya = "डोसि", surface = "ओस्",
    itMarkers = setOf(ItMarker.DIT),
    note = "डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("04.0100", "दम्", "दोस्", "भुजा", setOf(Linga.PUMS), stem = "द्"),
    ),
)
