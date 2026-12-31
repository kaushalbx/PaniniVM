package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.93 तृन्तृचौ शंसिक्षदादिभ्यः संज्ञायां चानिटौ: शंस्तृ, क्षत्तृ. */
object TrntrcauShamsikshadadibhyahSamjnayamCanitauSutra : UnadiShabdaSutra(
    number = "2.93", text = "तृन्तृचौ शंसिक्षदादिभ्यः संज्ञायां चानिटौ", pratyaya = "तृन्, तृच्", surface = "तृ",
    note = "संज्ञा में शंस् आदि से तृन् और क्षद् आदि से तृच् होता है और इट् नहीं होता।",
    words = listOf(
        UnadiWord("01.0829", "शंस्", "शंस्तृ", "स्तोता", setOf(Linga.PUMS), affix = UnadiRootPratyaya("तृन्", "तृ", setOf(ItMarker.N))),
        UnadiWord(null, "क्षद्", "क्षत्तृ", "सारथि, द्वारपाल", setOf(Linga.PUMS), stem = "क्षत्", affix = UnadiRootPratyaya("तृच्", "तृ", setOf(ItMarker.CIT))),
    ),
)
