package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.5 बन्धेर्ब्रधिबुधी च: ब्रध्न, बुध्न. */
object BandherbradhibudhiCaSutra : UnadiShabdaSutra(
    number = "3.5", text = "बन्धेर्ब्रधिबुधी च", pratyaya = "नक्", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु को ब्रध् और बुध् आदेश होते हैं।",
    words = listOf(
        UnadiWord("09.0044", "बन्ध्", "ब्रध्न", "सूर्य", setOf(Linga.PUMS), stem = "ब्रध्"),
        UnadiWord("09.0044", "बन्ध्", "बुध्न", "तला, मूल", setOf(Linga.PUMS), stem = "बुध्"),
    ),
)
