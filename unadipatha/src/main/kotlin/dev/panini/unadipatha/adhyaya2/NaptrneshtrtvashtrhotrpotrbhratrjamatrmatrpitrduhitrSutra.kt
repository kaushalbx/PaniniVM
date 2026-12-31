package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.95 नप्तृनेष्टृत्वष्टृहोतृपोतृभ्रातृजामातृमातृपितृदुहितृ: नप्तृ, नेष्टृ, त्वष्टृ, होतृ. */
object NaptrneshtrtvashtrhotrpotrbhratrjamatrmatrpitrduhitrSutra : UnadiShabdaSutra(
    number = "2.95", text = "नप्तृनेष्टृत्वष्टृहोतृपोतृभ्रातृजामातृमातृपितृदुहितृ", pratyaya = "तृन्, तृच्", surface = "तृ",
    note = "तृन् और तृच् प्रत्ययान्त दस शब्द निपातित हैं।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0979", "पत्", "नप्तृ", "पौत्र, दौहित्र", setOf(Linga.PUMS), stem = "नप्", affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT))),
        UnadiWord("01.1049", "नी", "नेष्टृ", "एक ऋत्विज्", setOf(Linga.PUMS), stem = "नेष्", affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord("01.1156", "त्विष्", "त्वष्टृ", "देवशिल्पी", setOf(Linga.PUMS), stem = "त्वष्", affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord("03.0001", "हु", "होतृ", "एक ऋत्विज्", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord("09.0014", "पू", "पोतृ", "एक ऋत्विज्", setOf(Linga.PUMS), stem = "पो", affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord("01.0205", "भ्राज्", "भ्रातृ", "भाई", setOf(Linga.PUMS), stem = "भ्रा", affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord("02.0057", "मा", "जामातृ", "दामाद", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT)), before = "जा"),
        UnadiWord("01.1127", "मान्", "मातृ", "माता", setOf(Linga.STRI), stem = "मा", affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT))),
        UnadiWord("02.0051", "पा", "पितृ", "पिता", setOf(Linga.PUMS), stem = "पि", affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT)), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("02.0004", "दुह्", "दुहितृ", "पुत्री", setOf(Linga.STRI), stem = "दुह्", affix = UnadiRootPratyaya("तृच्", "इतृ", setOf(ItMarker.CIT)), barred = setOf("7.3.84", "7.3.86")),
    ),
)
