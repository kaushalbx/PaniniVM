package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.116 प्र ईरशदोस्तुट् च: प्रेर्त्वन्, प्रशत्त्वन्. */
object PraIrashadostutCaSutra : UnadiShabdaSutra(
    number = "4.116", text = "प्र ईरशदोस्तुट् च", pratyaya = "क्वनिप्", surface = "वन्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.P),
    note = "प्र उपपद रहते प्रत्यय को तुट् आगम होता है।",
    words = listOf(
        UnadiWord("02.0008", "ईर्", "प्रेर्त्वन्", "समुद्र", setOf(Linga.PUMS), surface = "त्वन्", before = "प्र"),
        UnadiWord("01.0991", "शद्", "प्रशत्त्वन्", "समुद्र", setOf(Linga.PUMS), stem = "शत्", surface = "त्वन्", before = "प्र"),
    ),
)
