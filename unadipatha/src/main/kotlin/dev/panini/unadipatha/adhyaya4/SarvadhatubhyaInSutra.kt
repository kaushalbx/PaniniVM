package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.117 सर्वधातुभ्य इन्: पचि, तुडि, तुण्डि, वलि. */
object SarvadhatubhyaInSutra : UnadiShabdaSutra(
    number = "4.117", text = "सर्वधातुभ्य इन्", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("01.1151", "पच्", "पचि", "अग्नि", setOf(Linga.PUMS)),
        UnadiWord("01.0406", "तुड्", "तुडि", "तोड़ने वाला", setOf(Linga.PUMS), stem = "तुड्", barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("01.0309", "तुण्ड्", "तुण्डि", "चोंच, मुख", setOf(Linga.PUMS)),
        UnadiWord("01.0564", "वल्", "वलि", "झुर्री", setOf(Linga.PUMS)),
        UnadiWord("01.0337", "वट्", "वटि", "गोली", setOf(Linga.PUMS)),
        UnadiWord("01.1157", "यज्", "यजि", "यज्ञ करने वाला", setOf(Linga.PUMS)),
        UnadiWord("01.0734", "काश्", "काशि", "काशी", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.0030", "यत्", "यति", "संन्यासी", setOf(Linga.PUMS)),
        UnadiWord("01.0567", "मल्ल्", "मल्लि", "मल्लिका", setOf(Linga.PUMS)),
        UnadiWord("01.0616", "केल्", "केलि", "खेल", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("04.0131", "मस्", "मसि", "स्याही", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("06.0093", "कुट्", "कोटि", "करोड़, सिरा", setOf(Linga.STRI), stem = "कोट्"),
        UnadiWord("06.0088", "हिल्", "हेलि", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("01.0994", "बुध्", "बोधि", "ज्ञान", setOf(Linga.PUMS, Linga.STRI)),
        UnadiWord("01.0070", "नन्द्", "नन्दि", "आनन्द, नन्दी", setOf(Linga.PUMS)),
        UnadiWord("01.0570", "कल्", "कलि", "कलह, कलियुग", setOf(Linga.PUMS)),
    ),
)
