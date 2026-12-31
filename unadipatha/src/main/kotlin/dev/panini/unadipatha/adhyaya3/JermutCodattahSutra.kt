package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.91 जेर्मुट् चोदात्तः: जीमूत. */
object JermutCodattahSutra : UnadiShabdaSutra(
    number = "3.91", text = "जेर्मुट् चोदात्तः", pratyaya = "क्त", surface = "त",
    itMarkers = setOf(ItMarker.KIT),
    note = "प्रत्यय को मुट् और धातु को दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0642", "जि", "जीमूत", "मेघ", setOf(Linga.PUMS), stem = "जी", surface = "मूत"),
    ),
)
