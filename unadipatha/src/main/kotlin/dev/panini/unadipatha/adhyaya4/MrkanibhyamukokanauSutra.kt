package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.39 मॄकणिभ्यामूकोकणौ: मरूक, काणूक. */
object MrkanibhyamukokanauSutra : UnadiShabdaSutra(
    number = "4.39", text = "मॄकणिभ्यामूकोकणौ", pratyaya = "ऊक, ऊकण्", surface = "ऊक",
    note = "मृ से ऊक और कण् से ऊकण् होता है।",
    words = listOf(
        UnadiWord("06.0139", "मृ", "मरूक", "मृग", setOf(Linga.PUMS)),
        UnadiWord("01.0517", "कण्", "काणूक", "कौआ", setOf(Linga.PUMS), affix = UnadiRootPratyaya("ऊकण्", "ऊक", setOf(ItMarker.NIT))),
    ),
)
