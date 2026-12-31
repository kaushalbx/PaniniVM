package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.148 इष्यशिभ्यां तकन्: इष्टका, अष्टका. */
object IshyashibhyamTakanSutra : UnadiShabdaSutra(
    number = "3.148", text = "इष्यशिभ्यां तकन्", pratyaya = "तकन्", surface = "तक",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("06.0078", "इष्", "इष्टका", "ईंट", setOf(Linga.STRI), stem = "इष्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("05.0020", "अश्", "अष्टका", "अष्टका", setOf(Linga.STRI)),
    ),
)
