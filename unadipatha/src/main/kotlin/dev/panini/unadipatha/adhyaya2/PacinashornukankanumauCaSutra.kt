package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.31 पचिनशोर्णुकन्कनुमौ च: पाकुक, नंशुक. */
object PacinashornukankanumauCaSutra : UnadiShabdaSutra(
    number = "2.31", text = "पचिनशोर्णुकन्कनुमौ च", pratyaya = "णुकन्, कनुम्", surface = "उक",
    itMarkers = setOf(ItMarker.N),
    note = "पच् से णुकन् और च् को क्, नश् से कनुम् और नुम् होता है।",
    words = listOf(
        UnadiWord("01.1151", "पच्", "पाकुक", "रसोइया", setOf(Linga.PUMS), stem = "पाक्"),
        UnadiWord("04.0091", "नश्", "नंशुक", "नष्ट होने वाला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "नंश्", affix = UnadiRootPratyaya("कनुम्", "उक", setOf(ItMarker.KIT))),
    ),
)
