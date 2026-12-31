package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.2 ऋतन्यञ्जिवन्यञ्ज्यर्पिमद्यत्यङ्गिकुयुकृशिभ्यः कत्निच्यतुजलिजिष्ठुजिष्ठजिसन्स्यनिथिनुल्यसास…: रत्नि, तन्यतु, अञ्जलि, वनिष्ठु. */
object RtanyanjivanyanjyarpimadyatyangikuyukrshibhyahSutra : UnadiShabdaSutra(
    number = "4.2", text = "ऋतन्यञ्जिवन्यञ्ज्यर्पिमद्यत्यङ्गिकुयुकृशिभ्यः कत्निच्यतुजलिजिष्ठुजिष्ठजिसन्स्यनिथिनुल्यसासानुकः", pratyaya = "कत्निच्, यतुच्, अलिच्, इष्ठुच्, इष्ठच्, इसन्, स्यन्, इथिन्, उलि, अस् , आस्, आनुक्", surface = "",
    note = "बारह धातुओं से क्रमशः बारह प्रत्यय होते हैं।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "रत्नि", "मुट्ठी बँधा हाथ", setOf(Linga.PUMS, Linga.STRI), affix = UnadiRootPratyaya("कत्निच्", "अत्नि", setOf(ItMarker.KIT, ItMarker.CIT))),
        UnadiWord("08.0001", "तन्", "तन्यतु", "वायु, रात", setOf(Linga.PUMS), affix = UnadiRootPratyaya("यतुच्", "यतु", setOf(ItMarker.CIT))),
        UnadiWord("07.0021", "अञ्ज्", "अञ्जलि", "अंजलि", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अलिच्", "अलि", setOf(ItMarker.CIT))),
        UnadiWord("08.0008", "वन्", "वनिष्ठु", "बड़ी आँत", setOf(Linga.PUMS), affix = UnadiRootPratyaya("इष्ठुच्", "इष्ठु", setOf(ItMarker.CIT))),
        UnadiWord("07.0021", "अञ्ज्", "अञ्जिष्ठ", "सूर्य", setOf(Linga.PUMS), affix = UnadiRootPratyaya("इष्ठच्", "इष्ठ", setOf(ItMarker.CIT))),
        UnadiWord("01.1086", "ऋ", "अर्पिस", "आगे का मांस", setOf(Linga.PUMS), stem = "अर्प्", affix = UnadiRootPratyaya("इसन्", "इस", setOf(ItMarker.N)), barred = setOf("8.3.59"), inferred = true),
        UnadiWord("04.0105", "मद्", "मत्स्य", "मछली", setOf(Linga.PUMS), affix = UnadiRootPratyaya("स्यन्", "स्य", setOf(ItMarker.N))),
        UnadiWord("01.0038", "अत्", "अतिथि", "अतिथि", setOf(Linga.PUMS), affix = UnadiRootPratyaya("इथिन्", "इथि", setOf(ItMarker.N))),
        UnadiWord("01.0155", "अङ्ग्", "अङ्गुलि", "अंगुली", setOf(Linga.STRI), affix = UnadiRootPratyaya("उलि", "उलि")),
        UnadiWord("02.0037", "कु", "कवस", "कवच", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अस", "अस")),
        UnadiWord("02.0037", "कु", "कवच", "कवच", setOf(Linga.PUMS, Linga.NAPUMSAKA), affix = UnadiRootPratyaya("अच", "अच")),
        UnadiWord("02.0027", "यु", "यवास", "जवासा", setOf(Linga.PUMS), affix = UnadiRootPratyaya("आस", "आस")),
        UnadiWord("04.0140", "कृश्", "कृशानु", "अग्नि", setOf(Linga.PUMS), affix = UnadiRootPratyaya("आनुक्", "आनु", setOf(ItMarker.KIT))),
    ),
)
