package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.32 कशेर्मुट् च: काश्मीर. */
object KashermutCaSutra : UnadiShabdaSutra(
    number = "4.32", text = "कशेर्मुट् च", pratyaya = "ईरन्", surface = "ईर",
    itMarkers = setOf(ItMarker.N),
    note = "प्रत्यय को मुट् आगम होता है।",
    words = listOf(
        UnadiWord("01.0734", "काश्", "काश्मीर", "कश्मीर", setOf(Linga.PUMS), surface = "मीर"),
    ),
)
