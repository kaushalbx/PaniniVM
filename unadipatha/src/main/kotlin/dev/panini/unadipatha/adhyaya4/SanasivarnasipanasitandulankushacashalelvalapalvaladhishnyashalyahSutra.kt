package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.107 सानसिवर्णसिपणसितण्डुलाङ्कुशचषालेल्वलपल्वलधिष्ण्यशल्याः: सानसि, वर्णसि, पर्णसि, तण्डुल. */
object SanasivarnasipanasitandulankushacashalelvalapalvaladhishnyashalyahSutra : UnadiShabdaSutra(
    number = "4.107", text = "सानसिवर्णसिपणसितण्डुलाङ्कुशचषालेल्वलपल्वलधिष्ण्यशल्याः", pratyaya = "असि", surface = "असि",
    nipatita = true,
    words = listOf(
        UnadiWord("08.0002", "सन्", "सानसि", "सोना", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "सान्"),
        UnadiWord("05.0008", "वृ", "वर्णसि", "जल", setOf(Linga.PUMS), stem = "वर्ण्"),
        UnadiWord("03.0004", "पॄ", "पर्णसि", "जलगृह", setOf(Linga.PUMS), stem = "पर्ण्"),
        UnadiWord("10.0064", "तड्", "तण्डुल", "चावल", setOf(Linga.PUMS), stem = "तण्ड्", affix = UnadiRootPratyaya("उलच्", "उल")),
        UnadiWord("01.0092", "अङ्क्", "अङ्कुश", "अंकुश", setOf(Linga.PUMS), affix = UnadiRootPratyaya("उशच्", "उश")),
        UnadiWord("01.1034", "चष्", "चषाल", "यूप का कड़ा", setOf(Linga.PUMS), affix = UnadiRootPratyaya("आलच्", "आल")),
        UnadiWord("06.0084", "इल्", "इल्वल", "एक दैत्य", setOf(Linga.PUMS), affix = UnadiRootPratyaya("वल", "वल"), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0973", "पल्", "पल्वल", "छोटा तालाब", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("वल", "वल")),
        UnadiWord("05.0025", "धृष्", "धिष्ण्य", "स्थान, अग्नि", setOf(Linga.NAPUMSAKA), stem = "धिष्", affix = UnadiRootPratyaya("न्य", "न्य"), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0563", "शल्", "शल्य", "काँटा, कील", setOf(Linga.PUMS, Linga.NAPUMSAKA), affix = UnadiRootPratyaya("य", "य")),
    ),
)
