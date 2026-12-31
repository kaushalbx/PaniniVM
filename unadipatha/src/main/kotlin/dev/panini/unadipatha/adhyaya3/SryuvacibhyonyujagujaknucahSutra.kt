package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.81 सृयुवचिभ्योऽन्युजागूजक्नुचः: सरण्यु, यवागू, वचक्नु. */
object SryuvacibhyonyujagujaknucahSutra : UnadiShabdaSutra(
    number = "3.81", text = "सृयुवचिभ्योऽन्युजागूजक्नुचः", pratyaya = "अन्युच्, आगूच्, अक्नुच्", surface = "अन्यु",
    itMarkers = setOf(ItMarker.CIT),
    note = "सृ से अन्युच्, यु से आगूच् और वच् से अक्नुच् होता है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सरण्यु", "मेघ, वायु", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अन्युच्", "अन्यु", setOf(ItMarker.CIT))),
        UnadiWord("02.0027", "यु", "यवागू", "लपसी", setOf(Linga.STRI), affix = UnadiRootPratyaya("आगूच्", "आगू", setOf(ItMarker.CIT))),
        UnadiWord("02.0058", "वच्", "वचक्नु", "ब्राह्मण, वक्ता", setOf(Linga.PUMS), affix = UnadiRootPratyaya("अक्नुच्", "अक्नु", setOf(ItMarker.CIT))),
    ),
)
