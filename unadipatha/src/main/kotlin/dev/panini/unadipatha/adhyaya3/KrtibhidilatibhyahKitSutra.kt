package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.147 कृतिभिदिलतिभ्यः कित्: कृत्तिका, भित्तिका, लत्तिका. */
object KrtibhidilatibhyahKitSutra : UnadiShabdaSutra(
    number = "3.147", text = "कृतिभिदिलतिभ्यः कित्", pratyaya = "तिकन्", surface = "तिक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("06.0171", "कृत्", "कृत्तिका", "कृत्तिका", setOf(Linga.STRI)),
        UnadiWord("07.0002", "भिद्", "भित्तिका", "भीत", setOf(Linga.STRI)),
        UnadiWord(null, "लत्", "लत्तिका", "गोह", setOf(Linga.STRI)),
    ),
)
