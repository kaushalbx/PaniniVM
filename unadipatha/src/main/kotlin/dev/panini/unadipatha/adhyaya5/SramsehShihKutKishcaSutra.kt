package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.16 स्रंसेः शिः कुट् किश्च: शिक्य. */
object SramsehShihKutKishcaSutra : UnadiShabdaSutra(
    number = "5.16", text = "स्रंसेः शिः कुट् किश्च", pratyaya = "यत्", surface = "य",
    itMarkers = setOf(ItMarker.KIT),
    note = "स्रंस् को शि आदेश और प्रत्यय को कुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.0857", "स्रंस्", "शिक्य", "छींका", setOf(Linga.NAPUMSAKA), stem = "शि", surface = "क्य"),
    ),
)
