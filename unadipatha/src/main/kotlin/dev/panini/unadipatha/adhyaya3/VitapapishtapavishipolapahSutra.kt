package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.145 विटपपिष्टपविशिपोलपाः: विटप, पिष्टप, विशिप, उलप. */
object VitapapishtapavishipolapahSutra : UnadiShabdaSutra(
    number = "3.145", text = "विटपपिष्टपविशिपोलपाः", pratyaya = "कप", surface = "अप",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0354", "विट्", "विटप", "शाखा", setOf(Linga.PUMS)),
        UnadiWord("06.0160", "विश्", "पिष्टप", "लोक", setOf(Linga.NAPUMSAKA), stem = "पिष्", surface = "टप"),
        UnadiWord("06.0160", "विश्", "विशिप", "मन्दिर", setOf(Linga.NAPUMSAKA), surface = "इप"),
        UnadiWord("01.0564", "वल्", "उलप", "कोमल घास", setOf(Linga.NAPUMSAKA), stem = "उल्"),
    ),
)
