package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.96 स्थः स्तोऽम्बजबकौ: स्तम्ब, स्तबक. */
object SthahStombajabakauSutra : UnadiShabdaSutra(
    number = "4.96", text = "स्थः स्तोऽम्बजबकौ", pratyaya = "अम्बज्, अबक", surface = "अम्ब",
    itMarkers = setOf(ItMarker.CIT),
    note = "स्था को स्त आदेश; अम्बच् और अबक होते हैं।",
    words = listOf(
        UnadiWord("01.1077", "स्था", "स्तम्ब", "गुच्छा", setOf(Linga.PUMS), stem = "स्त्"),
        UnadiWord("01.1077", "स्था", "स्तबक", "फूलों का गुच्छा", setOf(Linga.PUMS), stem = "स्त्", affix = UnadiRootPratyaya("अबक", "अबक")),
    ),
)
