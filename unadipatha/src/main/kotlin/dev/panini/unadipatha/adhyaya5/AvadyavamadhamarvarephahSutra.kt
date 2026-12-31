package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.54 अवद्यावमाधमार्वरेफाः: अवद्य, अवम, अधम, अर्व. */
object AvadyavamadhamarvarephahSutra : UnadiShabdaSutra(
    number = "5.54", text = "अवद्यावमाधमार्वरेफाः", pratyaya = "यत्, अम, वन्", surface = "य",
    nipatita = true,
    words = listOf(
        UnadiWord("01.1164", "वद्", "अवद्य", "निन्द्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), before = "अ"),
        UnadiWord("01.0684", "अव्", "अवम", "नीच", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), affix = UnadiRootPratyaya("अम", "अम")),
        UnadiWord("01.0684", "अव्", "अधम", "नीच", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "अध्", affix = UnadiRootPratyaya("अम", "अम")),
        UnadiWord("01.1086", "ऋ", "अर्व", "नीच", setOf(Linga.PUMS), affix = UnadiRootPratyaya("वन्", "व", setOf(ItMarker.N))),
        UnadiWord("06.0026", "रिफ्", "रेफ", "नीच", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अ", "अ")),
    ),
)
