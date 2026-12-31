package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.97 शाशपिभ्यां ददनौ: शाद, शब्द. */
object ShashapibhyamDadanauSutra : UnadiShabdaSutra(
    number = "4.97", text = "शाशपिभ्यां ददनौ", pratyaya = "द, दन्", surface = "द",
    words = listOf(
        UnadiWord("04.0040", "शो", "शाद", "कीचड़, घास", setOf(Linga.PUMS), stem = "शा"),
        UnadiWord("01.1155", "शप्", "शब्द", "शब्द", setOf(Linga.PUMS), affix = UnadiRootPratyaya("दन्", "द", setOf(ItMarker.N))),
    ),
)
