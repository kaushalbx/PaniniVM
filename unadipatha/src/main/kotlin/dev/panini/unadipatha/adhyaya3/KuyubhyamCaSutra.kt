package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.27 कुयुभ्यां च: कूप, यूप. */
object KuyubhyamCaSutra : UnadiShabdaSutra(
    number = "3.27", text = "कुयुभ्यां च", pratyaya = "प", surface = "प",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के उकार को दीर्घ होता है।",
    words = listOf(
        UnadiWord("02.0037", "कु", "कूप", "कुआँ", setOf(Linga.PUMS), stem = "कू"),
        UnadiWord("02.0027", "यु", "यूप", "यज्ञ का खम्भा", setOf(Linga.PUMS), stem = "यू"),
    ),
)
