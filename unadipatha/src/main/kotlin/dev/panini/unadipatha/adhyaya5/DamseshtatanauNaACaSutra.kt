package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.10 दंसेष्टटनौ न आ च: दास. */
object DamseshtatanauNaACaSutra : UnadiShabdaSutra(
    number = "5.10", text = "दंसेष्टटनौ न आ च", pratyaya = "ट, टन्", surface = "अ",
    itMarkers = setOf(ItMarker.T),
    note = "न् को आ होता है; ट और टन् में भेद स्वर का है।",
    words = listOf(
        UnadiWord("10.0194", "दंस्", "दास", "सेवक", setOf(Linga.PUMS), stem = "दास्"),
    ),
)
