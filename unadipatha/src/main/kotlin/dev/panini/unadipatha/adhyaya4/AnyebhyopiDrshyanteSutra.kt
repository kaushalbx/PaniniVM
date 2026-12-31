package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.105 अन्येभ्योऽपि दृश्यन्ते: पेत्व, भृश. */
object AnyebhyopiDrshyanteSutra : UnadiShabdaSutra(
    number = "4.105", text = "अन्येभ्योऽपि दृश्यन्ते", pratyaya = "इत्वन्, त्वन्, त्नण्, क्निन्, शक्, स्य, ढ, डट्, आटच्", surface = "त्व",
    itMarkers = setOf(ItMarker.N),
    note = "अन्य धातुओं से भी ये प्रत्यय देखे जाते हैं।",
    words = listOf(
        UnadiWord("01.1074", "पा", "पेत्व", "अमृत", setOf(Linga.NAPUMSAKA), stem = "पे"),
        UnadiWord("01.1045", "भृ", "भृश", "अत्यन्त", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), affix = UnadiRootPratyaya("शक्", "श", setOf(ItMarker.KIT))),
    ),
)
