package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.153 हनिमशिभ्यां सिकन्: हंसिका, मक्षिका. */
object HanimashibhyamSikanSutra : UnadiShabdaSutra(
    number = "4.153", text = "हनिमशिभ्यां सिकन्", pratyaya = "सिकन्", surface = "सिक",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("02.0002", "हन्", "हंसिका", "हंसी", setOf(Linga.STRI)),
        UnadiWord("01.0825", "मश्", "मक्षिका", "मक्खी", setOf(Linga.STRI)),
    ),
)
