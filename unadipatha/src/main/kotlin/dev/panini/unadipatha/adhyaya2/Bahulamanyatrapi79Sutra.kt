package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.79 बहुलमन्यत्रापि: स्यन्दन, रोचना. */
object Bahulamanyatrapi79Sutra : UnadiShabdaSutra(
    number = "2.79", text = "बहुलमन्यत्रापि", pratyaya = "युच्", surface = "अन",
    itMarkers = setOf(ItMarker.CIT),
    note = "अन्य धातुओं से भी बहुल होता है।",
    words = listOf(
        UnadiWord("01.0865", "स्यन्द्", "स्यन्दन", "रथ", setOf(Linga.PUMS)),
        UnadiWord("01.0847", "रुच्", "रोचना", "गोरोचन", setOf(Linga.STRI)),
    ),
)
