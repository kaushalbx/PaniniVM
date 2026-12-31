package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.201 स्रुरीभ्यां तुट् च: स्रोतस्, रेतस्. */
object SruribhyamTutCaSutra : UnadiShabdaSutra(
    number = "4.201", text = "स्रुरीभ्यां तुट् च", pratyaya = "असुन्", surface = "तस्",
    itMarkers = setOf(ItMarker.N),
    note = "प्रत्यय को तुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.1090", "स्रु", "स्रोतस्", "धारा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("09.0035", "री", "रेतस्", "वीर्य", setOf(Linga.NAPUMSAKA)),
    ),
)
