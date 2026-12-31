package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.56 कृविघृष्विछविस्थविकिकीदिवि: कृवि, घृष्वि, छवि, स्थवि. */
object KrvighrshvichavisthavikikidiviSutra : UnadiShabdaSutra(
    number = "4.56", text = "कृविघृष्विछविस्थविकिकीदिवि", pratyaya = "क्विन्", surface = "वि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("08.0010", "कृ", "कृवि", "करघे का उपकरण", setOf(Linga.PUMS), stem = "कृ"),
        UnadiWord("01.0805", "घृष्", "घृष्वि", "सूअर", setOf(Linga.PUMS)),
        UnadiWord("04.0041", "छो", "छवि", "कान्ति", setOf(Linga.STRI), stem = "छ"),
        UnadiWord("01.1077", "स्था", "स्थवि", "जुलाहा", setOf(Linga.PUMS), stem = "स्थ"),
        UnadiWord("04.0001", "दिव्", "किकीदिवि", "नीलकंठ", setOf(Linga.PUMS), stem = "दि", before = "किकी"),
    ),
)
