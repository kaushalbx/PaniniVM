package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.82 कॄपॄवृजिमन्दिनिधाञः क्युः: किरण, पुरण, वृजन, मन्दन. */
object KrprvrjimandinidhanahKyuhSutra : UnadiShabdaSutra(
    number = "2.82", text = "कॄपॄवृजिमन्दिनिधाञः क्युः", pratyaya = "क्यु", surface = "अन",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("06.0145", "कॄ", "किरण", "किरण", setOf(Linga.PUMS), stem = "किर्"),
        UnadiWord("03.0004", "पॄ", "पुरण", "समुद्र", setOf(Linga.PUMS), stem = "पुर्"),
        UnadiWord("07.0024", "वृज्", "वृजन", "अन्तरिक्ष", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0013", "मन्द्", "मन्दन", "स्तोत्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0011", "धा", "निधन", "मृत्यु", setOf(Linga.NAPUMSAKA), stem = "ध्", before = "नि"),
    ),
)
