package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.52 घृणिपृश्निपार्ष्णिचूर्णिभूर्णि: घृणि, पृश्नि, पार्ष्णि, चूर्णि. */
object GhrniprshniparshnicurnibhurniSutra : UnadiShabdaSutra(
    number = "4.52", text = "घृणिपृश्निपार्ष्णिचूर्णिभूर्णि", pratyaya = "नि", surface = "नि",
    itMarkers = setOf(ItMarker.KIT),
    nipatita = true,
    words = listOf(
        UnadiWord("01.1088", "घृ", "घृणि", "किरण", setOf(Linga.PUMS)),
        UnadiWord("06.0158", "स्पृश्", "पृश्नि", "छोटे शरीर वाला", setOf(Linga.PUMS), stem = "पृश्"),
        UnadiWord("01.0802", "पृष्", "पार्ष्णि", "एड़ी", setOf(Linga.STRI), stem = "पार्ष्"),
        UnadiWord("01.0640", "चर्", "चूर्णि", "सौ कौड़ियाँ", setOf(Linga.STRI), stem = "चूर्"),
        UnadiWord("03.0006", "भृ", "भूर्णि", "पृथ्वी", setOf(Linga.STRI), stem = "भूर्"),
    ),
)
