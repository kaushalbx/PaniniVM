package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.93 हृश्याभ्यामितन्: हरित, श्येत. */
object HrshyabhyamitanSutra : UnadiShabdaSutra(
    number = "3.93", text = "हृश्याभ्यामितन्", pratyaya = "इतन्", surface = "इत",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1046", "हृ", "हरित", "हरा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.1118", "श्यै", "श्येत", "सफेद", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "श्या"),
    ),
)
