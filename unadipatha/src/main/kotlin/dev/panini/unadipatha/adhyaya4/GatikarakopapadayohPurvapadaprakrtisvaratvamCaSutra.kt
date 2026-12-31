package dev.panini.unadipatha.adhyaya4

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.226 गतिकारकोपपदयोः पूर्वपदप्रकृतिस्वरत्वं च: सुतपस्, जातवेदस्. */
object GatikarakopapadayohPurvapadaprakrtisvaratvamCaSutra : UnadiShabdaSutra(
    number = "4.226", text = "गतिकारकोपपदयोः पूर्वपदप्रकृतिस्वरत्वं च", pratyaya = "असि", surface = "अस्",
    note = "गति अथवा कारक उपपद रहते पूर्वपद का स्वर बना रहता है।",
    words = listOf(
        UnadiWord("01.1140", "तप्", "सुतपस्", "अच्छा तपस्वी", setOf(Linga.PUMS), before = "सु", udatta = 0),
        UnadiWord("02.0059", "विद्", "जातवेदस्", "अग्नि", setOf(Linga.PUMS), before = "जात", udatta = 1),
    ),
)
