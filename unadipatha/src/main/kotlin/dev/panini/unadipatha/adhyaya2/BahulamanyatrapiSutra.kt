package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.38 बहुलमन्यत्रापि: कुहक, कृतक. */
object BahulamanyatrapiSutra : UnadiShabdaSutra(
    number = "2.38", text = "बहुलमन्यत्रापि", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "अन्य धातुओं से भी बहुल होता है।",
    words = listOf(
        UnadiWord("10.0443", "कुह", "कुहक", "ठग", setOf(Linga.PUMS), stem = "कुह्"),
        UnadiWord("06.0171", "कृत्", "कृतक", "बनावटी", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
    ),
)
