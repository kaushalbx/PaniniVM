package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.182 पदिप्रथिभ्यां नित्: पत्ति, प्रथिति. */
object PadiprathibhyamNitSutra : UnadiShabdaSutra(
    number = "4.182", text = "पदिप्रथिभ्यां नित्", pratyaya = "ति", surface = "ति",
    itMarkers = setOf(ItMarker.N),
    note = "ग्रह् आदि होने से प्रथ् को इट् होता है।",
    words = listOf(
        UnadiWord("04.0065", "पद्", "पत्ति", "पैदल", setOf(Linga.PUMS)),
        UnadiWord("01.0869", "प्रथ्", "प्रथिति", "प्रसिद्धि", setOf(Linga.STRI), surface = "इति"),
    ),
)
