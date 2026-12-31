package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.38 शीङो धुक्लक्वलञ्वालनः: शीधु, शील, शैवल, शेवाल. */
object ShinoDhuklakvalanvalanahSutra : UnadiShabdaSutra(
    number = "4.38", text = "शीङो धुक्लक्वलञ्वालनः", pratyaya = "धुक्, लक्, वलञ्, वालन्", surface = "धु",
    itMarkers = setOf(ItMarker.KIT),
    note = "धुक्, लक्, वलञ् और वालन् होते हैं।",
    words = listOf(
        UnadiWord("02.0026", "शी", "शीधु", "मद्य", setOf(Linga.PUMS, Linga.NAPUMSAKA), affix = UnadiRootPratyaya("धुक्", "धु", setOf(ItMarker.KIT))),
        UnadiWord("02.0026", "शी", "शील", "स्वभाव", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("लक्", "ल", setOf(ItMarker.KIT))),
        UnadiWord("02.0026", "शी", "शैवल", "सेवार", setOf(Linga.PUMS, Linga.NAPUMSAKA), affix = UnadiRootPratyaya("वलञ्", "वल", setOf(ItMarker.NYIT))),
        UnadiWord("02.0026", "शी", "शेवाल", "सेवार", setOf(Linga.PUMS, Linga.NAPUMSAKA), affix = UnadiRootPratyaya("वालन्", "वाल", setOf(ItMarker.N))),
    ),
)
