package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.28 श्मनि श्रयतेर्डुन्: श्मश्रु. */
object ShmaniShrayaterdunSutra : UnadiShabdaSutra(
    number = "5.28", text = "श्मनि श्रयतेर्डुन्", pratyaya = "डुन्", surface = "उ",
    itMarkers = setOf(ItMarker.DIT, ItMarker.N),
    note = "श्मन् उपपद रहते; डित् होने से टि का लोप होता है।",
    words = listOf(
        UnadiWord("01.1044", "श्रि", "श्मश्रु", "दाढ़ी-मूँछ", setOf(Linga.NAPUMSAKA), stem = "श्र्", before = "श्म"),
    ),
)
