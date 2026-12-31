package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.118 हृपिषिरुहिवृतिविदिछिदिकीर्तिभ्यश्च: हरि, पेषि, रोहि, वर्ति. */
object HrpishiruhivrtividichidikirtibhyashcaSutra : UnadiShabdaSutra(
    number = "4.118", text = "हृपिषिरुहिवृतिविदिछिदिकीर्तिभ्यश्च", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.N),
    note = "यह सूत्र अगले सूत्र के कित्त्व को रोकता है।",
    words = listOf(
        UnadiWord("01.1046", "हृ", "हरि", "विष्णु, इन्द्र, सिंह, घोड़ा", setOf(Linga.PUMS)),
        UnadiWord("07.0015", "पिष्", "पेषि", "वज्र", setOf(Linga.PUMS)),
        UnadiWord("01.0995", "रुह्", "रोहि", "व्रती", setOf(Linga.PUMS)),
        UnadiWord("01.0862", "वृत्", "वर्ति", "बत्ती", setOf(Linga.STRI)),
        UnadiWord("02.0059", "विद्", "वेदि", "वेदी", setOf(Linga.STRI)),
        UnadiWord("07.0003", "छिद्", "छेदि", "काटने वाला", setOf(Linga.PUMS)),
        UnadiWord("10.0155", "कॄत्", "कीर्ति", "यश", setOf(Linga.STRI), stem = "कीर्त्"),
    ),
)
