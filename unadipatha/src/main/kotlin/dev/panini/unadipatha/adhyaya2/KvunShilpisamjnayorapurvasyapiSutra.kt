package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.33 क्वुन् शिल्पिसंज्ञयोरपूर्वस्यापि: रजक, इक्षुकुट्टक, चरक, चषक. */
object KvunShilpisamjnayorapurvasyapiSutra : UnadiShabdaSutra(
    number = "2.33", text = "क्वुन् शिल्पिसंज्ञयोरपूर्वस्यापि", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "शिल्पी और संज्ञा में, उपपद हो या न हो।",
    words = listOf(
        UnadiWord("01.1154", "रञ्ज्", "रजक", "धोबी", setOf(Linga.PUMS), stem = "रज्"),
        UnadiWord("10.0034", "कुट्ट्", "इक्षुकुट्टक", "ईख कूटने वाला", setOf(Linga.PUMS), before = "इक्षु"),
        UnadiWord("01.0640", "चर्", "चरक", "चरक", setOf(Linga.PUMS)),
        UnadiWord("01.1034", "चष्", "चषक", "प्याला", setOf(Linga.PUMS)),
        UnadiWord("06.0062", "शुन्", "शुनक", "कुत्ता", setOf(Linga.PUMS)),
        UnadiWord("01.0791", "भष्", "भषक", "कुत्ता", setOf(Linga.PUMS)),
    ),
)
