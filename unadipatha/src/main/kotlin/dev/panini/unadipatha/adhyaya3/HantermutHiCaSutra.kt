package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.129 हन्तेर्मुट् हि च: हेमन्त. */
object HantermutHiCaSutra : UnadiShabdaSutra(
    number = "3.129", text = "हन्तेर्मुट् हि च", pratyaya = "झच्", surface = "अन्त",
    itMarkers = setOf(ItMarker.CIT, ItMarker.SH),
    note = "हन् को हि आदेश और प्रत्यय को मुट् आगम होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "हेमन्त", "हेमन्त", setOf(Linga.PUMS), stem = "हि", surface = "मन्त"),
    ),
)
