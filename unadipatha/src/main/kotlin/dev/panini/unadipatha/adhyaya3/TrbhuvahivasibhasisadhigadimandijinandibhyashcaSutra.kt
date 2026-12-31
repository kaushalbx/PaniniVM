package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.128 तॄभूवहिवसिभासिसाधिगडिमण्डिजिनन्दिभ्यश्च: तरन्त, भवन्त, वहन्त, वसन्त. */
object TrbhuvahivasibhasisadhigadimandijinandibhyashcaSutra : UnadiShabdaSutra(
    number = "3.128", text = "तॄभूवहिवसिभासिसाधिगडिमण्डिजिनन्दिभ्यश्च", pratyaya = "झच्", surface = "अन्त",
    itMarkers = setOf(ItMarker.CIT, ItMarker.SH),
    note = "णिच् को ६.४.५५ से अय् आदेश होता है।",
    words = listOf(
        UnadiWord("01.1124", "तॄ", "तरन्त", "समुद्र", setOf(Linga.PUMS)),
        UnadiWord("01.0001", "भू", "भवन्त", "काल", setOf(Linga.PUMS)),
        UnadiWord("01.1159", "वह्", "वहन्त", "वायु", setOf(Linga.PUMS)),
        UnadiWord("01.1160", "वस्", "वसन्त", "वसन्त", setOf(Linga.PUMS)),
        UnadiWord("01.0711", "भास्", "भासन्त", "सूर्य", setOf(Linga.PUMS)),
        UnadiWord("05.0019", "साध्", "साधन्त", "भिक्षु", setOf(Linga.PUMS)),
        UnadiWord("01.0068", "गण्ड्", "गण्डयन्त", "मेघ", setOf(Linga.PUMS), stem = "गण्डय्"),
        UnadiWord("01.0305", "मण्ड्", "मण्डयन्त", "आभूषण", setOf(Linga.PUMS), stem = "मण्डय्"),
        UnadiWord("01.0642", "जि", "जयन्त", "इन्द्र का पुत्र", setOf(Linga.PUMS)),
        UnadiWord("01.0070", "नन्द्", "नन्दयन्त", "आनन्द देने वाला", setOf(Linga.PUMS), stem = "नन्दय्"),
    ),
)
