package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.31 वशेः कित्: वशीर. */
object VashehKitSutra : UnadiShabdaSutra(
    number = "4.31", text = "वशेः कित्", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "बाहुलक से संप्रसारण नहीं होता।",
    words = listOf(
        UnadiWord("02.0075", "वश्", "वशीर", "गजपिप्पली", setOf(Linga.NAPUMSAKA), stem = "वश्", barred = setOf("6.1.16"), inferred = true),
    ),
)
