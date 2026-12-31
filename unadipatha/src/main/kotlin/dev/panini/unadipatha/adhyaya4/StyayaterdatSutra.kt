package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.165 स्त्यायतेर्डट्: स्त्री. */
object StyayaterdatSutra : UnadiShabdaSutra(
    number = "4.165", text = "स्त्यायतेर्डट्", pratyaya = "डट्", surface = "र",
    itMarkers = setOf(ItMarker.DIT, ItMarker.T),
    note = "डित् होने से टि का और फिर य् का लोप होता है।",
    words = listOf(
        UnadiWord("01.1058", "स्त्यै", "स्त्री", "स्त्री", setOf(Linga.STRI), stem = "स्त्य्", barred = setOf("6.4.143"), inferred = true),
    ),
)
