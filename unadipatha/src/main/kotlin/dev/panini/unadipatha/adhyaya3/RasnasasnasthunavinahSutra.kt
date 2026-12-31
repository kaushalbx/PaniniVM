package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.15 रास्नासास्नास्थूणावीणाः: रास्ना, सास्ना, स्थूणा, वीणा. */
object RasnasasnasthunavinahSutra : UnadiShabdaSutra(
    number = "3.15", text = "रास्नासास्नास्थूणावीणाः", pratyaya = "न", surface = "न",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0810", "रस्", "रास्ना", "एक गन्धद्रव्य", setOf(Linga.STRI), stem = "रास्"),
        UnadiWord("02.0073", "सस्", "सास्ना", "गाय के गले की झालर", setOf(Linga.STRI), stem = "सास्"),
        UnadiWord("01.1077", "स्था", "स्थूणा", "खम्भा", setOf(Linga.STRI), stem = "स्थू", surface = "ण", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("02.0043", "वी", "वीणा", "वीणा", setOf(Linga.STRI), stem = "वी", surface = "ण", barred = setOf("7.3.84", "7.3.86")),
    ),
)
