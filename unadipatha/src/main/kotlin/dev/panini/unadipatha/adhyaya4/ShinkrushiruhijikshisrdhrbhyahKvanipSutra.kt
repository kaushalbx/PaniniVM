package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.113 शीङ्क्रुशिरुहिजिक्षिसृधृभ्यः क्वनिप्: शीवन्, क्रुश्वन्, रुह्वन्, जित्वन्. */
object ShinkrushiruhijikshisrdhrbhyahKvanipSutra : UnadiShabdaSutra(
    number = "4.113", text = "शीङ्क्रुशिरुहिजिक्षिसृधृभ्यः क्वनिप्", pratyaya = "क्वनिप्", surface = "वन्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.P),
    note = "ह्रस्वान्त धातु को तुक् ६.१.७१ से होता है।",
    words = listOf(
        UnadiWord("02.0026", "शी", "शीवन्", "अजगर", setOf(Linga.PUMS)),
        UnadiWord("01.0992", "क्रुश्", "क्रुश्वन्", "सियार", setOf(Linga.PUMS)),
        UnadiWord("01.0995", "रुह्", "रुह्वन्", "वृक्ष", setOf(Linga.PUMS)),
        UnadiWord("01.0642", "जि", "जित्वन्", "विजेता", setOf(Linga.PUMS), stem = "जित्"),
        UnadiWord("01.0269", "क्षि", "क्षित्वन्", "वायु", setOf(Linga.PUMS), stem = "क्षित्"),
        UnadiWord("01.1085", "सृ", "सृत्वन्", "प्रजापति", setOf(Linga.PUMS), stem = "सृत्"),
        UnadiWord("01.1047", "धृ", "धृत्वन्", "विष्णु", setOf(Linga.PUMS), stem = "धृत्"),
    ),
)
