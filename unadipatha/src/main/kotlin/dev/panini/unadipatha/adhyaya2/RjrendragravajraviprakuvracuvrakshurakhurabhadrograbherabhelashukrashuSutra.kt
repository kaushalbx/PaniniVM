package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.29 ऋज्रेन्द्राग्रवज्रविप्रकुव्रचुव्रक्षुरखुरभद्रोग्रभेरभेलशुक्रशुक्लगौरवम्रेरामालाः: ऋज्र, इन्द्र, अग्र, वज्र. */
object RjrendragravajraviprakuvracuvrakshurakhurabhadrograbherabhelashukrashuSutra : UnadiShabdaSutra(
    number = "2.29", text = "ऋज्रेन्द्राग्रवज्रविप्रकुव्रचुव्रक्षुरखुरभद्रोग्रभेरभेलशुक्रशुक्लगौरवम्रेरामालाः", pratyaya = "रन्", surface = "र",
    itMarkers = setOf(ItMarker.N),
    note = "गुण का अभाव निपातन से होता है।",
    nipatita = true,
    words = listOf(
        UnadiWord("01.0200", "ऋज्", "ऋज्र", "नायक", setOf(Linga.PUMS), barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0065", "इन्द्", "इन्द्र", "इन्द्र", setOf(Linga.PUMS)),
        UnadiWord("01.0155", "अङ्ग्", "अग्र", "आगे का भाग", setOf(Linga.NAPUMSAKA), stem = "अग्"),
        UnadiWord("01.0285", "वज्", "वज्र", "हीरा, वज्र", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("01.1158", "वप्", "विप्र", "ब्राह्मण", setOf(Linga.PUMS), stem = "विप्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0492", "कुम्ब्", "कुब्र", "वन", setOf(Linga.NAPUMSAKA), stem = "कुब्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0495", "चुम्ब्", "चुब्र", "मुख", setOf(Linga.NAPUMSAKA), stem = "चुब्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("06.0070", "क्षुर्", "क्षुर", "उस्तरा", setOf(Linga.PUMS), stem = "क्षु", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("06.0068", "खुर्", "खुर", "खुर", setOf(Linga.PUMS), stem = "खु", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0012", "भन्द्", "भद्र", "कल्याण", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "भद्"),
        UnadiWord("04.0135", "उच्", "उग्र", "तीव्र", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "उग्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("03.0002", "भी", "भेरी", "नगाड़ा", setOf(Linga.STRI), stem = "भे"),
        UnadiWord("03.0002", "भी", "भेल", "तैरने का साधन", setOf(Linga.PUMS), stem = "भे", surface = "ल"),
        UnadiWord("01.0210", "शुच्", "शुक्र", "शुक्र", setOf(Linga.PUMS), stem = "शुक्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0210", "शुच्", "शुक्ल", "श्वेत", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "शुक्", surface = "ल", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1100", "गु", "गौर", "लाल, श्वेत, पीला", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "गौ"),
        UnadiWord("01.0984", "वम्", "वम्र", "चींटी", setOf(Linga.PUMS)),
        UnadiWord("02.0040", "इ", "इरा", "मद्य, जल", setOf(Linga.STRI), stem = "इ", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("02.0057", "मा", "माला", "माला", setOf(Linga.STRI), surface = "ल"),
    ),
)
