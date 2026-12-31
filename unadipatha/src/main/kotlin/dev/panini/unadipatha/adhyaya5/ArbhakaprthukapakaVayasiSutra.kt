package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.53 अर्भकपृथुकपाका वयसि: अर्भक, पृथुक, पाक. */
object ArbhakaprthukapakaVayasiSutra : UnadiShabdaSutra(
    number = "5.53", text = "अर्भकपृथुकपाका वयसि", pratyaya = "वुन्, कुकन्, कन्", surface = "अक",
    itMarkers = setOf(ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("04.0160", "ऋध्", "अर्भक", "बालक", setOf(Linga.PUMS), stem = "ऋभ्"),
        UnadiWord("01.0869", "प्रथ्", "पृथुक", "बालक", setOf(Linga.PUMS), stem = "पृथ्", affix = UnadiRootPratyaya("कुकन्", "उक", setOf(ItMarker.KIT, ItMarker.N))),
        UnadiWord("01.1074", "पा", "पाक", "बालक", setOf(Linga.PUMS), affix = UnadiRootPratyaya("कन्", "क", setOf(ItMarker.N))),
    ),
)
