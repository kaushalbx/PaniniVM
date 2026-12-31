package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.30 कॄशॄपॄकटिपटिशौटिभ्य ईरन्: करीर, शरीर, परीर, कटीर. */
object KrshrprkatipatishautibhyaIranSutra : UnadiShabdaSutra(
    number = "4.30", text = "कॄशॄपॄकटिपटिशौटिभ्य ईरन्", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "करीर", "बाँस का अंकुर", setOf(Linga.PUMS)),
        UnadiWord("09.0015", "शॄ", "शरीर", "देह", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0004", "पॄ", "परीर", "फल", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0331", "कट्", "कटीर", "गुफा, जघन", setOf(Linga.PUMS)),
        UnadiWord("01.0333", "पट्", "पटीर", "चन्दन", setOf(Linga.PUMS)),
        UnadiWord("01.0325", "शौट्", "शौटीर", "त्यागी, वीर", setOf(Linga.PUMS)),
    ),
)
