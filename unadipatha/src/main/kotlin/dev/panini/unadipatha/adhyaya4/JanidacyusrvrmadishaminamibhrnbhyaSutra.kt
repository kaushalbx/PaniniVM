package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.104 जनिदाच्युसृवृमदिषमिनमिभृञ्भ्य इत्वन्त्वन्त्नण्क्निन्शक्स्यढडटाटचः: जनित्व, दात्व, च्यौत्न, सृणि. */
object JanidacyusrvrmadishaminamibhrnbhyaSutra : UnadiShabdaSutra(
    number = "4.104", text = "जनिदाच्युसृवृमदिषमिनमिभृञ्भ्य इत्वन्त्वन्त्नण्क्निन्शक्स्यढडटाटचः", pratyaya = "इत्वन्, त्वन्, त्नण्, क्निन्, शक्, स्य, ढ, डट्, आटच्", surface = "",
    note = "नौ धातुओं से क्रमशः नौ प्रत्यय होते हैं।",
    words = listOf(
        UnadiWord("04.0044", "जन्", "जनित्व", "माता-पिता", setOf(Linga.PUMS), affix = UnadiRootPratyaya("इत्वन्", "इत्व", setOf(ItMarker.N))),
        UnadiWord("03.0010", "दा", "दात्व", "दाता", setOf(Linga.PUMS), affix = UnadiRootPratyaya("त्वन्", "त्व", setOf(ItMarker.N))),
        UnadiWord("01.1108", "च्यु", "च्यौत्न", "जाने वाला", setOf(Linga.PUMS), affix = UnadiRootPratyaya("त्नण्", "त्न", setOf(ItMarker.NIT))),
        UnadiWord("01.1085", "सृ", "सृणि", "अंकुश, चन्द्र, सूर्य", setOf(Linga.PUMS), affix = UnadiRootPratyaya("क्निन्", "नि", setOf(ItMarker.KIT, ItMarker.N))),
        UnadiWord("05.0008", "वृ", "वृश", "अदरक", setOf(Linga.PUMS), affix = UnadiRootPratyaya("शक्", "श", setOf(ItMarker.KIT))),
        UnadiWord("04.0105", "मद्", "मत्स्य", "मछली", setOf(Linga.PUMS), affix = UnadiRootPratyaya("स्य", "स्य")),
        UnadiWord("01.0963", "सम्", "षण्ढ", "नपुंसक", setOf(Linga.PUMS), stem = "षण्", affix = UnadiRootPratyaya("ढ", "ढ")),
        UnadiWord("01.1136", "नम्", "नट", "नट", setOf(Linga.PUMS), stem = "न्", affix = UnadiRootPratyaya("डट्", "अट", setOf(ItMarker.DIT, ItMarker.T))),
        UnadiWord("01.1045", "भृ", "भरट", "कुम्हार, नौकर", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अटच्", "अट", setOf(ItMarker.CIT))),
    ),
)
