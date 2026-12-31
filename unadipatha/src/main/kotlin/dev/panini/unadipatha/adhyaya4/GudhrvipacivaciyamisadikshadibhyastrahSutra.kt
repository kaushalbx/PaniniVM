package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.166 गुधृवीपचिवचियमिसदिक्षदिभ्यस्त्रः: गोत्र, धर्त्र, वेत्र, पक्त्र. */
object GudhrvipacivaciyamisadikshadibhyastrahSutra : UnadiShabdaSutra(
    number = "4.166", text = "गुधृवीपचिवचियमिसदिक्षदिभ्यस्त्रः", pratyaya = "त्र", surface = "त्र",
    words = listOf(
        UnadiWord("01.1100", "गु", "गोत्र", "नाम, वंश", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1047", "धृ", "धर्त्र", "घर", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0043", "वी", "वेत्र", "बेंत", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1151", "पच्", "पक्त्र", "अग्निहोत्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0058", "वच्", "वक्त्र", "मुख", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1139", "यम्", "यन्त्र", "यन्त्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0990", "सद्", "सत्त्र", "यज्ञ", setOf(Linga.NAPUMSAKA)),
        UnadiWord(null, "क्षद्", "क्षत्त्र", "क्षत्रिय जाति", setOf(Linga.NAPUMSAKA), stem = "क्षत्"),
    ),
)
