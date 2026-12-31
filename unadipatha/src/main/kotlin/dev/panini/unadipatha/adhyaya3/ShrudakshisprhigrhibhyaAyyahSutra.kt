package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.96 श्रुदक्षिस्पृहिगृहिभ्य आय्यः: श्रवाय्य, दक्षाय्य, स्पृहयाय्य, गृहयाय्य. */
object ShrudakshisprhigrhibhyaAyyahSutra : UnadiShabdaSutra(
    number = "3.96", text = "श्रुदक्षिस्पृहिगृहिभ्य आय्यः", pratyaya = "आय्य", surface = "आय्य",
    words = listOf(
        UnadiWord("01.1092", "श्रु", "श्रवाय्य", "यज्ञ का पशु", setOf(Linga.PUMS)),
        UnadiWord("01.0692", "दक्ष्", "दक्षाय्य", "गरुड़, गीध", setOf(Linga.PUMS)),
        UnadiWord("10.0410", "स्पृह", "स्पृहयाय्य", "चाहने वाला", setOf(Linga.PUMS), stem = "स्पृहय्"),
        UnadiWord("10.0441", "गृह", "गृहयाय्य", "घर का स्वामी", setOf(Linga.PUMS), stem = "गृहय्"),
    ),
)
