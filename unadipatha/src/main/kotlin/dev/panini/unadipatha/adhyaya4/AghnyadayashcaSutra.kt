package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.111 अघ्न्यादयश्च: अघ्न्या, अघ्न्य, कन्या, वन्ध्या. */
object AghnyadayashcaSutra : UnadiShabdaSutra(
    number = "4.111", text = "अघ्न्यादयश्च", pratyaya = "यक्", surface = "य",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("02.0002", "हन्", "अघ्न्या", "गाय", setOf(Linga.STRI), stem = "घ्न्", before = "अ"),
        UnadiWord("02.0002", "हन्", "अघ्न्य", "प्रजापति", setOf(Linga.PUMS), stem = "घ्न्", before = "अ"),
        UnadiWord("01.0531", "कन्", "कन्या", "लड़की", setOf(Linga.STRI)),
        UnadiWord("09.0044", "बन्ध्", "वन्ध्या", "बाँझ", setOf(Linga.STRI), stem = "वन्ध्"),
    ),
)
