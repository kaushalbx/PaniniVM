package dev.panini.unadipatha.adhyaya3

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.49 शकेरुनोन्तोन्त्युनयः: शकुन, शकुन्त, शकुन्ति, शकुनि. */
object ShakerunontontyunayahSutra : UnadiShabdaSutra(
    number = "3.49", text = "शकेरुनोन्तोन्त्युनयः", pratyaya = "उन, उन्त, उन्ति, उनि", surface = "उन",
    note = "उन, उन्त, उन्ति और उनि चार प्रत्यय होते हैं।",
    words = listOf(
        UnadiWord("05.0017", "शक्", "शकुन", "पक्षी", setOf(Linga.PUMS), affix = UnadiRootPratyaya("उन", "उन")),
        UnadiWord("05.0017", "शक्", "शकुन्त", "पक्षी", setOf(Linga.PUMS), affix = UnadiRootPratyaya("उन्त", "उन्त")),
        UnadiWord("05.0017", "शक्", "शकुन्ति", "पक्षी", setOf(Linga.PUMS), affix = UnadiRootPratyaya("उन्ति", "उन्ति")),
        UnadiWord("05.0017", "शक्", "शकुनि", "पक्षी", setOf(Linga.PUMS), affix = UnadiRootPratyaya("उनि", "उनि")),
    ),
)
