package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.184 कॄतॄकृपिभ्यः कीटन्: किरीट, तिरीट, कृपीट. */
object KrtrkrpibhyahKitanSutra : UnadiShabdaSutra(
    number = "4.184", text = "कॄतॄकृपिभ्यः कीटन्", pratyaya = "कीटन्", surface = "ईट",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "किरीट", "मुकुट", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "किर्"),
        UnadiWord("01.1124", "तॄ", "तिरीट", "सोना", setOf(Linga.NAPUMSAKA), stem = "तिर्"),
        UnadiWord("01.0866", "कृप्", "कृपीट", "पेट, जल", setOf(Linga.NAPUMSAKA), stem = "कृप्", barred = setOf("8.2.18"), inferred = true),
    ),
)
