package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.117 अर्तिपॄवपियजितनिधनितपिभ्यो नित्: अरुस्, परुस्, वपुस्, यजुस्. */
object ArtiprvapiyajitanidhanitapibhyoNitSutra : UnadiShabdaSutra(
    number = "2.117", text = "अर्तिपॄवपियजितनिधनितपिभ्यो नित्", pratyaya = "उसि", surface = "उस्",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1086", "ऋ", "अरुस्", "घाव", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0004", "पॄ", "परुस्", "गाँठ", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1158", "वप्", "वपुस्", "शरीर", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1157", "यज्", "यजुस्", "यजुष्", setOf(Linga.NAPUMSAKA)),
        UnadiWord("08.0001", "तन्", "तनुस्", "शरीर", setOf(Linga.NAPUMSAKA)),
        UnadiWord("03.0024", "धन्", "धनुस्", "धनुष", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1140", "तप्", "तपुस्", "सूर्य, अग्नि, शत्रु", setOf(Linga.PUMS)),
    ),
)
