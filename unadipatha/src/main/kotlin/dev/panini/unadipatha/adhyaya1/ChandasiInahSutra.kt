package dev.panini.unadipatha.adhyaya1

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiSutra
import dev.panini.unadipatha.UnadiWord

// 1.2: छन्दसीणः
object ChandasiInahSutra : UnadiSutra(
    number = "1.2",
    text = "छन्दसीणः",
    roots = emptySet(),
    pratyaya = "उण्",
    pratyayaSurface = "उ",
    itMarkers = setOf(ItMarker.NIT),
    hindiExplanation = "वेद के विषय में पूर्वसूत्र का उण् प्रत्यय विशेष रूप से प्रयुक्त होता है। सिद्धान्तकौमुदी में ‘मा’, ‘न’ और ‘आयु’ इसके वैदिक उदाहरण बताए गए हैं।",
) {
    override val words: List<UnadiWord> = listOf(
        UnadiWord("02.0040", "इ", "आयु", "आयु", setOf(Linga.PUMS)),
    )
}
