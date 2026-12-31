package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.154 असिसञ्जिभ्यां क्थिन्: अस्थि, सक्थि. */
object AsisanjibhyamKthinSutra : UnadiShabdaSutra(
    number = "3.154", text = "असिसञ्जिभ्यां क्थिन्", pratyaya = "क्थिन्", surface = "थि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("04.0106", "अस्", "अस्थि", "हड्डी", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1142", "सञ्ज्", "सक्थि", "जाँघ", setOf(Linga.NAPUMSAKA), stem = "सज्"),
    ),
)
