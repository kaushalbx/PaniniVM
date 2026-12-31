package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.35 गभीरगम्भीरौ: गभीर, गम्भीर. */
object GabhiragambhirauSutra : UnadiShabdaSutra(
    number = "4.35", text = "गभीरगम्भीरौ", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.N),
    note = "म् को भ् होता है और विकल्प से नुम्।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.1137", "गम्", "गभीर", "गहरा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "गभ्"),
        UnadiWord("01.1137", "गम्", "गम्भीर", "गहरा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "गम्भ्"),
    ),
)
