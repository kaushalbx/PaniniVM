package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.58 क्विब्वचिप्रच्छिश्रिस्रुद्रुप्रुज्वां दीर्घोऽसंप्रसारणं च: वाच्, प्राच्छ्, श्री, स्रू. */
object KvibvacipracchishrisrudruprujvamDirghosamprasaranamCaSutra : UnadiShabdaSutra(
    number = "2.58", text = "क्विब्वचिप्रच्छिश्रिस्रुद्रुप्रुज्वां दीर्घोऽसंप्रसारणं च", pratyaya = "क्विप्", surface = "",
    itMarkers = setOf(ItMarker.KIT),
    note = "दीर्घ होता है और संप्रसारण नहीं होता।",
    words = listOf(
        UnadiWord("02.0058", "वच्", "वाच्", "वाणी", setOf(Linga.STRI), stem = "वाच्"),
        UnadiWord("06.0149", "प्रच्छ्", "प्राच्छ्", "पूछने वाला", setOf(Linga.PUMS), stem = "प्राच्छ्", barred = setOf("6.4.19"), inferred = true),
        UnadiWord("01.1044", "श्रि", "श्री", "शोभा, लक्ष्मी", setOf(Linga.STRI), stem = "श्री"),
        UnadiWord("01.1090", "स्रु", "स्रू", "यज्ञ का उपकरण", setOf(Linga.STRI), stem = "स्रू"),
        UnadiWord("01.1095", "द्रु", "द्रू", "सोना", setOf(Linga.PUMS), stem = "द्रू"),
        UnadiWord("01.1111", "प्रु", "कटप्रू", "इच्छानुसार रूप धरने वाला कीट", setOf(Linga.PUMS), stem = "प्रू", before = "कट"),
        UnadiWord("01.9950", "जु", "जू", "आकाश, सरस्वती, पिशाची", setOf(Linga.STRI), stem = "जू"),
    ),
)
