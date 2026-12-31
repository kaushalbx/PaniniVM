package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.200 वृङ्शीङ्भ्यां रूपस्वाङ्गयोः पुट् च: वर्पस्, शेपस्. */
object VrnshinbhyamRupasvangayohPutCaSutra : UnadiShabdaSutra(
    number = "4.200", text = "वृङ्शीङ्भ्यां रूपस्वाङ्गयोः पुट् च", pratyaya = "असुन्", surface = "पस्",
    itMarkers = setOf(ItMarker.N),
    note = "रूप और अंग अर्थ में प्रत्यय को पुट् आगम होता है।",
    words = listOf(
        UnadiWord("09.0045", "वृ", "वर्पस्", "रूप", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0026", "शी", "शेपस्", "गुह्य अंग", setOf(Linga.NAPUMSAKA)),
    ),
)
