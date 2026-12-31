package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.51 वहिश्रिश्रुयुद्रुग्लाहात्वरिभ्यो नित्: वह्नि, श्रेणि, श्रोणि, योनि. */
object VahishrishruyudruglahatvaribhyoNitSutra : UnadiShabdaSutra(
    number = "4.51", text = "वहिश्रिश्रुयुद्रुग्लाहात्वरिभ्यो नित्", pratyaya = "नि", surface = "नि",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1159", "वह्", "वह्नि", "अग्नि", setOf(Linga.PUMS)),
        UnadiWord("01.1044", "श्रि", "श्रेणि", "पंक्ति", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.1092", "श्रु", "श्रोणि", "कमर", setOf(Linga.STRI)),
        UnadiWord("02.0027", "यु", "योनि", "उत्पत्तिस्थान", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.1095", "द्रु", "द्रोणि", "नाँद", setOf(Linga.STRI)),
        UnadiWord("01.1051", "ग्लै", "ग्लानि", "थकान", setOf(Linga.STRI), stem = "ग्ला"),
        UnadiWord("03.0009", "हा", "हानि", "हानि", setOf(Linga.STRI)),
        UnadiWord("01.0884", "त्वर्", "तूर्णि", "शीघ्रता", setOf(Linga.STRI), stem = "तूर्"),
        UnadiWord("01.1052", "म्लै", "म्लानि", "मुरझाना", setOf(Linga.STRI), stem = "म्ला"),
    ),
)
