package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.122 कॄगॄशॄवृञ्चतिभ्यः ष्वरच्: कर्वर, गर्वर, शर्वरी, वर्वर. */
object KrgrshrvrncatibhyahShvaracSutra : UnadiShabdaSutra(
    number = "2.122", text = "कॄगॄशॄवृञ्चतिभ्यः ष्वरच्", pratyaya = "ष्वरच्", surface = "वर",
    itMarkers = setOf(ItMarker.SH, ItMarker.CIT),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "कर्वर", "बाघ, राक्षस", setOf(Linga.PUMS)),
        UnadiWord("06.0146", "गॄ", "गर्वर", "अहंकारी", setOf(Linga.PUMS)),
        UnadiWord("09.0015", "शॄ", "शर्वरी", "रात", setOf(Linga.STRI)),
        UnadiWord("05.0008", "वृ", "वर्वर", "असभ्य जन", setOf(Linga.PUMS)),
        UnadiWord("01.1003", "चत्", "चत्वर", "चौराहा", setOf(Linga.NAPUMSAKA)),
    ),
)
