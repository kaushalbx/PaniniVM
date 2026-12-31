package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.94 बहुलमन्यत्रापि: मन्तृ, हन्तृ. */
object Bahulamanyatrapi94Sutra : UnadiShabdaSutra(
    number = "2.94", text = "बहुलमन्यत्रापि", pratyaya = "तृन्, तृच्", surface = "तृ",
    note = "अन्य धातुओं से भी बहुल होता है।",
    words = listOf(
        UnadiWord("04.0073", "मन्", "मन्तृ", "मनन करने वाला", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT))),
        UnadiWord("02.0002", "हन्", "हन्तृ", "मारने वाला", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT))),
    ),
)
