package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.152 सातिभ्यां मनिन्मनिणौ: सामन्, आत्मन्. */
object SatibhyamManinmaninauSutra : UnadiShabdaSutra(
    number = "4.152", text = "सातिभ्यां मनिन्मनिणौ", pratyaya = "मनिन्, मनिण्", surface = "मन्",
    itMarkers = setOf(ItMarker.N),
    note = "अत् से मनिण् होता है।",
    words = listOf(
        UnadiWord("04.0042", "सो", "सामन्", "साम", setOf(Linga.NAPUMSAKA), stem = "सा"),
        UnadiWord("01.0038", "अत्", "आत्मन्", "आत्मा", setOf(Linga.PUMS), affix = UnadiRootPratyaya("मनिण्", "मन्", setOf(ItMarker.NIT))),
    ),
)
