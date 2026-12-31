package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.75 सुयुरुवृञो युच्: सवन, यवन, रवण, वरण. */
object SuyuruvrnoYucSutra : UnadiShabdaSutra(
    number = "2.75", text = "सुयुरुवृञो युच्", pratyaya = "युच्", surface = "अन",
    itMarkers = setOf(ItMarker.CIT),
    note = "यु को अन आदेश ७.१.१ से होता है।",
    words = listOf(
        UnadiWord("05.0001", "सु", "सवन", "चन्द्रमा", setOf(Linga.PUMS)),
        UnadiWord("02.0027", "यु", "यवन", "यवन", setOf(Linga.PUMS)),
        UnadiWord("02.0028", "रु", "रवण", "कोयल", setOf(Linga.PUMS)),
        UnadiWord("05.0008", "वृ", "वरण", "एक वृक्ष", setOf(Linga.PUMS)),
    ),
)
