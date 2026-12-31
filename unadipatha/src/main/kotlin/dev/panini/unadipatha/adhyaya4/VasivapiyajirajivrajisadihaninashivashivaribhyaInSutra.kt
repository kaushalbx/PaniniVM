package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.124 वसिवपियजिराजिव्रजिसदिहनिनाशिवाशिवारिभ्य इञ्: वासि, वापि, याजि, राजि. */
object VasivapiyajirajivrajisadihaninashivashivaribhyaInSutra : UnadiShabdaSutra(
    number = "4.124", text = "वसिवपियजिराजिव्रजिसदिहनिनाशिवाशिवारिभ्य इञ्", pratyaya = "इञ्", surface = "इ",
    itMarkers = setOf(ItMarker.NYIT),
    note = "वारि णिजन्त से है।",
    words = listOf(
        UnadiWord("01.1160", "वस्", "वासि", "बसूला", setOf(Linga.PUMS)),
        UnadiWord("01.1158", "वप्", "वापि", "बावड़ी", setOf(Linga.STRI)),
        UnadiWord("01.1157", "यज्", "याजि", "यज्ञ करने वाला", setOf(Linga.PUMS)),
        UnadiWord("01.0956", "राज्", "राजि", "पंक्ति", setOf(Linga.STRI)),
        UnadiWord("01.0286", "व्रज्", "व्राजि", "आँधी", setOf(Linga.STRI)),
        UnadiWord("01.0990", "सद्", "सादि", "सारथि", setOf(Linga.PUMS)),
        UnadiWord("02.0002", "हन्", "निघाति", "लोहे की हथौड़ी", setOf(Linga.STRI), before = "नि"),
        UnadiWord("04.0059", "वाश्", "वाशि", "अग्नि", setOf(Linga.PUMS)),
        UnadiWord("01.1164", "वद्", "वादि", "विद्वान्", setOf(Linga.PUMS), stem = "वाद्"),
        UnadiWord("05.0008", "वृ", "वारि", "हाथी बाँधने का स्थान", setOf(Linga.STRI), stem = "वार्"),
        UnadiWord("05.0008", "वृ", "वारि", "जल", setOf(Linga.NAPUMSAKA), stem = "वार्"),
    ),
)
