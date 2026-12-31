package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.27 स्पृशेः श्वण्शुनौ पृ च: पार्श्व, पर्शु. */
object SprshehShvanshunauPrCaSutra : UnadiShabdaSutra(
    number = "5.27", text = "स्पृशेः श्वण्शुनौ पृ च", pratyaya = "श्वण् , शुन्", surface = "श्व",
    itMarkers = setOf(ItMarker.NIT),
    note = "श्वण् और शुन् होते हैं; धातु को पृ आदेश होता है।",
    words = listOf(
        UnadiWord("06.0158", "स्पृश्", "पार्श्व", "बगल", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "पृ"),
        UnadiWord("06.0158", "स्पृश्", "पर्शु", "कुल्हाड़ी", setOf(Linga.PUMS), stem = "पृ", affix = UnadiRootPratyaya("शुन्", "शु", setOf(ItMarker.N))),
    ),
)
