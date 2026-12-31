package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.21 भुजिमृङ्भ्याम् युक्त्युकौ: भुज्यु, मृत्यु. */
object BhujimrnbhyamYuktyukauSutra : UnadiShabdaSutra(
    number = "3.21", text = "भुजिमृङ्भ्याम् युक्त्युकौ", pratyaya = "युक्, त्युक्", surface = "यु",
    itMarkers = setOf(ItMarker.KIT),
    note = "मृ से त्युक् होता है।",
    words = listOf(
        UnadiWord("07.0017", "भुज्", "भुज्यु", "पात्र", setOf(Linga.PUMS)),
        UnadiWord("06.0139", "मृ", "मृत्यु", "मौत", setOf(Linga.PUMS), affix = UnadiRootPratyaya("त्युक्", "त्यु", setOf(ItMarker.KIT))),
    ),
)
